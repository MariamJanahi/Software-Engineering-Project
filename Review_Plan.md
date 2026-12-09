**Project:** "Book Tracker And Reading Journal System"

## Phase 6: Review Plan

Each member reviews another member's code and suggests improvements. The coder makes the changes, then the reviewer checks them and confirms. We do the reviews on GitHub using GitHub flow.

### Reviewers

| Reviewer | Reviews | Use case |
|---|---|---|
| Mariam Janahi | Aisha Nabeel | Tracking Reading Progress |
| Aisha Nabeel | Khadija Saeed Albasri | Managing Reading Journal |
| Khadija Saeed Albasri | Noor Khalil Ali | Viewing Reading Status |
| Noor Khalil Ali | Mariam Janahi | Managing Books |

### Steps

1. The reviewer reads the coder's use case folder and opens an issue called "Code review: (use case)" with the suggestions, and assigns it to the coder.
2. The coder makes the changes on a new branch.
3. The coder opens a pull request into main that links the issue. The GitHub Actions workflow runs the tests on it.
4. The reviewer checks the changes in the pull request and comments if anything still needs fixing.
5. When it's done, the reviewer approves the pull request and the coder merges it.

### What we check

- The code works and handles wrong input
- The presentation, business and data layers are kept separate
- Names are clear and there's no repeated code
- Every class and method has comments
- The JUnit tests cover the main cases
- The workflow passes on the pull request

### Dates

| Date | What |
|---|---|
| 9 December | Plan posted, reviewers open their issues |
| 10 December | Coders make changes and open pull requests |
| 11 December | Reviewers approve, pull requests merged |
| 12 December | Submission |
