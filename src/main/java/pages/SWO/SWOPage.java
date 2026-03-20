package pages.SWO;

import baselibrary.BaseTest;
import com.aventstack.extentreports.Status;
import extentreports.ExtentTestManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.DynamicWait;
import utils.FakerUtils;
import utils.Utilities;

import java.util.List;
import java.util.Random;


public class SWOPage {
    String itemCode;
    @FindBy(xpath = "//a[contains(text(),'Inventory')]")
    private WebElement Inventory;
    @FindBy(xpath = "//a[contains(text(),'Service Work Order')]")
    private WebElement ServiceWorkOrder;
    @FindBy(xpath = "//a[contains(text(),'Service Items')]")
    private WebElement ServiceItems;
    @FindBy(id = "cphDialogHeader_btnAddRecords")
    private WebElement AddRecords;
    @FindBy(id = "cphBody_txtsv_item_desc")
    private WebElement ItemDescription;
    @FindBy(id = "cphBody_txtsv_item_rate")
    private WebElement ItemRate;
    @FindBy(id = "cphBody_imgdept_type_id")
    private WebElement DepartmentType;
    @FindBy(id = "td_3_1")
    private WebElement DepartmentName;
    @FindBy(id = "cphBody_imgitem_group_id")
    private WebElement ItemGroup;
    @FindBy(id = "cphBody_imgunit_id")
    private WebElement ItemUnit;
    @FindBy(id = "cphDialogHeader_btnSave")
    private WebElement SaveButton;
    @FindBy(id = "btnOK")
    private WebElement OKBtn;
    @FindBy(id = "lblErrorDesc")
    private WebElement ConfDlg;
    @FindBy(id = "chkFreeze")
    private WebElement Freeze;
    @FindBy(id = "cphDialogHeader_btnDelete_Dlg")
    private WebElement Delete;
    @FindBy(id = "col_0")
    private WebElement ItemCode;
    @FindBy(xpath = "//a[@title='SP1 Service Work Order']")
    private WebElement SWO;
    @FindBy(xpath = "//*[@value=\"Add\"]")
    private WebElement Add;
    @FindBy(id = "cphBody_txtsv_narration")
    private WebElement Narration;
    @FindBy(id = "cphBody_txtdoc_id")
    private WebElement DocumentType;
    @FindBy(id = "cphBody_imgend_date")
    private WebElement EndDate;
    @FindBy(xpath = "//font[@class='normal-day-style selected-day-style']")
    private WebElement SelectedDate;
    @FindBy(id = "cphBody_imgvendor_id")
    private WebElement Vendor;
    @FindBy(xpath = "//td[starts-with(@id,'td_') and substring(@id,string-length(@id)-1)='_0']")
    private List<WebElement> tdCells;
    @FindBy(id = "cphBody_btnAddRow")
    private WebElement AddRow;
    @FindBy(xpath = "//*[starts-with(@id,'qty_ordered_6_')]")
    private List<WebElement> OrderedQty;
    @FindBy(css = "[id^='gl_account_id_']")
    private List<WebElement> glAccount;
    @FindBy(css = "[id^='img_gl_account_id_']")
    private List<WebElement> glAccountLookupIcons;
    @FindBy(id = "cphBody_imgdept_id")
    private WebElement Department;
    @FindBy(id = "cphBody_ddlApproved")
    private WebElement Approve;
    @FindBy(id = "cphDialogHeader_btnPrint")
    private WebElement Print;
    @FindBy(id = "rdoFinal")
    private WebElement Final;

    //    @FindBy(xpath = "//img[starts-with(@id,'img_sv_item_id_')]")
//    private List<WebElement> itemImages;
    @FindBy(xpath = "//input[@name='btnOk']")
    private WebElement OKBtn1;
    @FindBy(xpath = "//input[@id='chkSendEmail']")
    private WebElement SendEmail;
    @FindBy(css = "[id^='service_item_']")
    private List<WebElement> serviceItems;
    @FindBy(id = "txtBillNumber")
    private WebElement BillNumber;
    @FindBy(id = "imgBillDate")
    private WebElement BillDate;
    @FindBy(id = "cphBody_lblMultiplaAttachment")
    private WebElement attachment;
    @FindBy(id = "txtRemarks")
    private WebElement Remarks;
    @FindBy(id = "ddlAttachtype")
    private WebElement AttachType;
    @FindBy(id = "txtUploadPic")
    private WebElement UploadPic;
    @FindBy(id = "btnUpload")
    private WebElement UploadButton;
    @FindBy(xpath = "//input[@value='View']")
    private WebElement ViewButton;
    @FindBy(xpath = "//img[@onclick=\"HideFileDialog('DescDiv');\"]")
    private WebElement CloseButton;

    public SWOPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void MultiPageiframeBrw() {
        BaseTest.getDriver().switchTo().defaultContent();
        BaseTest.getDriver().switchTo().frame("MultiPageiframeBrw");
    }

