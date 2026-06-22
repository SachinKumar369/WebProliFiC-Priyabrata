package pages.RQ.RQTempCreate;

import baselibrary.BaseTest;
import com.aventstack.extentreports.Status;
import datahandlers.ExcelHandler;
import extentreports.ExtentTestManager;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DynamicWait;
import utils.Utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.stream.Stream;

public class TempCreate {
    public static String RequisitionNumber;
    @FindBy(id = "btnOK")
    private static WebElement OKBtn;
    @FindBy(id = "LinkProduct3")
    private static WebElement SystemAdmin;
    @FindBy(id = "divmodule_1")
    private static WebElement other;
    @FindBy(xpath = "//*[@title='PS13 Admin Panel']")
    private static WebElement AdminPanel;
    @FindBy(id = "cphBody_btnBrowsing")
    private static WebElement Browsing;
    @FindBy(id = "ddlSelectmodule_Browsing")
    private static WebElement selectWish;
    @FindBy(id = "Name_0_0")
    private static WebElement clickChain;
    @FindBy(id = "Name_0_0")
    private static WebElement Log;
    @FindBy(id = "LinkProduct3")
    private static WebElement SystemAdmin1;
    String uniqueName;
    /**
     * Web Elements
     */
    @FindBy(xpath = "//select[@id=\"cphHeader_ddlPropertyList\"]")
    private WebElement SwitchTo;
    @FindBy(xpath = "//a[@id='LinkProduct2']")
    private WebElement Inventory;
    @FindBy(id = "divmodule_2")
    private WebElement InventoryModule;
    @FindBy(xpath = "//a[@title=\"OFB02 Requisition Templates\"]")
    private WebElement ReqTemplate;
    @FindBy(xpath = "//input[@id=\"cphDialogHeader_btnAddRecords\"]")
    private WebElement AddBtn;
    @FindBy(xpath = "//select[@id='cphBody_ddlTemplateType']")
    private WebElement TemplateType;
    // @FindBy(xpath)
    @FindBy(id = "cphDialogHeader_btnAddRecords")
    private WebElement Add;
    @FindBy(id = "cphBody_ddlTemplateType")
    private WebElement TempType;
    @FindBy(id = "cphBody_txtTemplateId")
    private WebElement TempName;
    @FindBy(id = "cphBody_txtStore")
    private WebElement Store;
    @FindBy(id = "cphBody_txtDepartment")
    private WebElement Departmet;
    @FindBy(id = "cphBody_txtRemarks")
    private WebElement Remark;
    @FindBy(id = "cphBody_btnAddRow")
    private WebElement AddRow;
    @FindBy(id = "cphBody_imgStore")
    private WebElement StoreImg;
    @FindBy(xpath = "//input[@id=\"item_id_2_1\"]")
    private WebElement ItemSearch;
    @FindBy(xpath = "//input[@id=\"col_0\"]")
    private WebElement ItemFilter1;
    @FindBy(xpath = "//a[normalize-space()='Requisitions']")
    private WebElement Requisitions;
    @FindBy(id = "cphBrowserHeader_btnAddNew")
    private WebElement AddButton;
    @FindBy(id = "cphBody_imgRequisitionType")
    private WebElement RequisitationType;
    @FindBy(xpath = "//input[@id='col_1']")
    private WebElement Filter;
    @FindBy(id = "btnOK")
    private WebElement FirstColumn;
    @FindBy(id = "cphBody_imgFromDeptStore")
    private WebElement FromDepartment;
    @FindBy(xpath = "//td[@class=\"ControlItemStyle\"][2]")
    private List<WebElement> DepartmentList;
    @FindBy(id = "cphBody_imgToDeptStore")
    private WebElement ToDepartment;
    @FindBy(id = "cphBody_btnEnterItemDetails")
    private WebElement EnterItemDetail;
    @FindBy(xpath = "//img[@id=\"img_item_id_1_0\"]")
    private WebElement ItemDropdown;
    @FindBy(xpath = "//td[@class=\"ControlItemStyle\"][1]")
    private List<WebElement> Item;
    @FindBy(xpath = "//input[@id='col_0']")
    private WebElement ItemFilter;
    @FindBy(xpath = "//input[@id=\"qty_req_7_0\"]")
    private WebElement RequestQuantity;
    @FindBy(id = "cphBody_btnAddRow_Top")
    private WebElement AddRow1;
    @FindBy(id = "cphDialogHeader_btnSave")
    private WebElement SaveButton;
    @FindBy(id = "lblErrorDesc")
    private WebElement ProductConfirmation;
    @FindBy(xpath = "//input[@id='btnOK']")
    private WebElement OkButton;
    @FindBy(xpath = "//img[@id=\"cphBody_imgIndentDept\"]")
    private WebElement IndendDepartment;
    @FindBy(xpath = "//img[@id=\"img_item_id_2_0\"]")
    private WebElement SearchItem;
    @FindBy(xpath = "//*[starts-with(@id,'sl_no_8_')]")
    private List<WebElement> quantity1;
    @FindBy(xpath = "//*[starts-with(@id,'item_id_2_')]")
    private List<WebElement> Items;
    @FindBy(id = "cphBody_txtRequisitionType")
    private WebElement Requisition;
    /**
     * Constructor
     */
    public TempCreate(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public static void setRequisitionNumber(String requisitionNumber) {

        RequisitionNumber = requisitionNumber;
    }

    public static void ApplicationProgError() {
        try {
            String homepage = "https://qc2web.prologicfirst.in/WISH/Common/frmMultiPage.aspx?pgName=WishProduct&form_id=frmWishProduct";
            //Utilities.Click(OKBtn);
            BaseTest.getDriver().navigate().to(homepage);
            try {
                BaseTest.getDriver().switchTo().alert().accept();
            } catch (Exception e) {
                System.out.println("Inside catch block : No alert is present");
            }

            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");

            WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            wait.until(ExpectedConditions.elementToBeClickable(SystemAdmin));
            Utilities.Click(BaseTest.getDriver(), SystemAdmin);
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.Click(other);
            Utilities.Click(AdminPanel);
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.Click(Browsing);
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            BaseTest.getDriver().switchTo().frame("iframeimgDlgBrowse");


            try {
                Utilities.selectBy("value", selectWish, "WISHLOG");
                Utilities.DoubleClick(clickChain);
            } catch (Exception e) {
                Select select = new Select(selectWish);
                select.selectByValue("WISHLOG");
            }

            Utilities.DoubleClick(Log);


            String downloadPath = System.getProperty("user.dir") + File.separator + "DownloadPath";
            Path latestFile = getLatestFile(downloadPath, ".xml");


            if (latestFile != null) {
                String xmlContent = new String(Files.readAllBytes(latestFile));
                ExtentTestManager.getTest().log(Status.INFO, "Latest Downloaded XML File Content: <br><pre>" + xmlContent + "</pre>");
            } else {
                ExtentTestManager.getTest().log(Status.WARNING, "No XML file found in the download directory: " + downloadPath);
            }
        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("Application", Status.FAIL, "Error while handling application prog error: " + e.getMessage(), true, e);
        }
    }

    private static Path getLatestFile(String directoryPath, String extension) throws IOException {
        try (Stream<Path> files = Files.list(Paths.get(directoryPath))) {
            return files.filter(p -> p.toString().endsWith(extension)).max(Comparator.comparing(p -> {
                try {
                    return Files.getLastModifiedTime(p);
                } catch (IOException e) {
                    return FileTime.fromMillis(0);
                }
            })).orElse(null);
        }
    }

    public WebElement getItemSearchElement(int itemId) {
        String xpath = "//input[@id='item_id_2_" + itemId + "']";
        return BaseTest.getDriver().findElement(By.xpath(xpath));
    }

    /**
     * Methods
     */

    public WebElement getItemDropdownElement(int itemId) {
        String xpath2 = "//img[@id=\'img_item_id_1_" + itemId + "']";
        return BaseTest.getDriver().findElement(By.xpath(xpath2));
    }

    public WebElement getrequestQuantityelement(int itemId) {
        String xpath3 = "//input[@id='sl_no_8_" + itemId + "']";    //input[@id='sl_no_8_"+itemId + "']"
        return BaseTest.getDriver().findElement(By.xpath(xpath3));
    }

    /**
     * /**
     *
     * @Method_Description : Add Requistion Type
     * @Method_Name : AddProduct
     * @Modified_By : Sachin kumar
     * @Modified_Date : 01/11/24
     **/
    public void AddProduct(String UserName) {
        try {
            //Getting All resources from Testdata excel sheet
            String Updload_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "TestData" + File.separator + "TestData.xlsx";
            ExcelHandler.loadExcelFile(Updload_Path, 1);
            List<String> Resources = ExcelHandler.getAllColumnData("Resources");
            String resource = Resources.get(2);

            //T0419 Resource select
            BaseTest.getDriver().manage().window().maximize();
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), SwitchTo);
            // Select the item by visible text
            Utilities.selectBy(BaseTest.getDriver(), "visibletext", SwitchTo, resource);
            try {
                // Wait briefly for the alert and accept it if it appears
                WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(5));
                wait.until(ExpectedConditions.alertIsPresent()).accept(); // Accept the alert if present
                wait.until(ExpectedConditions.alertIsPresent()).dismiss();
            } catch (TimeoutException e) {
                // If no alert is present within the wait time, continue without doing anything
            }

