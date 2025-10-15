package extra;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class GetDataFromExcelFile {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\testScrptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet("Org");
	/*	Row row=sh.getRow(7);
	//	Cell cell=row.getCell(0);
	//	String org=cell.getStringCellValue();
	//	System.out.println(org);
	//	String v1=sh.getRow(8).getCell(0).getStringCellValue();
		String v2=sh.getRow(2).getCell(0).getStringCellValue();
		System.out.println(v1);
		System.out.println(v2);*/
		
		for(int i=1;i<=10;i++) {
			String v= sh.getRow(i).getCell(0).getStringCellValue();
			System.out.println(v);
		}
		wb.close();
		
		
	}
	

}