    public void iframeGridDialog() {
        BaseTest.getDriver().switchTo().defaultContent();
        BaseTest.getDriver().switchTo().frame("iframeGridDialog");
    }

    public void ServiceItemCreate() {
        try {
            BaseTest.getDriver().manage().window().maximize();
            MultiPageiframeBrw();
            Utilities.Click(BaseTest.getDriver(), Inventory);
            MultiPageiframeBrw();
            Utilities.Click(BaseTest.getDriver(), ServiceWorkOrder);
            Utilities.Click(ServiceItems);
            MultiPageiframeBrw();
            Utilities.Click(AddRecords);
            Utilities.SendKeys(BaseTest.getDriver(), ItemDescription, "Test Item");
            Utilities.SendKeys(BaseTest.getDriver(), ItemRate, "100");
            Utilities.Click(BaseTest.getDriver(), DepartmentType);
            iframeGridDialog();
            Utilities.DoubleClick(DepartmentName);
            MultiPageiframeBrw();
            Utilities.Click(ItemGroup);
            iframeGridDialog();
            Utilities.DoubleClick(DepartmentName);
            MultiPageiframeBrw();
            Utilities.Click(ItemUnit);
            iframeGridDialog();
            Utilities.DoubleClick(DepartmentName);
            MultiPageiframeBrw();
            Utilities.Click(SaveButton);
            iframeGridDialog();
            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("[10303] - Item Created Successfully.")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Service Item Creation", Status.PASS, "Service Item Created Successfully", true);
                String text = ConfDlg.getText();
                itemCode = text.substring(text.lastIndexOf("\n") + 1).trim();
                System.out.println("Item Code is :" + itemCode);

                Utilities.Click(OKBtn);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("Service Item Creation", Status.FAIL, "Service Item Creation Failed" + ConfDlg.getText(), true);
            }
        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("Service Item Creation", Status.FAIL, "Exception found in Service Item Creation", true, e);
        }
    }

    public void FreezeItem() {
        try {
            MultiPageiframeBrw();
            Utilities.SendKeys(BaseTest.getDriver(), ItemCode, itemCode);
            ItemCode.sendKeys(Keys.TAB);
            Utilities.Click(Freeze);
            Utilities.Click(SaveButton);
            iframeGridDialog();
            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("[10304] - Item Updated Successfully.")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Freeze Item", Status.PASS, "Item Freezed Successfully", true);
                Utilities.Click(OKBtn);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("Freeze Item", Status.FAIL, "Item Freezing Failed" + ConfDlg.getText(), true);
            }
        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("Freeze Item", Status.FAIL, "Exception found in Freeze Item", true, e);
        }
    }

    public void DeleteItem() {
        try {
            MultiPageiframeBrw();
            Utilities.Click(Delete);
            iframeGridDialog();
            iframeGridDialog();
            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("[10305] - Item Deleted Successfully.")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Delete Item", Status.PASS, "Item Deleted Successfully", true);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("Delete Item", Status.FAIL, "Item Deletion Failed" + ConfDlg.getText(), true);
            }
        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("Delete Item", Status.FAIL, "Exception found in Delete Item", true, e);
        }
    }

    public void MultiPageiframeDlg() {
        BaseTest.getDriver().switchTo().defaultContent();
        BaseTest.getDriver().switchTo().frame("MultiPageiframeDlg");
    }

    public WebElement itemImage(int index) {
        return BaseTest.getDriver().findElement(By.id("img_sv_item_id_1_" + index));
    }

    public void SWO() {
        try {
            MultiPageiframeBrw();
            Utilities.Click(BaseTest.getDriver(), Inventory);
            MultiPageiframeBrw();
            Utilities.Click(BaseTest.getDriver(), ServiceWorkOrder);
            Utilities.Click(SWO);
            MultiPageiframeBrw();
            Utilities.Click(Add);
            MultiPageiframeDlg();
            Utilities.SendKeys(BaseTest.getDriver(), Narration, FakerUtils.getNarration(2));
            Utilities.SendKeys(BaseTest.getDriver(), DocumentType, "RG");
            Utilities.Click(ItemGroup);
            iframeGridDialog();
            Utilities.DoubleClick(DepartmentName);
            MultiPageiframeDlg();
            Utilities.Click(EndDate);
            iframeGridDialog();
            Utilities.DoubleClick(SelectedDate);
            MultiPageiframeDlg();
            Utilities.Click(Department);
            iframeGridDialog();
            Utilities.DoubleClick(DepartmentName);
            MultiPageiframeDlg();
            //attachment();

            Utilities.Click(Vendor);
            iframeGridDialog();
            Random random = new Random();
            int randomIndex = random.nextInt(tdCells.size());
            Utilities.DoubleClick(tdCells.get(randomIndex));

            for (int i = 0; i < 1; i++) {
                if (i > 0) {
                    Utilities.Click(AddRow);
                }
                MultiPageiframeDlg();
                Utilities.Click(itemImage(i));
                iframeGridDialog();
                Utilities.DoubleClick(tdCells.get(i));
                MultiPageiframeDlg();
            }

            for (WebElement qty : OrderedQty) {
                Utilities.Click(qty);
                qty.sendKeys(Keys.CONTROL + "a" + Keys.DELETE);
                Utilities.SendKeys(BaseTest.getDriver(), qty, "10");
            }

            for (WebElement gl : glAccount) {
                Utilities.Click(gl);
                gl.sendKeys(Keys.CONTROL + "a" + Keys.DELETE);
            }

            for (WebElement glIcon : glAccountLookupIcons) {
                Utilities.Click(glIcon);
                iframeGridDialog();
                Utilities.DoubleClick(DepartmentName);
                MultiPageiframeDlg();
            }


            Utilities.Click(SaveButton);
            try {
                BaseTest.getDriver().switchTo().alert().accept();
            } catch (NoAlertPresentException e) {
                // No alert present, continue with the test
            }
            DynamicWait.smallWait();
            iframeGridDialog();
            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("[238] - Details Created/Updated")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO", Status.PASS, "SWO Created Successfully", true);
                Utilities.Click(OKBtn);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO", Status.FAIL, "SWO Creation Failed" + ConfDlg.getText(), true);
            }

        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("SWO", Status.FAIL, "Exception found in SWO", true, e);
        }
    }

    public void SWOApprove() {
        try {
            MultiPageiframeDlg();
            Utilities.selectBy(BaseTest.getDriver(), "visibletext", Approve, "Approve");
            Utilities.Click(SaveButton);
            iframeGridDialog();
            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("[238] - Details Created/Updated")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO Approve", Status.PASS, "SWO Approved Successfully", true);
                Utilities.Click(OKBtn);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO Approve", Status.FAIL, "SWO Approval Failed" + ConfDlg.getText(), true);
            }
        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("SWO Approve", Status.FAIL, "Exception found in SWO Approve", true, e);
        }
    }

    public void SWOPrint() {
        try {
            MultiPageiframeDlg();
            Utilities.Click(BaseTest.getDriver(), Print);
            iframeGridDialog();
            Utilities.Click(Final);
            Utilities.ClickCheckBox(SendEmail);
            //Utilities.DoubleClick(SendEmail);
            iframeGridDialog();
            Utilities.Click(OKBtn1);
            MultiPageiframeDlg();

            for (WebElement item : serviceItems) {
                Utilities.Click(item);
            }
            Utilities.Click(SaveButton);
            BaseTest.getDriver().switchTo().alert().accept();
            iframeGridDialog();
            Utilities.SendKeys(BillNumber, FakerUtils.getAlphaNumeric(10));
            Utilities.Click(BillDate);
            BaseTest.getDriver().switchTo().frame("iframeGridDialog");
            Utilities.Click(SelectedDate);
            iframeGridDialog();
            Utilities.Click(OKBtn1);
            iframeGridDialog();

            if (ConfDlg.isDisplayed() && ConfDlg.getText().contains("Details of Servicing Items")) {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO Print", Status.PASS, "SWO Printed Successfully" + ConfDlg.getText(), true);
                //Utilities.Click(OKBtn);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("SWO Print", Status.FAIL, "SWO Printing Failed" + ConfDlg.getText(), true);
            }


        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("SWO Print", Status.FAIL, "Exception found in SWO Print", true, e);
        }
    }

    public void attachment() {
        try {
            String filePath = System.getProperty("user.dir") + "/src/test/resources/UploadData/img.jpg";

            Utilities.Click(attachment);
            MultiPageiframeDlg();
            BaseTest.getDriver().switchTo().frame("iframeAttachFileDialog");
            Utilities.selectBy(BaseTest.getDriver(), "visibletext", AttachType, "License");
            Utilities.SendKeys(BaseTest.getDriver(), Remarks, "Test Attachment");
            Utilities.SendKeysForFileUpload(BaseTest.getDriver(), UploadPic, filePath);
            Utilities.Click(UploadButton);
            if (ViewButton.isDisplayed()) {
                ExtentTestManager.createAssertTestStepWithScreenshot("Attachment", Status.PASS, "Attachment Uploaded Successfully", true);
            } else {
                ExtentTestManager.createAssertTestStepWithScreenshot("Attachment", Status.FAIL, "Attachment Upload Failed", true);
            }
            MultiPageiframeDlg();
            Utilities.Click(CloseButton);


        } catch (Exception e) {
            ExtentTestManager.createAssertTestStepWithScreenshot("Attachment", Status.FAIL, "Exception found in Attachment", true, e);
        }
    }

}
