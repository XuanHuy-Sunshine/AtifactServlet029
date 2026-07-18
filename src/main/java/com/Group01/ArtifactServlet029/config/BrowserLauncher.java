package com.Group01.ArtifactServlet029.config;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@SpringBootApplication
@Component
public class BrowserLauncher {

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser() {

        try {

            Runtime.getRuntime().exec(
                "rundll32 url.dll,FileProtocolHandler http://localhost:8080/ArtifactServlet029/HelloServlet_sitemesh"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}