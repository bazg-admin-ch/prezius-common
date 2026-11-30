# prezius-common

Prezius Common contains Java libraries shared by the Swiss Federal Office for Customs and Border Security's precious-metal control services. It provides reusable domain types, service data-transfer objects and integration helpers.

## Modules

- `prezius-common-core`: domain types, authorization, auditing, date-time and messaging helpers.
- `prezius-common-order-client`: client access to order-service information.

## Build and usage

Use Java 25 and Maven. Run `mvn verify` to build and test the modules, or `mvn install` to install them in a local Maven repository. Builds require access to the configured artifact repositories.

Consumers add the required module as a Maven dependency using group ID `ch.admin.bazg.prezius` and a compatible released version. These libraries are not a standalone application and do not supply a user interface or deployment environment.

## Contributions

This repository is published for transparency. We do not accept contributions from the public. See [CONTRIBUTING.md](CONTRIBUTING.md) for the contribution policy.

## License

Licensed under the [Apache License 2.0](LICENSE).
See [third-party licenses](THIRD-PARTY-LICENSES.md) for dependency notices.
