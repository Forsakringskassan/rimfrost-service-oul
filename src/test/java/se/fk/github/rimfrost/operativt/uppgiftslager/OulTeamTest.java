package se.fk.github.rimfrost.operativt.uppgiftslager;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.quarkus.test.common.QuarkusTestResource;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.fk.rimfrost.oul.management.jaxrsspec.controllers.generatedsource.model.Idtyp;
import se.fk.rimfrost.oul.management.jaxrsspec.controllers.generatedsource.model.UpdateUppgiftRequest;

import java.util.UUID;

import static io.smallrye.common.constraint.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.AKTIVITET_ID;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.PROCESSVY_URL;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.TEAM_MEMBER_1;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.TEAM_MEMBER_2;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.TEAM_MEMBER_3;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.newCreateUppgiftRequest;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.newCreateUppgiftRequestWithProcessvy;
import static se.fk.github.rimfrost.operativt.uppgiftslager.OulTestData.oulHandlaggareTypId;

/**
 * Integration tests for team-based task listing (AC1) and reassignment (AC5, AC6, AC7).
 */
@QuarkusTest
@QuarkusTestResource.List(
{
      @QuarkusTestResource(WireMockTestResource.class)
})
public class OulTeamTest extends OulTestBase
{
   private static WireMockServer wireMockServer;

   @BeforeAll
   static void setup()
   {
      wireMockServer = WireMockTestResource.getWireMockServer();
   }

   @Test
   @DisplayName("AC1: GET /uppgifter/team returns all uppgifter assigned to any team member")
   public void getTeamTasks_returnsAllTeamMembersUppgifter()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(TEAM_MEMBER_1);

      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(TEAM_MEMBER_2);

      var result = getTeamTasks(TEAM_MEMBER_3);

