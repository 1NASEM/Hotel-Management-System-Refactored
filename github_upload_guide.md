# Task 3: Git & GitHub Beginner Guide (eLearning Submission)

Congratulations! You have refactored your Hotel Management System to be secure, clean, and bug-free. Now, it's time to upload it to **GitHub** and submit your work to your instructor via **eLearning**.

Here is a simple, step-by-step guide written especially for beginners to make this process painless!

---

## Step 1: Install Git (If you haven't already)
Git is a tool that tracks changes in your files. GitHub is the website where we store those files online.
1. Download Git for Windows from the official site: [git-scm.com/downloads](https://git-scm.com/downloads)
2. Open the downloaded `.exe` installer.
3. Click **Next** on all the options (the default settings are perfect for beginners).
4. Click **Install** and then **Finish**.

---

## Step 2: Set Up a GitHub Account
1. Go to [github.com](https://github.com) and click **Sign Up** in the top right.
2. Choose a username, enter your email, and create a strong password.
3. Verify your email address.

---

## Step 3: Create a New Repository (Repo) on GitHub
A "repository" (or "repo") is like a folder for your project on GitHub's website.
1. Log in to [github.com](https://github.com).
2. In the top-right corner, click the **`+`** icon and select **New repository**.
3. **Repository Name:** Call it `Hotel-Management-System-Refactored`.
4. **Description:** Type `Refactored Hotel Management System with secure database operations and a UML diagram.` (Optional).
5. **Public/Private:** Choose **Public** (so your instructor/eLearning can see it!).
6. **Do NOT** check any checkboxes for adding a README, .gitignore, or license (we already have our own files).
7. Click the green **Create repository** button.
8. You will see a page with quick-setup commands. Keep this page open!

---

## Step 4: Initialize Git in Your Project Folder
Now we will tell Git to start tracking our project files on your computer.
1. Open the project folder on your computer: `D:\Hotel-Management-System-Java-Source-Code`
2. Right-click anywhere in the empty space inside the folder and select **Git Bash Here** (this opens a friendly terminal).
3. In the terminal window that opens, run the following commands by typing them and pressing **Enter** after each:

```bash
# 1. Initialize Git in this folder
git init

# 2. Tell Git who you are (use your GitHub email & username)
git config --global user.email "your-email@example.com"
git config --global user.name "YourGitHubUsername"

# 3. Add all your files to the staging area (this prepares them to be saved)
git add .

# 4. Save your files inside Git with a descriptive message
git commit -m "Initial commit: Refactored database operations to use secure parameterized queries and added UML Class Diagram guide"
```

---

## Step 5: Link Your Local Git to GitHub and Push!
Now we will connect the Git on your computer to the repository you created on GitHub.
1. Go back to your browser page where you created the GitHub repo.
2. Under the section "**…or push an existing repository from the command line**", copy the commands there. They will look exactly like this:

```bash
# 1. Rename the main branch to 'main'
git branch -M main

# 2. Tell Git the web address of your GitHub repository (replace with your actual link!)
git remote add origin https://github.com/YourGitHubUsername/Hotel-Management-System-Refactored.git

# 3. Upload your code to GitHub!
git push -u origin main
```
3. Paste these commands into your **Git Bash terminal** (Right-click in the Git Bash terminal and select **Paste**, then press **Enter**).
4. A window might pop up asking you to log in to GitHub to authorize the upload. Just click **Sign in with your browser** and approve it.
5. Your files will upload! Once it's finished, refresh your GitHub page in your browser. You will see your beautiful code, the refactored database classes, and your `uml_guide.md`!

---

## Step 6: Submit via eLearning
1. On your GitHub repository page in the browser, copy the URL from the address bar (it should look like `https://github.com/YourGitHubUsername/Hotel-Management-System-Refactored`).
2. Log in to your university or school **eLearning** portal.
3. Open the assignment page for this project.
4. Paste your GitHub repository URL into the text submission box or submission field.
5. Click **Submit**!

You are all done! You've reverse engineered the project, refactored it for security and correctness, and pushed it to GitHub like a professional developer!
