package net.devk.my.ext.runtime;

import java.util.Optional;
import java.util.logging.Formatter;

import io.quarkus.runtime.RuntimeValue;
import io.quarkus.runtime.annotations.Recorder;

@Recorder
public class MyCustomLoggerRecoder {

    public RuntimeValue<Optional<Formatter>> initializeFormatter() {
        return new RuntimeValue<>(Optional.of(new MyFormatter()));
    }

}