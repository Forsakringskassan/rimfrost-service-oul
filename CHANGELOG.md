# rimfrost-service-oul changelog

Changelog of rimfrost-service-oul.

## 3.2.1 (2026-12-30)

### Bug Fixes

-  bump rimfrost-framework-handlaggning-adapter, rimfrost-adapter-team, rimfrost-framework-sid-adapter, rimfrost-adapter-identity, rimfrost-adapter-permissions ([f0fac](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/f0fac103bb0454c) Ulf Slunga)  

## 3.2.0 (2026-12-28)

### Features

-  revert check-internal-deps workflow ref back to main ([d8900](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d8900c53679e9b1) Ulf Slunga)  
-  point check-internal-deps workflow at fix branch for testing ([15acb](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/15acb5213031dc0) Ulf Slunga)  
-  add workflow to check for outdated internal se.fk dependencies on PRs ([99355](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/993557f9197952e) Ulf Slunga)  
-  trigger workflow test ([73836](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/73836d059483089) Ulf Slunga)  

### Bug Fixes

-  bump rimfrost-adapter-permissions to 0.1.0 and update WireMock stubs to new request shape ([c0f71](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c0f7108e6aa99a5) Ulf Slunga)  

### Dependency updates

- update dependency org.wiremock:wiremock to v3.13.3 ([b58b1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b58b1889671f547) renovate[bot])  
- update forsakringskassan/.github digest to 28e041c ([26916](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/26916a428b433f0) renovate[bot])  
## 3.1.0 (2026-12-17)

### Features

-  bump team-openapi to 0.3.0 and adapter-team to 0.1.0 for POST /individ/team (FKPOC-1628) ([63c19](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/63c19de7a0965d5) LisaWedin_Ductus)  

### Bug Fixes

-  åtgärda review-kommentarer (FKPOC-1628) ([fce95](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/fce959ea9bed32d) LisaWedin_Ductus)  

### Other changes


## 3.0.0 (2026-12-10)

### Breaking changes

-  bump oul-management-openapi to 2.0.0 and -regler-openapi to 0.2.0 (FKPOC-1602) ([e732c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e732c2aa992e8a2) LisaWedin_Ductus)  

### Features

-  Use Jackson native deserialization for SorteringsordningEntry ([fd684](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/fd684cdb049f5b2) Lars Persson)  
-  bump oul-management-openapi to 2.0.0 and -regler-openapi to 0.2.0 (FKPOC-1602) ([e732c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e732c2aa992e8a2) LisaWedin_Ductus)  

### Bug Fixes

-  åtgärda review-kommentarer (FKPOC-1602) ([db3b8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/db3b82add2a9898) LisaWedin_Ductus)  

### Other changes

**Merge remote-tracking branch 'origin/main' into feat/FKPOC-1602-typid-management-kontrakt**

* # Conflicts: 
* #	docs/krav.md 
* Co-authored-by: copilot-swe-agent[bot] &lt;198982749+Copilot@users.noreply.github.com&gt; 

[6e833](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6e8333dc893304d) LisaWedin-Ductus *2026-12-10 07:19:31*


## 2.0.0 (2026-12-10)

### Breaking changes

-  bump oul-openapi to 3.0.0 and read individ as Idtyp in individ search (FKPOC-1598) ([1a593](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1a5933cd2ec3591) LisaWedin_Ductus)  

### Features

-  bump oul-openapi to 3.0.0 and read individ as Idtyp in individ search (FKPOC-1598) ([1a593](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1a5933cd2ec3591) LisaWedin_Ductus)  

### Bug Fixes

-  åtgärda review-kommentarer (FKPOC-1598) ([11f08](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/11f0838675ad364) LisaWedin_Ductus)  

### Other changes


## 1.10.0 (2026-11-30)

### Features

-  Bump rimfrost-framework-handlaggning-adapter to version 2.0.0 ([0a429](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0a42966a46ccb58) Lars Persson)  

### Dependency updates

