package de.andre;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class OtelCliApplication implements QuarkusApplication {

    @Inject
    OpenTelemetry openTelemetry;

    public static void main(String... args) {
        Quarkus.run(OtelCliApplication.class, args);
    }

    @Override
    public int run(String... args) {
        Tracer tracer = openTelemetry.getTracer("de.andre.quarkus-otel-cli", "1.0.0");
        Span span = tracer.spanBuilder("cli-invocation").startSpan();

        try (Scope ignored = span.makeCurrent()) {
            System.out.println("OpenTelemetry span gestartet: cli-invocation");
            return 0;
        } catch (RuntimeException ex) {
            span.recordException(ex);
            span.setStatus(StatusCode.ERROR);
            return 1;
        } finally {
            span.end();
        }
    }
}