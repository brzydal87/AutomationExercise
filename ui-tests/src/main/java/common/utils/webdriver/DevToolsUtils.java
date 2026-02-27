package common.utils.webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;
import org.openqa.selenium.devtools.v124.network.Network;

import java.util.List;
import java.util.Optional;

public class DevToolsUtils {

    public void configureAdBlocking(WebDriver driver) {

        DevTools devTools = ((HasDevTools) driver).getDevTools();
        devTools.createSession();

        devTools.send(Network.enable(
                Optional.empty(),
                Optional.empty(),
                Optional.empty()
        ));

        devTools.send(Network.setBlockedURLs(List.of(
                "*doubleclick.net*",
                "*googlesyndication.com*",
                "*googleadservices.com*",
                "*adservice.google.com*",
                "*googletagmanager.com*"
        )));
    }
}
