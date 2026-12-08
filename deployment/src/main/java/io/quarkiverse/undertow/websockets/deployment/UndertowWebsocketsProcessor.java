package io.quarkiverse.undertow.websockets.deployment;

import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.FeatureBuildItem;

class UndertowWebsocketsProcessor {

    private static final String FEATURE = "undertow-websockets";

    @BuildStep
    FeatureBuildItem feature() {
        return new FeatureBuildItem(FEATURE);
    }
}
