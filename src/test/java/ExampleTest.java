import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

import java.util.List;

public class ExampleTest {

    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions().setViewportSize(null));
            Page page = context.newPage();
            page.navigate("https://google.com");
            final Locator acceptAll = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Zaakceptuj wszystko"));
            acceptAll.click();
            final Locator searchFill = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Szukaj"));
            searchFill.fill("playwright");
            searchFill.press("Enter");
            page.waitForLoadState(LoadState.NETWORKIDLE);
            System.out.println(page.title());
            browser.close();
        }
    }

}
