# quarkus-otel-cli

Quarkus command-line application (Java 25) that does exactly one thing on startup:

1. start one OpenTelemetry span named `cli-invocation`
2. immediately end that span

The app expects your standard OpenTelemetry environment variables to be set (for example `OTEL_SERVICE_NAME`, `OTEL_EXPORTER_OTLP_ENDPOINT`, etc.).

## Requirements

- JDK 25 installed
- `JAVA_HOME` pointing to that JDK

## Run in dev mode

Windows PowerShell:

```shell script
.\mvnw.cmd quarkus:dev
```

## Package

Windows PowerShell:

```shell script
.\mvnw.cmd package
```

## Run packaged app

Windows PowerShell:

```shell script
java -jar target/quarkus-app/quarkus-run.jar
```

Expected console output:

```text
OpenTelemetry span gestartet: cli-invocation
```

The actual export/transport is controlled by your OpenTelemetry env variables.

## Quarkus Version

`3.35.3` (latest stable at creation time)