- update forsakringskassan/.github digest to 1c8b290 ([8d9cb](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8d9cbc416280a40) renovate[bot])  
## 1.9.3 (2026-11-24)

### Bug Fixes

-  Add support for fetching uppgift utforare ([5cfd6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5cfd6ccacf2249b) Lars Persson)  

## rimfrost-1_3 (2026-11-19)

## 1.9.2 (2026-11-19)

### Bug Fixes

-  bump rimfrost adapter dependencies to latest versions ([a56c5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/a56c5ddd947cac8) Ulf Slunga)  
-  **deps**  update dependency se.fk.rimfrost.adapter.identity:rimfrost-adapter-identity to v0.0.2 ([cc42a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cc42a7aa498ac82) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([4ff57](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4ff5749bacc6b04) renovate[bot])  
## 1.9.1 (2026-11-06)

### Bug Fixes

-  lägg till exception mapper för StatusNotificationException (FKPOC-1320) ([3ff67](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3ff671e61d2a834) julolsso)  
-  vänta på kvittens från Kafka för statusnotifieringar och lämna tillbaka uppgiften vid fel (FKPOC-1320) ([6e9dd](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6e9dd8e4b7c79af) julolsso)  

## 1.9.0 (2026-11-05)

### Features

-  Remove reply topic ([02604](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0260415cb759798) Lars Persson)  

## 1.8.0 (2026-11-04)

### Features

-  Add assignable support and POST /uppgifter/individ endpoint (FKPOC-1122) ([87c55](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/87c552fe741ea2e) Ulf Slunga)  
-  correct aktivitet/processvy test annotations from OUL-FR-21 to OUL-FR-22 ([289a0](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/289a01c03126bf5) Ulf Slunga)  
-  store and return aktivitet_id and processvy_url on uppgift (FKPOC-1161) ([5b934](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5b9345ed21f7e22) LisaWedin_Ductus)  
-  adapt to spec 2.4.1 — rename individ endpoint to /individ/unassignable ([6f2a6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6f2a6836dcb08b5) Ulf Slunga)  
-  Add assignable support and POST /uppgifter/individ endpoint (FKPOC-1122) ([bd3b2](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/bd3b26e68ec96cf) Ulf Slunga)  

### Bug Fixes

-  remove unused oulHandlaggareTypId import ([d4ab4](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d4ab4fef63fdc83) Ulf Slunga)  
-  remove unused SidBehorighetChecker injection from OperativtUppgiftslagerService ([020d2](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/020d27989bf5236) Ulf Slunga)  
-  remove unused AssignableFilterNotSupportedException and its mapper ([34137](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/341377c4f20c44e) Ulf Slunga)  
-  bump rimfrost dependencies and adapt TeamApiService for adapter-team 0.0.3 ([fb45c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/fb45c9566ee0d19) Ulf Slunga)  
-  Bump dependency versions ([10f2c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/10f2caef08f6772) Ulf Slunga)  
-  renumber assignable migration to V010 to resolve conflict with V009 ([7b0b1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/7b0b15a20afbd9a) Ulf Slunga)  
-  bump handlaggning-adapter to 1.2.6 to avoid stale CI cache on 1.2.5 ([4dd5a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4dd5a0d9788782c) Ulf Slunga)  
-  bump dependencies and fix test stubs to restore green build on main ([7d6d9](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/7d6d949ddc49115) Ulf Slunga)  
-  align WireMock hasSidPermission stubs with PermissionsAdapter POST contract ([ece09](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/ece09f9133243e3) Ulf Slunga)  
-  update workflow files to use permissions blocks instead of explicit secrets ([663c5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/663c53a17c0a6e5) Ulf Slunga)  
-  Pin rimfrost-adapter-identity and rimfrost-adapter-permissions to release versions ([9b083](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9b08366b8d9f95a) Ulf Slunga)  
-  Use identity and permissions adapters ([3ccaf](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3ccafcde1201448) Lars Persson)  
-  **deps**  update dependency se.fk.rimfrost:rimfrost-service-oul-asyncapi to v1.1.3 ([2296f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/2296f4c5b04af48) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to 625efb1 ([2aaa9](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/2aaa9cdf4c645ec) renovate[bot])  
- update forsakringskassan/.github digest to cbd74f1 ([845f2](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/845f22f01256296) renovate[bot])  
- update forsakringskassan/.github digest to bfb01f7 ([89098](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/890987d93c440fc) renovate[bot])  
## rimfrost-1_2 (2026-09-22)

## 1.7.1 (2026-09-22)

### Bug Fixes

-  Bump dependency versions ([c7784](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c77846c90759a03) Lars Persson)  
-  FKPOC-1022 make uppgift creation idempotent to stop duplicate assignment ([82eea](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/82eeaf6d17cd6f6) LisaWedin_Ductus)  

## 1.7.0 (2026-09-09)

### Features

-  Add support for assign blocklist ([397c5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/397c5a94431f3cc) Lars Persson)  
-  Add support for self-unassigning tasks ([31b23](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/31b2321e6f19cfb) Lars Persson)  

### Bug Fixes

-  Fix race condition in reassignUppgift ([b4271](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b42712c6b8ef6d7) Lars Persson)  
-  Refactor composite keys to use mapsId ([95f19](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/95f1993bc5fe721) Lars Persson)  
-  Refactor UppgiftCloudEventAttributeEntity to match UppgiftAssignBlocklistEntity ([255cc](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/255cc19fb1b5722) Lars Persson)  
-  block PATCH /uppgifter/{id} from assigning a SID-märkt uppgift to an unauthorized handläggare ([23431](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/23431ed7287c49f) LisaWedin_Ductus)  
-  Reorder krav according to number order ([efd44](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/efd448a8ced4415) Lars Persson)  
-  resolve caller behörighet once, restore short-circuit when both authorized ([ae8e6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/ae8e6d58596082a) LisaWedin_Ductus)  
-  filter team-uppgift listing against caller's SID-behörighet, not owner's ([8704c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8704c9a4c6dc35a) LisaWedin_Ductus)  
-  adds plan to ensure no handläggare sees a SID task in team list ([6f1f8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6f1f812c7140330) LisaWedin_Ductus)  

### Dependency updates

- pin forsakringskassan/.github action to d1349e6 ([0ba00](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0ba00b355e3ac0c) renovate[bot])  
### Other changes

**Merge branch 'docs/FKPOC-999-krav' of https://github.com/Forsakringskassan/rimfrost-service-oul into docs/FKPOC-999-krav**


[e7ce3](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e7ce3020fdf3f67) LisaWedin_Ductus *2026-09-04 06:46:47*

**Merge branch 'main' into docs/FKPOC-999-krav**


[4fbe1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4fbe15edbe6a1f0) LisaWedin-Ductus *2026-09-04 06:25:30*


## 1.6.1 (2026-09-04)

### Bug Fixes

-  FKPOC957 default to aktiv renaming (B) ([8b998](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8b998a5af7ffbbc) julolsso)  
-  FKPOC957 default to aktiv renaming ([1b5bb](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1b5bbabef91ee53) julolsso)  

### Other changes


## 1.6.0 (2026-09-02)

### Features

-  remove sid-blocked uppgifter from list endpoints and signal it ([65c76](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/65c76263cb22b59) LisaWedin_Ductus)  
-  reject ommarkering of SID-märkt uppgift to unauthorized handläggare ([b0a65](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b0a655a5a5a55cc) LisaWedin_Ductus)  
-  Make SID check behörighetsmedveten in assignNewUppgift ([60057](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/60057dfe9009ea2) LisaWedin_Ductus)  
-  Add harSidBehorighet to team client ([cbe38](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cbe38a6c7e5df6b) LisaWedin_Ductus)  

### Bug Fixes

-  use new adapater with the hasSidPermission endpoint ([45daf](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/45dafccceb3eff2) Nils Elveros)  
-  take a pessimistic write lock on single-row uppgift mutations ([8e513](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8e513949a867235) LisaWedin_Ductus)  
-  spotless ([7f58a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/7f58a67a032c1d7) LisaWedin_Ductus)  
-  point at the released rimfrost-service-oul-openapi-jaxrs-spec 2.2.0 ([6b6d5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6b6d597520dd343) LisaWedin_Ductus)  
-  guard SID-driven unassign against stale-read races ([612ca](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/612ca21cf916056) LisaWedin_Ductus)  
-  skip uppgift with missing handläggning instead of 500 at assignment ([58427](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/58427358bca4a45) LisaWedin_Ductus)  
-  Resolve SID-behörighet once and fail open on Team API outage ([b0748](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b074847c90c1610) LisaWedin_Ductus)  
-  applies spotless ([90a91](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/90a918237585a9c) LisaWedin_Ductus)  
-  Add missing DisplayName import in TeamApiServiceTest ([04433](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/04433d3ac2404e7) LisaWedin_Ductus)  
-  Handle null behorigheter and add missing not-found log ([6257c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6257c3a6e504203) LisaWedin_Ductus)  

### Other changes

**Merge remote-tracking branch 'origin/main' into feat/FKPOC-940-kontroll-av-uppgifter-vid-sidladdning**

* # Conflicts: 
* #	src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/logic/OperativtUppgiftslagerService.java 
* #	src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/storage/internal/PanacheOulDataStorage.java 
* #	src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/OulTeamTest.java 

[6b7e7](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6b7e73e3c93ca72) LisaWedin_Ductus *2026-08-31 12:47:40*

**Merge remote-tracking branch 'origin/main' into feat/FKPOC-939-avvisa-ommarkering-sid-markt-uppgift**

* # Conflicts: 
* #	src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/storage/internal/PanacheOulDataStorage.java 

[1f16c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1f16cf59e3aed23) LisaWedin_Ductus *2026-08-31 12:32:55*

**Update src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/storage/exception/SidUppgiftException.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[a6750](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/a67507be102c177) LisaWedin-Ductus *2026-08-31 10:45:31*

**Update src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/storage/exception/HandlaggningReadException.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[f9229](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/f9229d437723165) LisaWedin-Ductus *2026-08-31 10:45:24*

**Update src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/TeamApiServiceTest.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[a8227](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/a8227189a1070fe) LisaWedin-Ductus *2026-08-26 12:04:10*

**Update src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/TeamApiServiceTest.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[d164f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d164f5e9a0c8daf) LisaWedin-Ductus *2026-08-26 12:04:02*

**Update src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/TeamApiServiceTest.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[dfc2a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/dfc2a7c16273f99) LisaWedin-Ductus *2026-08-26 12:02:40*

**Update src/main/java/se/fk/github/rimfrost/operativt/uppgiftslager/logic/team/TeamApiService.java**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[c267b](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c267b52472dfba7) LisaWedin-Ductus *2026-08-26 11:54:01*


## 1.5.2 (2026-08-19)

### Bug Fixes

-  bump team-openapi-jaxrs-spec to 0.0.2 with corrected package name ([8babf](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8babffbaab61260) Ulf Slunga)  

## 1.5.1 (2026-08-14)

### Bug Fixes

-  upgrade management-regler-api-jaxrs-spec to 0.0.6 ([d1d4c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d1d4cb7f3d212a6) Ulf Slunga)  
-  Move 403 logic into TeamApiService to distinguish no-team from empty-team ([81a13](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/81a132da8ec31b1) Ulf Slunga)  
-  Skip unknown teams gracefully in teamMembers (NotFoundException on getTeamIndivider) ([e1307](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e130798af238cc5) Ulf Slunga)  
-  Add serialVersionUID to NotTeamMemberException ([cee15](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cee15489c0972b8) Ulf Slunga)  
-  FKPOC-866 — replace hardcoded team service with real team API ([2e5f5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/2e5f5149a3e9f08) Ulf Slunga)  

## 1.5.0 (2026-08-11)

### Features

-  Fix incomplete SID status error log message ([8118a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8118ae5abed6569) Ulf Slunga)  
-  Evaluate SID status when assigning uppgift ([4a27f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4a27fe8efe3b4f8) Lars Persson)  

### Bug Fixes

-  FKPOC-889 — remove individer from OUL; fetch from handläggning on demand ([a3ca1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/a3ca1e5bcffb1ad) Ulf Slunga)  
-  Replace SNAPSHOT version of rimfrost-framework-sid-adapter with 0.0.1 ([8444b](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8444b8732b74d91) Ulf Slunga)  

### Other changes

**Update src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/storage/internal/SorteringsordningQueryBuilderTest.java**


[06983](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/06983554a98dbc0) Ulf Slunga *2026-08-03 13:19:03*

**Update src/test/java/se/fk/github/rimfrost/operativt/uppgiftslager/OulHandlaggareTest.java**


[7012a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/7012af8bea1321b) Ulf Slunga *2026-08-03 13:18:47*


## 1.4.2 (2026-06-29)

### Bug Fixes

-  Improve ValidationException handling ([10c51](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/10c5195221d4739) Lars Persson)  
-  Add index-dependency properties for jaxrs specs ([e35cd](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e35cdc249e55bae) Lars Persson)  

## 1.4.1 (2026-06-25)

### Bug Fixes

-  Fix null issue with sorteringsordning namn migration ([84678](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/846780360727b1c) Lars Persson)  

## 1.4.0 (2026-06-25)

### Features

-  Add support for including a name with sorteringsordning ([820e5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/820e58b427af725) Lars Persson)  

## 1.3.0 (2026-06-22)

### Features

-  Use PostgreSQL row-constructor IN for buildTeamListQuery WHERE clause ([c4b98](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c4b986b20e46b52) Ulf Slunga)  
-  Replace null-return not-found pattern with typed exceptions across all layers ([e011f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e011ff80575ec4d) Ulf Slunga)  
-  Remove superseded FKPOC-833 planning docs ([09d38](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/09d386b5ab603e3) Ulf Slunga)  
-  Replace try/catch in SorteringController with ExceptionMappers ([c7036](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c70361e7ba8ea49) Ulf Slunga)  
-  Reorganise docs into per-ticket subdirectories ([2294f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/2294f6f9057bdd1) Ulf Slunga)  

### Bug Fixes

-  Replace jaxrsclientfactory dependency ([ce9d1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/ce9d19de8dd479f) Lars Persson)  

## 1.2.0 (2026-06-12)

### Features

-  Wire sorteringsordning storage to DB via JPA repositories ([c8fb0](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c8fb0685eda5f67) Ulf Slunga)  
-  Reduce to 2 items instead of 1000 in test of assigned uppgifter ([b76b3](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b76b3747a81aaf8) Ulf Slunga)  
-  Replace fully qualified java.util.UUID with imported UUID in OulTestBase ([bf771](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/bf77189a00934da) Ulf Slunga)  
-  Remove getUppgifter() shim, use getUppgifter(int) directly ([1c022](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1c022d9afce1a57) Ulf Slunga)  
-  Fix indentation in OulDataStorage ([57437](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/57437ecf97f6d24) Ulf Slunga)  
-  Defensive copy in SortedUppgiftPage to avoid mutable list exposure ([9357e](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9357e0031e35a05) Ulf Slunga)  
-  Defensive copy in SorteringsordningEntity to avoid mutable list exposure ([4fa2d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4fa2d628b515d25) Ulf Slunga)  
-  Add docs — krav, plans and README for FKPOC-795 ([3fac3](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3fac39a915b2224) Ulf Slunga)  
-  Add support for unassigning and reassigning tasks ([c08eb](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c08ebe62f7393be) Lars Persson)  

### Bug Fixes

-  Use minimal page limits in OulSorteringTest ([b09c7](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b09c752807098f3) Ulf Slunga)  
-  Use minimal page limits in OulPreviewTest ([5d80e](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5d80edc9236d65e) Ulf Slunga)  
-  Add pagination to GET /sorteringsordning ([78218](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/78218e25805f8ac) Ulf Slunga)  
-  Make invalidateCountCache package-private, move StorageTestCleaner to storage.internal ([e37f1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e37f1c4317427fa) Ulf Slunga)  
-  Replace two-phase assign with CTE and parameterise ORDER BY alias ([09af9](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/09af950bd7605e0) Ulf Slunga)  
-  Apply default sorteringsordning to handläggare assign and list endpoints ([f3a28](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/f3a282450c794f7) Ulf Slunga)  
-  Document OUL-FR-04.2 and OUL-FR-05.3 requirements for sorteringsordning-aware handläggare endpoints ([3bcfd](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3bcfd7964f662f6) Ulf Slunga)  
-  Remove dead getTasks/findAllUppgifter replaced by paginated getUppgifterPage ([aa739](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/aa7391bdbdf6c60) Ulf Slunga)  
-  Push sorting and pagination to DB, add count cache, remove in-memory sort ([6de0a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6de0a962547ba4b) Ulf Slunga)  
-  Fix constraint REST deserialization and default-sorting tests ([e39c6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e39c630642f2e48) Ulf Slunga)  
-  Test unknown constraint operator throws IllegalArgumentException ([33d7e](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/33d7e7016ce7caa) Ulf Slunga)  
-  Add Javadoc to UppgiftEntity.replyTopic explaining distinction from subTopic ([690c8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/690c89bfcc93f32) Ulf Slunga)  
-  Move toSorteringsordningEntity to OulDataStorageMapper ([7bb84](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/7bb84342af23819) Ulf Slunga)  
-  Add replyTopic field to uppgift — store and propagate from processInfo ([cefe6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cefe6f0c4496ecb) Ulf Slunga)  
-  Read sub_topic from CreateUppgiftRequest instead of processInfo.replyTopic ([34640](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/34640f18b8db889) Ulf Slunga)  
-  fix test gaps, refine requirements and rebasing before start impl of sortorder in db ([982c2](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/982c2b1a4071093) Ulf Slunga)  
-  Bump asyncapi to 1.1.1 and adapt to ProcessInfo wrapper ([5b623](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5b623fca69319c3) Ulf Slunga)  
-  Adapt to ProcessInfo wrapper in regler API 0.0.3 ([d8c98](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d8c987813a721ca) Ulf Slunga)  
-  Use rimfrost-service-oul-management-regler-openapi ([cd6ce](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cd6cee43b1af3e3) Lars Persson)  

## rimfrost-1.1 (2026-06-02)

### Bug Fixes

-  Bump rimfrost-service-oul-asyncapi version ([831a0](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/831a03dd4ac278c) Lars Persson)  
-  Untrack test-gaps.md ([59612](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/596120753dac575) Ulf Slunga)  
-  Remove FR-02.4 from test gaps — now covered by should_return_404 test ([b9d35](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b9d357b38025a28) Ulf Slunga)  
-  Add @DisplayName requirement traceability to tests and refine krav.md ([22466](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/224662ae5290e38) Ulf Slunga)  
-  krav-förbättring ([8ae97](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8ae97a91ce488c3) Ulf Slunga)  
-  Add reverse-engineered requirements baseline ([b4df4](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b4df4a57e6c7296) Ulf Slunga)  

### Other changes

**Remove unused imports**


[6d83f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6d83f1e942e46c2) Lars Persson *2026-06-02 12:25:33*


## 1.1.0 (2026-06-01)

### Features

-  Add support for database-backed persistent storage ([98885](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/98885dc160bfdd6) Lars Persson)  

## 1.0.3 (2026-05-21)

### Bug Fixes

-  Add support for erbjudande information ([9776d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9776da08c3b7517) Lars Persson)  
-  Add support for listing OUL uppgifter ([d1fb0](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d1fb0f4df23362f) Lars Persson)  
-  Cleanup unnecessary use of ParameterizedTest in OulManagementTest suite ([06b42](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/06b428ea190642f) Lars Persson)  
-  Refactor OulTest.java to multiple suites ([ef540](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/ef540bf94c8d3d6) Lars Persson)  
-  Consistently return a list on handlaggare GET operation ([0442a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0442a2d57d255e0) Lars Persson)  
-  Do not send kafka status notification on uppgift end ([cb5c8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cb5c8afb241130a) Lars Persson)  
-  Update rimfrost-service-oul-management-openapi to correct version ([9edd6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9edd6e904ca0ad3) Lars Persson)  
-  kafka uppgift end/status-control replaced by rest api ([fb15d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/fb15d10ae5af73c) Ulf Slunga)  
-  kafka uppgift create/response replaced by rest api ([8b0c6](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8b0c6902f65bb50) Ulf Slunga)  

## 1.0.2 (2026-05-08)

### Bug Fixes

-  hanterar status Avbruten och tar bort uppgiften ([16658](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/16658fbaf1a4129) Ulf Slunga)  

## 1.0.1 (2026-05-07)

### Bug Fixes

-  lägger till status Avbruten ([71b2a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/71b2a1f64e41b5c) Ulf Slunga)  
-  hanterar cloudevent_attributes ([b914a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/b914a615ea326db) Ulf Slunga)  
-  **deps**  update dependency se.fk.maven:fk-maven-quarkus-parent to v1.12.0 ([17512](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/175122a47e4a7d5) renovate[bot])  

## 1.0.0 (2026-04-28)

### Breaking changes

-  release 1.0 ([cb86d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cb86d0ba60b4121) Lars Persson)  

### Features

-  release 1.0 ([cb86d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/cb86d0ba60b4121) Lars Persson)  

### Bug Fixes

-  Bump to released api versions ([00bd3](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/00bd3da3a90d920) Lars Persson)  

### Dependency updates

- update dependency org.mockito:mockito-junit-jupiter to v5.23.0 ([30841](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3084162e60724c9) renovate[bot])  
## 0.2.6 (2026-04-14)

### Bug Fixes

-  Bump rimfrost-service-oul-asyncapi and rimfrost-service-oul-openapi versions ([9f826](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9f826b1c4a1f7cb) Lars Persson)  

## 0.2.5 (2026-04-09)

### Bug Fixes

-  Bump rimfrost-service-oul-asyncapi and rimfrost-service-oul-openapi versions ([e9603](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/e96033b9f4075bc) Lars Persson)  

## 0.2.4 (2026-03-25)

### Bug Fixes

-  Add basic test for verifying OUL functionality ([19a9a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/19a9a129979b203) Lars Persson)  
-  hanterar individer ist för yrkande ([99ada](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/99ada930d542bbd) Ulf Slunga)  

### Dependency updates

- update dependency org.mockito:mockito-junit-jupiter to v5.22.0 ([0b2be](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0b2bedaa15cfb84) renovate[bot])  
## 0.2.3 (2026-03-03)

### Bug Fixes

-  renaming handlaggning ([5e626](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5e626f00a1c5fa8) Ulf Slunga)  

## 0.2.2 (2026-03-03)

### Bug Fixes

-  Bump to trigger release flow ([34ea8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/34ea803ae571169) Lars Persson)  

## 0.2.1 (2026-02-06)

### Bug Fixes

-  extract final variables to properties ([96e4e](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/96e4e46c5154008) Nils Elveros)  
-  add utforarId to status update ([21237](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/2123715c3c6414a) Nils Elveros)  

### Other changes

**Send OULresponse and StatusNotifcation on replyToSubTopic**


[6221d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6221d8f00a5c1b7) Nils Elveros *2026-02-06 09:19:32*


## 0.2.0 (2026-01-15)

### Bug Fixes

-  add health check to app ([5dd5f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5dd5f65c9f542ee) Nils Elveros)  

## 0.1.1 (2025-12-18)

### Bug Fixes

-  Döper om Uppgift till OperativUppgift ([3d67b](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/3d67bbf09c6fb7e) Ulf Slunga)  

### Dependency updates

- update dependency org.mockito:mockito-junit-jupiter to v5.21.0 ([33af8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/33af87e9b85a538) renovate[bot])  
## 0.1.0 (2025-12-11)

### Features

-  update to new openapi and asyncapi specifications ([d0367](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/d0367d8f636dfab) Nils Elveros)  

### Bug Fixes

-  Hantera nullable uppgift ([dbac7](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/dbac7b9c370a12c) Ulf Slunga)  
-  missing regeltyp and dont send status update before response ([58d21](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/58d218206f15482) Nils Elveros)  
-  spotless ([53226](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/5322674e9dfdd3b) Nils Elveros)  
-  kafka configuration for all topics ([177d8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/177d8867d0ed489) Nils Elveros)  
-  Avslut changed to a more general StatusUpdate ([da756](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/da7568aa53639e4) rikrhen)  
-  Avslut sends update through proper channel ([1af1e](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1af1ef6408fd892) rikrhen)  
-  spotless... ([01038](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/01038025193faae) rikrhen)  
-  added required time parameter to mappers ([41f6f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/41f6f3cb48aacab) NilsElveros)  
-  added required time parameter to mappers ([22ee7](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/22ee7a2a4aadfac) Nils Elveros)  
-  change name of misspelled class ([78117](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/781179e01f4f30a) David Söderberg)  
-  add docker dir ([46177](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/461777b85063ef6) Ulf Slunga)  

### Dependency updates

- update dependency org.mockito:mockito-junit-jupiter to v5.20.0 ([ffabd](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/ffabd681fdf2f06) renovate[bot])  
- add renovate.json ([749bf](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/749bff0de18ee2a) renovate[bot])  
### Other changes

**Add kundbehovsflodeId to OulStatusMessage**


[f52cf](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/f52cf904bc0468b) Nils Elveros *2025-12-08 10:05:22*

**spotless**


[bc147](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/bc147499239111a) rikrhen *2025-11-12 15:27:37*

**spotless apply**


[c146d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/c146d603ad8a458) Ulf Slunga *2025-11-10 13:58:59*

**use generated code from openapi specs**


[f5cf1](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/f5cf15e943126af) Ulf Slunga *2025-11-10 13:53:50*

**Updated to use the generated models for kafka messages**


[4d8c9](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/4d8c9f77975a033) Nils Elveros *2025-11-07 14:00:08*


## 0.0.1 (2025-11-03)

### Features

-  add bandaid logic to main service of uppgiftslager ([9c63d](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/9c63d74deeebf7c) David Söderberg)  
-  add rest controller ([be71c](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/be71c3fc791a0b5) David Söderberg)  
-  add initial structure for uppgiftslager ([0d410](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/0d410ee5c5e59a8) David Söderberg)  

### Bug Fixes

-  run spotless apply to fix code structure ([02aab](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/02aab748b27fe06) David Söderberg)  
-  update classes to make it work ([6c4f4](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/6c4f474ec615e91) David Söderberg)  

### Other changes

**x permissions mvnw**


[8836a](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/8836a200cba790f) Ulf Slunga *2025-11-03 13:25:04*

**removed adding of dummy data on get**


[79ab8](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/79ab80929301ba5) Nils Elveros *2025-11-03 13:05:52*

**Some fixes to align with the RTF rule**


[1ae0f](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/1ae0fd07183ca96) Nils Elveros *2025-11-03 13:02:24*

**Continued work wiht uppgiftslager**


[a81e5](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/a81e5e9995670cb) Nils Elveros *2025-11-03 08:44:50*

**Initial commit**


[857b3](https://github.com/Forsakringskassan/rimfrost-service-oul/commit/857b39596f747b5) davidsoderberg-ductus *2025-10-30 08:49:41*