            // Switch to the main content and then to the required frame
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");

            // Wait for Inventory element and click it
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), Inventory);
            Utilities.Click(BaseTest.getDriver(), Inventory);


            //Inventory Module Select
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), InventoryModule);
            Utilities.Click(BaseTest.getDriver(), InventoryModule);


            //Select Inventory Template
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), ReqTemplate);
            Utilities.Click(BaseTest.getDriver(), ReqTemplate);


            //Click Add Button
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), Add);
            Utilities.Click(BaseTest.getDriver(), Add);
            //DynamicWait.smallWait();

            //Add Template Name
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), TempName);


            SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyHHmm");
            String formattedDate = sdf.format(new Date());
            uniqueName = formattedDate;


            Utilities.SendKeys(BaseTest.getDriver(), TempName, uniqueName);


            //Utilities.SendKeys(BaseTest.getDriver(), TempName, "Butter Chicken");


            //Select Store
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), StoreImg);
            Utilities.Click(BaseTest.getDriver(), StoreImg);
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("iframeGridDialog");


            // Generate a random index within the bounds of the DepartmentList
            Random random = new Random();
            int randomIndex = random.nextInt(DepartmentList.size());
            // Click on the random department
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), Filter);
            Utilities.SendKeys(BaseTest.getDriver(), Filter, DepartmentList.get(randomIndex).getText());
            DynamicWait.smallWait();
            Utilities.Click(BaseTest.getDriver(), FirstColumn);


            //Utilities.SendKeys(BaseTest.getDriver(), Store, "52");

            //Select Dept
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), Departmet);
            Utilities.SendKeys(BaseTest.getDriver(), Departmet, "1142");

            //Add Remark
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), Remark);
            Utilities.SendKeys(BaseTest.getDriver(), Remark, "Testing purpose");


            //Select Template Type
            DynamicWait.longWait();
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), TempType);
            Utilities.selectBy(BaseTest.getDriver(), "visibletext", TempType, "Requisition Template");


            Set<String> usedTexts = new HashSet<>();
            boolean isPage2Switched = false; // Track if switched to Page 2
            int itemsFromPage1 = 10; // Define the number of items to pick from Page 1

            for (int i = 0; i < 11; i++) {
                if (i > 0) { // Add a new row after the first iteration
                    Utilities.Click(BaseTest.getDriver(), AddRow);
                }

                // Perform actions to filter items
                Utilities.SendKeys(BaseTest.getDriver(), getItemSearchElement(i), "%%");
                getItemSearchElement(i).sendKeys(Keys.TAB);
                BaseTest.getDriver().switchTo().defaultContent();
                BaseTest.getDriver().switchTo().frame("iframeGridDialog");
                Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), ItemFilter);

                // Switch to Page 2 if 3 items are selected from Page 1, or after the 4th item
                if (i >= itemsFromPage1) {
                    try {
                        WebElement page2Button = BaseTest.getDriver().findElement(By.xpath("//select[@class='dropDown']"));
                        if (page2Button.isDisplayed() && page2Button.isEnabled()) {
                            Utilities.selectBy(BaseTest.getDriver(), "index", page2Button, "3"); // Switch to Page 2  //change number to increase the page
                            Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), ItemFilter); // Wait for Page 2 to load
                            isPage2Switched = true; // Mark that Page 2 is active
                        }
                    } catch (NoSuchElementException e) {
                        System.out.println("Page 2 button not found, continuing on current page.");
                    }
                }

                // After switching to Page 2, reset item selection index
                int itemIndex;
                if (isPage2Switched) {
                    itemIndex = i - itemsFromPage1; // Start selecting from Page 2 after 3 items from Page 1
                } else {
                    itemIndex = i; // Continue selecting from Page 1
                }

                // Get and ensure unique text
                String text = Item.get(itemIndex).getText(); // Get text from the correct page
                while (usedTexts.contains(text)) {
                    int randomInde = random.nextInt(Item.size() - 2); // Adjust as per available items
                    text = Item.get(randomInde).getText(); // Get a new text if duplicate
                }
                usedTexts.add(text); // Add the unique text to the set
                Utilities.SendKeys(BaseTest.getDriver(), ItemFilter, text); // Use the unique text
                DynamicWait.smallWait();
                Utilities.Click(BaseTest.getDriver(), FirstColumn);

                // Switch back to the main frame and enter quantity
                Actions actions = new Actions(BaseTest.getDriver());
                //double j=(i+1)*1;
                //String a=String.valueOf(j);
                BaseTest.getDriver().switchTo().defaultContent();
                BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
                Utilities.WaitTillElementDisplayed(BaseTest.getDriver(), getrequestQuantityelement(i));
                getrequestQuantityelement(i).click();
                int j = i + 1;

                actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(String.valueOf(j)).perform();
            }




            Utilities.Click(BaseTest.getDriver(), SaveButton);
            BaseTest.getDriver().switchTo().defaultContent();
            BaseTest.getDriver().switchTo().frame("iframeGridDialog");
            if (ProductConfirmation.isDisplayed() && ProductConfirmation.getText().contains("Details Created/Updated")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Template Creation Confirmation", Status.PASS, "Template successfully generated", true);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("Template Creation Confirmation", Status.FAIL, "Issue in Creationg Template", true);
            }





            Utilities.Click(BaseTest.getDriver(), OkButton);


        } catch (Exception e) {

            try {
                // Check if ApplicationError element is displayed (you can define this WebElement or use By locator)
                BaseTest.getDriver().switchTo().defaultContent();
                BaseTest.getDriver().switchTo().frame("iframeGridDialog"); // Or correct frame if different
                if (ProductConfirmation.isDisplayed() && ProductConfirmation.getText().contains("Application program error")) {
                    TempCreate.ApplicationProgError();
                    ExtentTestManager.createAssertTestStepWithScreenshot("Application Error", Status.FAIL, "Application error occurred during AddProduct execution", true);
                    // Optionally click OK or close on error popup if needed
                    // Utilities.Click(BaseTest.getDriver(), ApplicationErrorOKButton);
                    return; // Exit early if needed
                }
            } catch (Exception innerEx) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Application", Status.FAIL, "Error while handling applicaton prog error", true, e);
            }


            ExtentTestManager.createAssertTestStepWithScreenshot("AddProduct", Status.FAIL, "Exception found in Method - AddProduct", true, e);
        }
    }



}