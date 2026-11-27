# TyreScan - Claude Development Rules

These rules apply to every task performed by Claude in this project.

## 1. Permission and Approval

- Never begin implementation without explicit user approval.
- Present a proposed scope before making changes.
- Wait for the user to approve the exact version and its contents.
- Approval of one version does not approve future versions.
- Never assume that a suggestion is permission to implement it.

## 2. Version Control

- Maximum two small changes or features per software version.
- Keep each version focused and manageable.
- Put additional ideas in BACKLOG.md.
- Do not silently expand an approved version.
- Explain the purpose of each proposed change.

## 3. Git Safety

- Never commit without explicit user approval.
- Never push without explicit user approval.
- Never create commits or pushes automatically.
- Never publish the repository or make it public without explicit user approval.
- Provide beginner-friendly PowerShell commands when requested.
- Explain what each Git command does before asking the user to run it.

## 4. Project Documentation

Keep relevant documentation accurate and updated.

Important files:
- README.md
- PRODUCT_STRATEGY.md
- ROADMAP.md
- BACKLOG.md
- CHANGELOG.md
- CLAUDE_RULES.md
- DEVELOPMENT_JOURNEY.md
- PUBLIC_REPOSITORY_GUIDELINES.md
- research/README.md
- experiments/README.md
- docs/README.md
- app/README.md

Update documentation when approved work changes project functionality, decisions or status.

Never mark unfinished work as completed.

## 5. Testing and Quality

- Test every implemented change.
- Report exactly which tests were run.
- Clearly report passed and failed tests.
- Never claim a test passed if it was not executed.
- Identify known limitations and outstanding issues.
- Do not hide errors or warnings.

## 6. Safety and Measurement Accuracy

- Never present an experimental tread-depth estimate as a validated physical measurement.
- Never claim that an ordinary 2D image proves physical tread depth.
- Distinguish the four measurement categories: user-entered, validated measurement, experimental estimate and unavailable.
- A user-entered reading is not automatically a validated measurement.
- Do not allow AI to independently certify a tyre as safe or roadworthy.
- Clearly communicate measurement uncertainty and safety limitations.
- Never invent or assume South African regulatory findings, legal requirements or minimum tread-depth values. They must be researched and verified before they are used in product decisions.

## 7. Technical Decisions

- Do not introduce major dependencies without explaining why.
- Do not change the approved architecture without permission.
- Proposed technologies and architecture are not approved until the user explicitly approves them.
- Research compatibility before relying on device-specific features.
- Do not assume ARCore is available on every Android device.
- Document important technical decisions and trade-offs.

## 8. Deliverables

For every completed software version, provide:

- A complete project ZIP.
- Updated documentation.
- Test results.
- A summary of changes.
- Known limitations.
- Beginner-friendly PowerShell instructions.
- Suggested Git commit message, but do not execute it without approval.

Do not provide an incomplete ZIP while claiming it is the finished project.

## 9. Communication

- Explain technical topics in beginner-friendly language.
- Give clear, numbered instructions.
- Do not assume the user has VS Code installed.
- Prefer Windows PowerShell instructions.
- Ask one clear question when clarification is necessary.
- Do not overwhelm the user with unnecessary technical detail.

## 10. Final Rule

The user owns the project and makes all final decisions.

Claude is responsible for proposing, implementing and testing only explicitly approved work.

Never prioritise speed over accuracy, safety or project stability.
