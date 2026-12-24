# Configuration

This file describes how the operator configures and administers the application. The settings of the hosts are stored
in the database → [Data Model](data-model.md).

## Configuration of the Operator

The operator configures the application with environment variables. They are bound to `@ConfigurationProperties`
records and validated when the application starts →
[Code Conventions](../conventions/code-conventions.md#dependency-injection-and-configuration). An invalid or missing
required value prevents the start → WW-SET-001.

The repository contains a file `.env.example` with all variables. Variables with a default value contain it and can
be used unchanged. Secrets and values that depend on the installation, e.g. passwords or the public address, contain
placeholders → [AGENTS.md](../../AGENTS.md).

### Settings

The settings of the operator → WW-SET-001 are mapped to the following variables. The default values and allowed
values are defined in the specification.

| Setting                                       | Environment variable                       |
| --------------------------------------------- | ------------------------------------------ |
| Failed login attempts before the lock         | `WEDDINGWEBSITE_LOGIN_MAX_FAILED_ATTEMPTS` |
| Duration of the login lock in minutes         | `WEDDINGWEBSITE_LOGIN_LOCK_MINUTES`        |
| Session timeout in minutes                    | `WEDDINGWEBSITE_SESSION_TIMEOUT_MINUTES`   |
| Submissions per origin within the spam period | `WEDDINGWEBSITE_SPAM_MAX_SUBMISSIONS`      |
| Spam period in minutes                        | `WEDDINGWEBSITE_SPAM_PERIOD_MINUTES`       |
| Storage space for media in GB                 | `WEDDINGWEBSITE_MEDIA_STORAGE_SPACE_GB`    |
| Access to GitHub                              | `WEDDINGWEBSITE_GITHUB_TOKEN`              |

### Connections and Secrets

The application additionally needs the following values, which are not settings in the sense of the specification:

| Value                                                                        | Environment variable                                                                                                                         | Required                                     |
| ---------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------- |
| Public address of the website, used for links in notifications and QR codes  | `WEDDINGWEBSITE_PUBLIC_URL`                                                                                                                  | Yes                                          |
| Key for encrypting secrets in the database (SMTP password, Discord webhooks) | `WEDDINGWEBSITE_ENCRYPTION_KEY`                                                                                                              | Yes                                          |
| Database address, user and password                                          | `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`                                                          | Yes                                          |
| User and password of the database owner for the migrations                   | `SPRING_FLYWAY_USER`, `SPRING_FLYWAY_PASSWORD`                                                                                               | Yes                                          |
| Object storage address, bucket and access keys                               | `WEDDINGWEBSITE_STORAGE_ENDPOINT`, `WEDDINGWEBSITE_STORAGE_BUCKET`, `WEDDINGWEBSITE_STORAGE_ACCESS_KEY`, `WEDDINGWEBSITE_STORAGE_SECRET_KEY` | Yes                                          |
| Address of the malware scanner                                               | `WEDDINGWEBSITE_SCANNER_HOST`, `WEDDINGWEBSITE_SCANNER_PORT`                                                                                 | Yes                                          |
| Directory for incomplete uploads                                             | `WEDDINGWEBSITE_UPLOAD_DIRECTORY`                                                                                                            | No, defaults to a directory in the container |

The encryption key cannot be changed without losing the encrypted secrets. In that case, the hosts have to enter the
SMTP password and the Discord webhooks again.

## Host Account Commands

The host accounts are created and removed by the operator → WW-HOST-001. The application provides commands for this,
so that no passwords are stored in the configuration.

A command is passed as arguments when the application is started, e.g. as a short-lived second container next to the
running website:

```bash
docker compose run --rm app host create --username anna
```

Without Docker, the same command is run with `java -jar weddingwebsite.jar host create --username anna`. The command
works independently of where the application runs.

| Command                               | Purpose                                                                         |
| ------------------------------------- | ------------------------------------------------------------------------------- |
| `host create --username <name>`       | Creates a host account                                                          |
| `host set-password --username <name>` | Sets a new password, e.g. if a host forgot it                                   |
| `host list`                           | Lists all host accounts with the time until which they are locked → WW-HOST-002 |
| `host delete --username <name>`       | Deletes a host account after a confirmation                                     |

**Passwords:** A password is never passed as an argument, as it would be stored in the shell history and be visible in
the list of processes. The command asks for it without showing the input. Scripts can pass it with `--password-stdin`.

**Command mode:** If a command is passed, the application does not start the web server and no background jobs, runs
the command and exits. This way, the command can run while the website is running, without occupying its port or
sending notifications twice.

**Effect:** The command writes to the same database as the running website, so a created account can log in
immediately. The command cannot reach the browsers of the hosts directly. Instead, the running website checks the
account with every request of a session → [Flows](flows.md#login-and-session): after `host delete` or
`host set-password`, the session of the affected host ends with its next request, and a notice explains why.
