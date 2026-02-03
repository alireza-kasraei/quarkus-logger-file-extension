package net.devk.my.ext.deployment;

import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.annotations.ExecutionTime;
import io.quarkus.deployment.annotations.Record;
import io.quarkus.deployment.builditem.FeatureBuildItem;
import io.quarkus.deployment.builditem.LogConsoleFormatBuildItem;
import net.devk.my.ext.runtime.MyCustomLoggerRecoder;

class MyExtProcessor {

    private static final String FEATURE = "my-ext";

    @BuildStep
    FeatureBuildItem feature() {
        return new FeatureBuildItem(FEATURE);
    }

    @BuildStep
    @Record(ExecutionTime.RUNTIME_INIT)
    LogConsoleFormatBuildItem setup(MyCustomLoggerRecoder loggerRecoder) {
        return new LogConsoleFormatBuildItem(loggerRecoder.initializeFormatter());
    }

    @BuildStep
    @Record(ExecutionTime.RUNTIME_INIT)
    LogFileFormatBuildItem setupFile(MyCustomLoggerRecoder loggerRecoder) {
        return new LogFileFormatBuildItem(loggerRecoder.initializeFormatter());
    }

}
