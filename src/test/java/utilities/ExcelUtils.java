//package utilities;
//
//import java.io.FileInputStream;
//
//import org.apache.poi.ss.usermodel.CellType;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class ExcelUtils {
//	
//	public static int getRowCount1(String xl, String sheet) {
//	try {
//		FileInputStream fi=new FileInputStream(xl);
//		XSSFWorkbook wb=new XSSFWorkbook(fi);
//		
//		return wb.getSheet(sheet).getLastRowNum();
//	}
//	catch(Exception e)
//	{
//	
//	return 0;
//}
//}
//	
//
//	
//
//	public static String getCellValString(String xl, String sheet, int i, int j) {
//		
//		try {
//			FileInputStream fi=new FileInputStream(xl);
//			XSSFWorkbook wb=new XSSFWorkbook(fi);
//			XSSFCell cell=wb.getSheet(sheet).getRow(i).getCell(j);
//			
//			if(cell.getCellType()==CellType.STRING)
//			{
//				return cell.getStringCellValue();
//			}
//			else {
//				return cell.getRawValue();
//			}
//		}
//		catch(Exception e)
//		{
//		return null;
//	}
//	}}
//
//

package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static int getRowCount1(String xl, String sheet) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            return wb.getSheet(sheet).getPhysicalNumberOfRows();

        } catch (Exception e) {
            return 0;
        }
    }

    public static String getCellValString(String xl, String sheet, int i, int j) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            XSSFCell cell = wb.getSheet(sheet).getRow(i).getCell(j);

            if (cell.getCellType() == CellType.STRING) {
                return cell.getStringCellValue();
            } else {
                return cell.toString();
            }

        } catch (Exception e) {
            return "";
        }
    }
}

