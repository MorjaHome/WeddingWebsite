# WeddingWebsite

[![codecov](https://codecov.io/gh/MorjaHome/WeddingWebsite/graph/badge.svg)](https://codecov.io/gh/MorjaHome/WeddingWebsite)

A small, self-hosted web application for a wedding. It gives guests all relevant information at a glance,
lets them respond to the invitation and makes it easy to share photos and videos of the day.

Guests never need an account. They open the website via the QR code or link of their invitation, so that it cannot be
used by strangers and is not listed by search engines. Only the host area is protected by a login and it is not linked
anywhere on the public website.

## Features

The following table gives an overview. The detailed behavior of the website is defined in the
[functional specification](docs/specification/README.md), its structure in the
[technical design](docs/design/README.md).

| Area                      | Description                                                                                                                                                                                                                          |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Landing page**          | Welcomes guests and shows the most important information at a glance. Texts and images are maintained by the host.                                                                                                                   |
| **Response (RSVP)**       | Guests accept or decline the invitation using a form and can edit their response via an edit link. The questions are configurable by the host. New responses are stored and the hosts are notified by e-mail and/or Discord webhook. |
| **Wish list**             | A list of gift ideas for inspiration, maintained by the host.                                                                                                                                                                        |
| **FAQ**                   | Frequently asked questions and their answers, maintained by the host.                                                                                                                                                                |
| **Photo & video sharing** | Guests upload photos and videos via a QR code or link. Access to the media is restricted to the host, who can share read access via a separate link or QR code.                                                                      |
| **Host area**             | A protected area to manage all content and settings.                                                                                                                                                                                 |

## Tech Stack

| Layer          | Technology                                                |
| -------------- | --------------------------------------------------------- |
| Backend        | Java, Spring Boot                                         |
| Frontend       | Angular, TypeScript                                       |
| Database       | PostgreSQL with Flyway migrations                         |
| Object storage | [Garage](https://garagehq.deuxfleurs.fr/) (S3-compatible) |
| Reverse proxy  | Caddy                                                     |
| Deployment     | Docker / Docker Compose                                   |
| CI             | GitHub Actions                                            |

### Architecture

```
Internet ──► Caddy (HTTPS) ──► app (Spring Boot + Angular build) ──┬──► PostgreSQL
                                                                    └──► Garage (S3)
```

The Angular application is built and served by the Spring Boot application, so the whole application is
shipped as a single container image. The database and the object storage are only reachable from within
the internal Docker network.

## Getting Started

> [!NOTE]
> The application is not implemented yet. Setup instructions for local development will be added here
> as soon as the project skeleton exists.

## Contributing

Contributions are welcome. Please read the [Contributing Guidelines](CONTRIBUTING.md) and the
[Code of Conduct](https://github.com/MorjaHome/.github/blob/main/CODE_OF_CONDUCT.md)
of the `MorjaHome` organization before you start.

Bugs and feature ideas can be submitted as [GitHub Issues](https://github.com/MorjaHome/WeddingWebsite/issues).

## Security

Please do **not** report security vulnerabilities through public issues.
See the [Security Policy](SECURITY.md) for how to report them privately.

## License

This project is licensed under the [GNU General Public License v3.0](LICENSE).
