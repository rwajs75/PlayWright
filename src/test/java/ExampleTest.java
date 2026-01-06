import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExampleTest {

    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
            BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null));
            context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
            Page page = context.newPage();
            page.navigate("https://google.com");
            final Locator acceptAll = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Zaakceptuj wszystko"));
            acceptAll.click();
            final Locator searchFill = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Szukaj"));
            searchFill.fill("playwright");
            searchFill.press("Enter");
            page.waitForLoadState(LoadState.NETWORKIDLE);
            System.out.println(page.title());
            context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get(String.format("target\\trace\\%s_%s.zip",
                    ExampleTest.class.getSimpleName(),
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH_mm_ss"))))));
            browser.close();
        }
    }

}
