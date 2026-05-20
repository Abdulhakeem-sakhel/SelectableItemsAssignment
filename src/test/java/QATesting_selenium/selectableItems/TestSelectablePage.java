package QATesting_selenium.selectableItems;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestSelectablePage extends TestBase {

    private static final String PATH = "/selectable";

    private SelectablePage selectablePage;

    @Override
    protected String getPath() {
        return PATH;
    }

    @BeforeClass
    public void initPage() {
        selectablePage = new SelectablePage(driver);
    }

    @Test(priority = 1)
    public void selectingElementInList() {
        String itemText = "Dapibus ac facilisis in";

        assertTrue(selectablePage.isListActive());
        selectablePage.selectItemInList(itemText);
        assertTrue(selectablePage.isItemSelectedInList(itemText));
    }

    @Test(priority = 2)
    public void selectingElementInGrid() {
        String itemText = "Three";

        selectablePage.clickGridButton();
        assertTrue(selectablePage.isGridActive());
        selectablePage.selectItemInGrid(itemText);
        assertTrue(selectablePage.isItemActiveInGrid(itemText));
    }
}
