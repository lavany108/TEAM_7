# Team handoff and merge plan

## Shared contract

Everyone begins from the exact same starter commit. Keep the existing package `com.angaarlabs.studio`, route names, and model fields. The persistent models are `CaseStudy`, `Service`, `Inquiry`, and `Admin`. Do not rename shared model/repository classes. The initial implementation already includes the complete user flow and sample data; teammates can refine their assigned area without overlapping other branches.

## Branch assignments

### You — integration and backend (`feature/backend`)
Own `src/main/java/**`, `src/main/resources/application.properties`, `pom.xml`, and this README. Keep APIs and model fields stable. Check inquiries are persisted, inquiry status updates are protected, and admin routes are protected. Choose and configure production database credentials before deployment.

### Teammate 1 — public pages (`feature/frontend-pages`)
Own `src/main/resources/templates/home.html`, `work.html`, `case-study.html`, `services.html`, `about.html`, `contact.html`, and `fragments/**`. Do not edit Java controllers, admin templates, or `site.css`. Preserve the existing routes and Thymeleaf model names (`featured`, `studies`, `study`, `services`, `inquiry`, `categories`, `activeCategory`, `query`, `submitted`). Keep the work search query when category filters are selected.

### Teammate 2 — visual system and responsive behavior (`feature/frontend-design`)
Own `src/main/resources/static/css/site.css` and `src/main/resources/static/js/site.js`. Do not change templates or Java. Keep shared CSS selectors and mobile navigation working; preserve keyboard focus visibility, project search styling, inquiry-status controls, and the reduced-motion rule.

### Teammate 3 — admin screens and content (`feature/admin-content`)
Own `src/main/resources/templates/admin/**` only. Do not edit Java, shared public templates, or CSS. Keep form field names aligned with `CaseStudy` and `Inquiry.Status`; preserve Spring Security's CSRF-enabled status and case-study POST forms.

## Low-conflict merge sequence

1. Push the starter project to `main` first so every branch has the same baseline.
2. Each teammate creates their branch from that baseline and copies/edits only their assigned paths.
3. Review each PR for accidental edits outside the ownership list. Ask the author to remove unrelated file changes before merge.
4. Merge `feature/backend`, then `feature/frontend-design`, `feature/frontend-pages`, and `feature/admin-content`. Since the ownership areas are distinct, these should merge without overlapping edits.
5. If the same file is changed on two branches, do not force-push or accept one side blindly. Keep the version with route/model compatibility, then reapply the intended visual/content change.
6. After merge, run `mvn spring-boot:run` and walk the demo checklist below.

## Teammate delivery checklist

- Commit only the files in your assignment.
- Pull the latest `main` before opening your PR; resolve any unexpected changes locally.
- Include a short PR note listing edited paths and what you checked.
- Do not change controller route mappings or shared model fields without coordinating with the backend owner.

## Demo checklist

- Search `/work`, filter by category while keeping the search term, and open a case study.
- Submit a valid inquiry, confirm it appears in `/admin`, and change its status.
- Submit invalid form data and confirm browser/server validation prevents saving.
- Sign in at `/admin/login`, add/edit/delete a case study, and verify the public work listing.
- Use the site on a narrow mobile viewport, navigate with the keyboard, and enable reduced motion.

## Note about copying work

A branch contains a complete project snapshot, not just one folder. If your teammates receive ZIP files, ask them to extract their assignment into a branch checkout of the shared starter repo and commit only the assigned paths. Avoid merging separate ZIP snapshots as whole repositories; that is a common source of accidental file replacement.
