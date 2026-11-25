# Project Automation

Java 21 / Spring Boot task management lab. GitHub Actions proposes one backlog task daily at 08:00 Sri Lanka, validates with Maven and publishes passing changes on a separate review branch. Review and merge before the next run to advance the backlog. No automatic merge.

## Setup
Add repository Actions secret `OPENAI_API_KEY` (API billing separate from ChatGPT). Optionally set repository variable `OPENAI_MODEL` (default `gpt-4.1-mini`). Enable Actions and run Daily AI development manually once. Review all generated code and tests before merging. Source code is sent to the API; never include confidential data. Generated code is untrusted and string filters are not a sandbox. Failed tests, exhausted backlog or API errors prevent commits. Scheduled runs may be delayed.
