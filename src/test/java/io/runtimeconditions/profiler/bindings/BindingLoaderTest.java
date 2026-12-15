package io.runtimeconditions.profiler.bindings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BindingLoaderTest {

    @Test
    void identicalExtensionIdsAreAccepted() {
        assertTrue(BindingLoader.extensionIdMatches(
            "redis", "redis"));
    }

    @Test
    void appendedFilePathIsRejected() {
        assertFalse(BindingLoader.extensionIdMatches(
            "redis",
            "redis/runtimeconditions.extension.yaml"));
    }

    @Test
    void identicalIdsWithFilePathAreAccepted() {
        String id = "redis/runtimeconditions.extension.yaml";
        assertTrue(BindingLoader.extensionIdMatches(id, id));
    }
}
