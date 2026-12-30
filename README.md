# Java AIT - 502! 
Hey, what's good! So this is my repository for my first course of my first semester in graduate school, AIT 502 at George Mason University! -  Go Pats!

![GMU1](https://github.com/user-attachments/assets/de435b98-03e4-4136-8752-2e62fd6004f3)




  - Pretty excited, so to make things easier, here is a walkthrough on version control and updating via Egit
  
  **Youtube Video tutorial:** [EGit Plugin in Eclipse IDE](https://www.youtube.com/watch?v=nZw9p6yN6QQ)
- Allows you to make git commits via Eclipse using the EGit Eclipse plugin


-   **If you encounter issues with credential input for GitHub in Egit, this is due to the inability to prompt for MFA if enabled in github**
  -  In that case, ***generate a personal token*** from the GitHub settings, and ***input it as the password field in Egit***

  - [Official Github walkthrough on Classic Token](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/managing-your-personal-access-tokens#creating-a-personal-access-token-classic)
  - [Link to generate key in GitHub:](https://github.com/settings/tokens)

## Current Eclipse project layout

The Eclipse Java 21 project is in `java/`. All existing course packages and resources remain in `java/src/`.

### Set up on another Windows workstation

1. Clone the repository using Git or Eclipse (EGit): `https://github.com/giometro43/AIT502.git`, branch `master`.
2. In Eclipse, select **File > Import > General > Existing Projects into Workspace** and choose the cloned repository's `java` directory. Leave **Copy projects into workspace** unchecked so edits remain in the Git working tree.
3. Select the existing project and ensure JavaSE-21 is available in Eclipse.
4. For future work, pull before editing and use **Team > Commit** then **Push** (or **Commit and Push** where available). The remote is `origin`, branch `master`. Authenticate using your own GitHub credentials or a supported credential manager; never commit tokens.

The current practice class is `java/src/Module_1A_Predefined_Data_Types.java`.

## AIT 502 retake study workspace

The original course code and sample files remain in `java/src/m1a` through `java/src/m7b`. They are reference solutions, not the new practice workspace.

- `java/src/Module_1A_Predefined_Data_Types.java` — your two existing knowledge checks, including your latest revision; its logic is intentionally unchanged.
- `java/src/practice/` — 18 new practice classes based on the syllabus, including all modules 1A–6B, project design/implementation and final review.
- `java/src/retake/` — 128 independent assignment retake shells, one for each older Java source file, organized under the original module or the cumulative review package. Each includes a rewritten practice prompt and a reference path; no implementation is included.

### Study sequence

1. Work through `practice.m1a` to `practice.m6b` in syllabus order, using the relevant `retake.m*` package for extra problems.
2. Attempt each retake before opening its old source file. Complete all solutions yourself in the empty class shells; do not copy code from the originals.
3. Use `practice.m7a`, `practice.m7b` and `practice.m8` for design, project implementation and cumulative review.
4. Commit finished attempts regularly so they can be reviewed and graded without revealing solutions. The new exercises are original study prompts, not official graded assignments.

The original repository lacks old Module 6A and 6B exercises; fresh practice classes cover both. Original text input files stay in their old paths; use project-relative paths when reading them. Existing source files may still contain historical machine-specific paths or pre-existing issues.
