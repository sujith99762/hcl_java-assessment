# Git and GitHub – Practice Notes

**Task:** Put the HCL Java assignments on GitHub and learn the everyday Git workflow, branching, and conflict handling.

---

## 1. What is Git?

- **Git** is a *distributed version control system*. Every developer has the full history on their own laptop.
- **GitHub** is a website that hosts Git repositories online so a team can share them.
- The three areas a file moves through:

```
Working Directory  --git add-->  Staging Area  --git commit-->  Local Repo  --git push-->  GitHub (remote)
```

---

## 2. One-time setup

```bash
git --version
git config --global user.name  "Your Name"
git config --global user.email "your-email@example.com"
git config --list
```

### SSH key (so you don't type a password on every push)

```bash
ssh-keygen -t ed25519 -C "your-email@example.com"   # press Enter for defaults
cat ~/.ssh/id_ed25519.pub                             # macOS / Linux: copy the public key
# PowerShell alternative: Get-Content $HOME/.ssh/id_ed25519.pub
# GitHub -> Settings -> SSH and GPG keys -> New SSH key -> paste
ssh -T git@github.com                                 # test: "Hi <username>!"
```

---

## 3. Starting a repository

| Situation | Command |
|---|---|
| New project on my laptop | `git init` |
| Project already on GitHub | `git clone <url>` |
| Connect local repo to GitHub | `git remote add origin <url>` |
| Check the connected remote | `git remote -v` |

---

## 4. Daily workflow

```bash
git status                     # what changed?
git add Day_1.java             # stage one file
git add .                      # stage everything
git commit -m "Add Day 1 attendance task"
git push origin main           # upload
git pull origin main           # download + merge latest changes
git log --oneline --graph      # short history
git diff                       # see unstaged changes
```

### Undoing mistakes

| Mistake | Fix |
|---|---|
| Staged a file by mistake | `git restore --staged file.java` |
| Want to throw away local edits | `git restore file.java` |
| Wrong last commit message | `git commit --amend -m "new message"` |
| Undo a pushed commit safely | `git revert <commit-id>` |

---

## 5. `.gitignore`

These patterns keep generated files and editor-specific files out of future commits. `.gitignore` does not remove files that Git already tracks. For this repo:

```gitignore
# compiled Java files and build output
*.class
out/
target/

# IDE folders
.vscode/
.idea/

# OS junk
.DS_Store
Thumbs.db
```

> If a file was already committed before adding it to `.gitignore`, remove it from tracking with
> `git rm --cached -- "file name.class"`

---

## 6. Branches

A branch is a separate line of work. `main` should always have working code.

```bash
git branch                     # list branches
git branch feature/sql         # create
git switch feature/sql         # move to it   (old way: git checkout feature/sql)
git switch -c feature/streams  # create + move in one step
git push -u origin feature/sql # push branch to GitHub
git branch -d feature/sql      # delete after merging
```

### Merge vs Rebase

| | `git merge feature` | `git rebase main` |
|---|---|---|
| What it does | Joins two histories with a **merge commit** | Replays my commits **on top of** main |
| History | Shows the real branch shape | Straight, clean line |
| Safe on shared branches? | Yes | No – never rebase commits others already pulled |

```bash
# merge
git switch main
git merge feature/sql

# rebase
git switch feature/sql
git rebase main
```

---

## 7. Merge conflicts

A conflict happens when two branches changed the **same lines** of the same file.

Git marks the file like this:

```text
<<<<<<< HEAD
double gst = price * 0.18;
=======
double gst = price * 0.12;
>>>>>>> feature/gst-change
```

Steps to solve:

1. Open the file and keep the correct code (delete the `<<<<<<<`, `=======`, `>>>>>>>` lines).
2. `git add <file>`
3. `git commit` (for merge) or `git rebase --continue` (for rebase)
4. To cancel instead: `git merge --abort` / `git rebase --abort`

---

## 8. Quick revision

- `add` → staging, `commit` → local history, `push` → GitHub
- `pull` usually fetches and then merges (unless configured to rebase)
- `clone` once, `pull` every day
- Make a branch for every new task, merge into `main` when it works
