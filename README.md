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
