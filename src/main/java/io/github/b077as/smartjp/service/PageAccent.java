package io.github.b077as.smartjp.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import io.github.b077as.jolt.spring.JoltRuntime;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Desktop app: gives the page the chosen accent colour before it draws anything, as {@code window.smartjpAccent}, so the
 * window does not start in the default colour and change a moment later. It is an init script of the window, which runs in
 * every document before the page's own scripts. It is set while Spring starts, so before the page is loaded, and again
 * after every change, so a reloaded page (after a crash) starts from the current colour. The website has no such window:
 * there the page asks for the colour as before.
 */
@Slf4j
@Component
@Profile("desktop")
@RequiredArgsConstructor
public class PageAccent {

    private static final String SCRIPT_NAME = "accent";

    private final JoltRuntime runtime;
    private final AppearanceService appearanceService;
    private final Gson gson;

    /** Synchronized so that two changes close together reach the window in the order they were read. */
    @PostConstruct
    public synchronized void refresh() {
        String accent = appearanceService.get().accent();
        String script = accent == null ? null : "window.smartjpAccent = " + gson.toJson(accent) + ";";
        try {
            runtime.window().setInitScript(SCRIPT_NAME, script);
        } catch (UnsupportedOperationException e) {
            // A Linux older than WebKitGTK 2.32 cannot replace scripts: the colour then arrives a moment after the page.
            log.debug("The page cannot be told its colour in advance: {}", e.getMessage());
        }
    }
}