      assertNotNull(result.getOperativaUppgifter());
      assertEquals(2, result.getOperativaUppgifter().size());
   }

   @Test
   @DisplayName("AC1: GET /uppgifter/team returns empty list when no team members have tasks")
   public void getTeamTasks_returnsEmptyList_whenNoTeamMembersHaveTasks()
   {
      var result = getTeamTasks(TEAM_MEMBER_1);

      assertNotNull(result.getOperativaUppgifter());
      assertEquals(0, result.getOperativaUppgifter().size());
   }

   @Test
   @DisplayName("AC5: POST /uppgifter/{id}/handlaggare reassigns task and returns updated uppgift")
   public void reassignTask_returns200_withUpdatedUppgift()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      var result = reassignTask(uppgiftId, TEAM_MEMBER_2);

      assertNotNull(result.getOperativUppgift());
      assertEquals(uppgiftId, result.getOperativUppgift().getUppgiftId());
      assertEquals(oulHandlaggareTypId, result.getOperativUppgift().getHandlaggarId().getTypId());
      assertEquals(TEAM_MEMBER_2.toString(), result.getOperativUppgift().getHandlaggarId().getVarde());
   }

   @Test
   @DisplayName("AC6: After reassignment, task appears in new assignee's list")
   public void reassignTask_taskAppearsInNewAssigneesList()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      reassignTask(uppgiftId, TEAM_MEMBER_2);

      var tasks = getAssignedTasks(TEAM_MEMBER_2);
      assertTrue(tasks.getOperativaUppgifter().stream()
            .anyMatch(t -> t.getUppgiftId().equals(uppgiftId)));
   }

   @Test
   @DisplayName("AC6, AC10: After reassignment, task no longer in old assignee's list")
   public void reassignTask_taskNoLongerInOldAssigneesList()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      reassignTask(uppgiftId, TEAM_MEMBER_2);

      var tasks = getAssignedTasks(TEAM_MEMBER_1);
      assertTrue(tasks.getOperativaUppgifter().stream()
            .noneMatch(t -> t.getUppgiftId().equals(uppgiftId)));
   }

   @Test
   @DisplayName("OUL-FR-18.5: POST /uppgifter/{id}/handlaggare publishes Kafka status notification after reassignment")
   public void reassignTask_publishesKafkaStatusNotification()
   {
      var createRequest = newCreateUppgiftRequest(UUID.randomUUID());
      sendCreateUppgiftRequest(createRequest);
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      oulKafkaConnector.clear();
      reassignTask(uppgiftId, TEAM_MEMBER_2);

      var statusMessage = oulKafkaConnector.waitForOulStatusMessage();

      assertNotNull(statusMessage);
      assertEquals(uppgiftId.toString(), statusMessage.getUppgiftId());
      assertEquals(createRequest.getHandlaggningId().toString(), statusMessage.getHandlaggningId());
      assertEquals("TILLDELAD", statusMessage.getStatus());
      assertEquals(oulHandlaggareTypId, statusMessage.getUtforarId().getTypId());
      assertEquals(TEAM_MEMBER_2.toString(), statusMessage.getUtforarId().getVarde());
   }

   @Test
   @DisplayName("OUL-FR-22.2: Teamets uppgifter och omtilldelning — aktivitet och processvy-länk returneras bredvid url")
   public void teamTasksAndReassign_returnAktivitetIdAndProcessvyUrl()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequestWithProcessvy(UUID.randomUUID()));
      var uppgiftId = assignTaskToHandlaggare(TEAM_MEMBER_1).getOperativUppgift().getUppgiftId();

      var teamTask = getTeamTasks(TEAM_MEMBER_3).getOperativaUppgifter().getFirst();

      assertEquals(AKTIVITET_ID, teamTask.getAktivitetId());
      assertEquals(PROCESSVY_URL, teamTask.getProcessvyUrl());

      var reassigned = reassignTask(uppgiftId, TEAM_MEMBER_2).getOperativUppgift();

      assertEquals(AKTIVITET_ID, reassigned.getAktivitetId());
      assertEquals(PROCESSVY_URL, reassigned.getProcessvyUrl());
   }

   @Test
   @DisplayName("POST /uppgifter/{id}/handlaggare returns 404 when uppgift does not exist")
   public void reassignTask_returns404_whenUppgiftDoesNotExist()
   {
      reassignTask(UUID.randomUUID(), TEAM_MEMBER_1, 404);
   }

   @Test
   @DisplayName("AC7: POST /uppgifter/{id}/handlaggare returns 403 when current assignee is outside team")
   public void reassignTask_returns403_whenCurrentAssigneeIsOutsideTeam()
   {
      var outsider = UUID.randomUUID();

      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(outsider);
      var uppgiftId = getAssignedTasks(outsider).getOperativaUppgifter().getFirst().getUppgiftId();

      reassignTask(uppgiftId, TEAM_MEMBER_1, 403);
   }

   @Test
   @DisplayName("OUL-FR-17.4: GET /uppgifter/team returns 403 when caller belongs to no known team")
   public void getTeamTasks_returns403_whenCallerHasNoTeam()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(TEAM_MEMBER_1);

      // Random UUID → catch-all stub returns 200 + empty team list → teamMembers() = [] → 403
      getTeamTasks(UUID.randomUUID(), 403);
   }

   @Test
   @DisplayName("GET /uppgifter/team returns 500 when team API is unavailable")
   public void getTeamTasks_returns500_whenTeamApiUnavailable()
   {
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/individ/team"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      getTeamTasks(UUID.randomUUID(), 500);
   }

   @Test
   @DisplayName("POST /uppgifter/{id}/handlaggare returns 500 when team API is unavailable during isSameTeam check")
   public void reassignTask_returns500_whenTeamApiUnavailable()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/individ/team"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      reassignTask(uppgiftId, UUID.randomUUID(), 500);
   }

   @Test
   @DisplayName("POST /uppgifter/{id}/handlaggare returns 403 when team API returns 404 for current assignee (NotFoundException path)")
   public void reassignTask_returns403_whenTeamApiReturns404ForCurrentAssignee()
   {
      var assignee = UUID.fromString("c0ffee00-0000-0000-0000-000000000001");

      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(assignee);
      var uppgiftId = getAssignedTasks(assignee).getOperativaUppgifter().getFirst().getUppgiftId();

      // Stub assignee's team lookup to 404 → NotFoundException caught → empty set → isSameTeam returns false → 403
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/individ/team"))
            .withRequestBody(WireMock.matchingJsonPath("$.individ.typId", WireMock.equalTo(oulHandlaggareTypId)))
            .withRequestBody(WireMock.matchingJsonPath("$.individ.varde", WireMock.equalTo(assignee.toString())))
            .willReturn(WireMock.aResponse().withStatus(404)));

      reassignTask(uppgiftId, TEAM_MEMBER_1, 403);

      // Prove the 404 stub was the one served, not the catch-all (empty team list → also 403)
      assertTrue(wireMockServer.getAllServeEvents().stream()
            .anyMatch(e -> e.getRequest().getUrl().equals("/individ/team")
                  && e.getRequest().getBodyAsString().contains(assignee.toString())
                  && e.getResponse().getStatus() == 404),
            "Expected POST /individ/team for the assignee to be answered with 404");
   }

   @Test
   @DisplayName("FKPOC-940: GET /uppgifter/team tar bort endast den obehöriga medlemmens sid-märkta uppgift, behåller den andra")
   public void getTeamTasks_removesOnlyBlockedMembersUppgift()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      assignTaskToHandlaggare(TEAM_MEMBER_1);

      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var keptResponse = assignTaskToHandlaggare(TEAM_MEMBER_2);
      var keptUppgiftId = keptResponse.getOperativUppgift().getUppgiftId();

      // Båda uppgifterna blir sid-märkta; TEAM_MEMBER_1 saknar hasSidPermission-stubb (ingen behörighet),
      // TEAM_MEMBER_2 och den anropande TEAM_MEMBER_3 har en (SID-behörighet) → endast
      // TEAM_MEMBER_1:s uppgift tas bort. TEAM_MEMBER_3 behöver egen behörighet här (OUL-FR-17.5)
      // för att inte själva teamlistningen ska dölja TEAM_MEMBER_2:s korrekt tilldelade uppgift —
      // det är inte vad denna test avser pröva, se getTeamTasks_hidesUppgift_whenCallerLacksSidBehorighet.
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_2.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_3.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      var result = getTeamTasks(TEAM_MEMBER_3);

      assertEquals(1, result.getOperativaUppgifter().size());
      assertEquals(keptUppgiftId, result.getOperativaUppgifter().getFirst().getUppgiftId());
      assertEquals(1, result.getBorttagnaPgaBehorighet());
   }

   @Test
   @DisplayName("OUL-FR-17.5: GET /uppgifter/team döljer (men avtilldelar inte) en korrekt tilldelad sid-märkt uppgift när anroparen själv saknar SID-behörighet")
   public void getTeamTasks_hidesUppgift_whenCallerLacksSidBehorighet()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var response = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = response.getOperativUppgift().getUppgiftId();

      // Uppgiften är sid-märkt; TEAM_MEMBER_1 (ägaren) har behörighet, men den anropande
      // TEAM_MEMBER_3 har ingen hasSidPermission-stubb (saknar behörighet) → uppgiften ska döljas
      // för TEAM_MEMBER_3, men INTE avtilldelas TEAM_MEMBER_1 (jfr getTeamTasks_removesOnlyBlockedMembersUppgift,
      // där det är ägaren som saknar behörighet).
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_1.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      var result = getTeamTasks(TEAM_MEMBER_3);

      assertEquals(0, result.getOperativaUppgifter().size());
      assertEquals(0, result.getBorttagnaPgaBehorighet());

      var stillWithOwner = getAssignedTasks(TEAM_MEMBER_1).getOperativaUppgifter();
      assertTrue(stillWithOwner.stream().anyMatch(t -> t.getUppgiftId().equals(uppgiftId)));
   }

   @Test
   @DisplayName("OUL-FR-17.5: GET /uppgifter/team visar en korrekt tilldelad sid-märkt uppgift när anroparen själv har SID-behörighet")
   public void getTeamTasks_showsUppgift_whenCallerHasSidBehorighet()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var response = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = response.getOperativUppgift().getUppgiftId();

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_1.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_3.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      var result = getTeamTasks(TEAM_MEMBER_3);

      assertEquals(1, result.getOperativaUppgifter().size());
      assertEquals(uppgiftId, result.getOperativaUppgifter().getFirst().getUppgiftId());
      assertEquals(0, result.getBorttagnaPgaBehorighet());
   }

   @Test
   @DisplayName("FKPOC-939: POST /uppgifter/{id}/handlaggare returns 403 and leaves uppgift untouched when SID-märkt and new handläggare lacks SID-behörighet")
   public void reassignTask_returns403_andLeavesUppgiftUntouched_whenSidUppgiftAndCallerLacksBehorighet()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      // Uppgift becomes SID-märkt after the initial (unrestricted) assignment
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));

      // TEAM_MEMBER_1 (the original/current owner) keeps SID-behörighet, so the getAssignedTasks
      // call below verifies the rejected reassignment alone left the uppgift untouched — not
      // conflated with FKPOC-940's own list-time SID-recheck, which would otherwise also remove
      // it from TEAM_MEMBER_1's list if they too lacked behörighet.
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_1.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      // TEAM_MEMBER_2 has no hasSidPermission stub → treated as lacking SID-behörighet
      reassignTask(uppgiftId, TEAM_MEMBER_2, 403);

      var stillWithOriginal = getAssignedTasks(TEAM_MEMBER_1).getOperativaUppgifter();
      assertTrue(stillWithOriginal.stream().anyMatch(t -> t.getUppgiftId().equals(uppgiftId)));
      assertTrue(getAssignedTasks(TEAM_MEMBER_2).getOperativaUppgifter().stream()
            .noneMatch(t -> t.getUppgiftId().equals(uppgiftId)));
   }

   @Test
   @DisplayName("FKPOC-939: POST /uppgifter/{id}/handlaggare succeeds when uppgift is SID-märkt and new handläggare has SID-behörighet")
   public void reassignTask_succeeds_whenSidUppgiftAndCallerHasBehorighet()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      // Uppgift becomes SID-märkt after the initial (unrestricted) assignment
      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .withRequestBody(WireMock.matchingJsonPath("$.anvandare.varde", WireMock.equalTo(TEAM_MEMBER_2.toString())))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      var result = reassignTask(uppgiftId, TEAM_MEMBER_2);

      assertEquals(TEAM_MEMBER_2.toString(), result.getOperativUppgift().getHandlaggarId().getVarde());
   }

   @Test
   @DisplayName("FKPOC-939: POST /uppgifter/{id}/handlaggare returns 403 when behörighet check is unavailable for a SID-märkt uppgift")
   public void reassignTask_returns403_whenBehorighetCheckUnavailable()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/hasSidPermission"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      reassignTask(uppgiftId, TEAM_MEMBER_2, 403);
   }

   @Test
   @DisplayName("FKPOC-939: POST /uppgifter/{id}/handlaggare returns 403, not 500, when handläggning read fails during the SID check")
   public void reassignTask_returns403_notServerError_whenHandlaggningReadFails()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      wireMockServer.stubFor(WireMock.get(WireMock.urlPathMatching("/handlaggning/.+"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      reassignTask(uppgiftId, TEAM_MEMBER_2, 403);
   }

   @Test
   @DisplayName("FKPOC-939: POST /uppgifter/{id}/handlaggare returns 403, not 500, when SID status read fails during the SID check")
   public void reassignTask_returns403_notServerError_whenSidStatusReadFails()
   {
      sendCreateUppgiftRequest(newCreateUppgiftRequest(UUID.randomUUID()));
      var original = assignTaskToHandlaggare(TEAM_MEMBER_1);
      var uppgiftId = original.getOperativUppgift().getUppgiftId();

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathMatching("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      reassignTask(uppgiftId, TEAM_MEMBER_2, 403);
   }

   @Test
   @DisplayName("OUL-FR-18.8: POST /uppgifter/{id}/handlaggare succeeds for assignable=false when uppgift is unassigned (no team to check)")
   public void reassignTask_succeeds_forAssignableFalse_whenUppgiftIsUnassigned()
   {
      var createRequest = newCreateUppgiftRequest(UUID.randomUUID());
      createRequest.setAssignable(false);
      var created = sendCreateUppgiftRequest(createRequest);
      var uppgiftId = created.getUppgiftId();

      // Uppgift is unassigned (handlaggarId == null) — team check must not be applied
      var result = reassignTask(uppgiftId, TEAM_MEMBER_1);

      assertEquals(TEAM_MEMBER_1.toString(), result.getOperativUppgift().getHandlaggarId().getVarde());
   }

   @Test
   @DisplayName("OUL-FR-18.7, OUL-FR-18.8: POST /uppgifter/{id}/handlaggare succeeds for assignable=false even when current assignee is outside team")
   public void reassignTask_succeeds_forAssignableFalse_whenCurrentAssigneeIsOutsideTeam()
   {
      var outsider = UUID.randomUUID();
      var createRequest = newCreateUppgiftRequest(UUID.randomUUID());
      createRequest.setAssignable(false);
      var created = sendCreateUppgiftRequest(createRequest);
      var uppgiftId = created.getUppgiftId();

      // Assign directly via management endpoint since assignable=false is excluded from auto-assign
      var outsiderIdtyp = new Idtyp();
      outsiderIdtyp.setTypId(oulHandlaggareTypId);
      outsiderIdtyp.setVarde(outsider.toString());
      var updateRequest = new UpdateUppgiftRequest();
      updateRequest.setHandlaggarId(outsiderIdtyp);
      updateTask(uppgiftId, updateRequest);

      var result = reassignTask(uppgiftId, TEAM_MEMBER_1);

      assertEquals(TEAM_MEMBER_1.toString(), result.getOperativUppgift().getHandlaggarId().getVarde());
   }

   @Test
   @DisplayName("OUL-FR-18.8: POST /uppgifter/{id}/handlaggare returns 403 for assignable=false when SID-märkt and caller lacks SID-behörighet")
   public void reassignTask_returns403_forAssignableFalse_whenSidUppgiftAndCallerLacksSidBehorighet()
   {
      var createRequest = newCreateUppgiftRequest(UUID.randomUUID());
      createRequest.setAssignable(false);
      var created = sendCreateUppgiftRequest(createRequest);
      var uppgiftId = created.getUppgiftId();

      // Assign directly via management endpoint since assignable=false is excluded from auto-assign
      var member1Idtyp = new Idtyp();
      member1Idtyp.setTypId(oulHandlaggareTypId);
      member1Idtyp.setVarde(TEAM_MEMBER_1.toString());
      var updateRequest = new UpdateUppgiftRequest();
      updateRequest.setHandlaggarId(member1Idtyp);
      updateTask(uppgiftId, updateRequest);

      wireMockServer.stubFor(WireMock.post(WireMock.urlPathEqualTo("/sid/status"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("{\"sid\":true}")));
      // TEAM_MEMBER_1 has SID-behörighet so it stays in their list; TEAM_MEMBER_2 has none (no stub)
      wireMockServer.stubFor(WireMock.get(WireMock.urlPathEqualTo(
            "/" + oulHandlaggareTypId + "/" + TEAM_MEMBER_1 + "/hasSidPermission"))
            .willReturn(WireMock.aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                  .withBody("true")));

      reassignTask(uppgiftId, TEAM_MEMBER_2, 403);
   }
}
