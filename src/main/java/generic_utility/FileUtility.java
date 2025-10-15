package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String getDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\commondata.properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String value=pObj.getProperty(key);
		System.out.println(value);
		return value;
	}
	public String getStringDataFromExcelFile(String SheetName,int RowNum, int CellNum) throws IOException {
		FileInputStream fis1=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\testScrptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet(SheetName);
		String value=sh.getRow(RowNum).getCell(CellNum).getStringCellValue();
		return value;
	}
	public int getNumericDataFromExcelFile(String SheetName,int RowNum, int CellNum) throws IOException {
		FileInputStream fis2=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\testScrptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis2);
		Sheet sh=wb.getSheet(SheetName);
		int value=(int)sh.getRow(RowNum).getCell(CellNum).getNumericCellValue();
		return value;
	}
	public static void main(String[] args) throws IOException {
		FileUtility fUtil=new FileUtility();
		String value=fUtil.getStringDataFromExcelFile("Org", 5, 0);
		System.out.println(value);
		
	}
	

}
