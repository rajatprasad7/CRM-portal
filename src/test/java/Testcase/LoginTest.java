package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Login;
import Utilis.Excel;

public class LoginTest extends Baseclass {
@Test(dataProvider = "DataPro")
public void LoginTest(String Name,String Key) {
	driver.get(url);
	Login lo=new Login(driver);
	lo.Name(Name);
	lo.Key(Key);
	lo.Log();
}
@DataProvider(name = "DataPro")
public String[][] getData() throws Exception {
    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
    return Excel.getExcelData(filePath, "Sheet1");
}
}
