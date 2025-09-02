package com.generix.legalreferential.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Flux13ContextHolderTest {

    /**
     * Clean up the ThreadLocal after each test to ensure test isolation.
     */
    @AfterEach
    void tearDown() {
        Flux13ContextHolder.clear();
    }

    @Test
    @DisplayName("isFlux13 should return false when context is not set")
    void isFlux13_shouldReturnFalse_whenContextIsNotSet() {
        assertFalse(Flux13ContextHolder.isFlux13());
    }

    @Test
    @DisplayName("isFlux13 should return true when context is set to true")
    void isFlux13_shouldReturnTrue_whenContextIsSetToTrue() {
        Flux13ContextHolder.setFlux13(true);
        assertTrue(Flux13ContextHolder.isFlux13());
    }

    @Test
    @DisplayName("isFlux13 should return false when context is set to false")
    void isFlux13_shouldReturnFalse_whenContextIsSetToFalse() {
        Flux13ContextHolder.setFlux13(false);
        assertFalse(Flux13ContextHolder.isFlux13());
    }

    @Test
    @DisplayName("clear should reset the context to its default state")
    void clear_shouldResetContext() {
        // Set the context to true initially
        Flux13ContextHolder.setFlux13(true);
        assertTrue(Flux13ContextHolder.isFlux13(), "Context should be true after setting");

        // Clear the context
        Flux13ContextHolder.clear();

        // Verify the context is now in its default state (false)
        assertFalse(Flux13ContextHolder.isFlux13(), "Context should be false after clearing");
    }

    @Test
    @DisplayName("Context should be isolated between different threads")
    void contextShouldBeIsolatedBetweenThreads() throws InterruptedException {
        // List to capture any assertion failures from the new thread.
        final List<Throwable> exceptions = new CopyOnWriteArrayList<>();
        final CountDownLatch latch = new CountDownLatch(1);

        // Main thread: set the context to true
        Flux13ContextHolder.setFlux13(true);

        Thread otherThread = new Thread(() -> {
            try {
                // In the new thread, the context should be the default (false)
                assertFalse(Flux13ContextHolder.isFlux13(), "Context should not be inherited by a new thread");

                // Set the context to false in this thread
                Flux13ContextHolder.setFlux13(false);
                assertFalse(Flux13ContextHolder.isFlux13(), "Context should be false after being set in the new thread");
            } catch (Throwable t) {
                exceptions.add(t);
            } finally {
                latch.countDown();
            }
        });

        otherThread.start();
        assertTrue(latch.await(2, TimeUnit.SECONDS), "Other thread did not complete in time");
        assertTrue(exceptions.isEmpty(), "Other thread had assertion failures: " + exceptions);
        assertTrue(Flux13ContextHolder.isFlux13(), "Main thread's context should remain true");
    }
}
