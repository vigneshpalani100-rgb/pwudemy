package testcase;

import utilities.ExcelReader;

public class ExcelReading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ExcelReader excel=new ExcelReader(".\\src\\test\\resources\\Excel\\Book1.xlsx");
		
		String sheetname="LoginTest";
		System.out.println(excel.getRowCount(sheetname));
		System.out.println(excel.getColumnCount(sheetname));
		System.out.println(excel.getCellData(sheetname, 0, 2));
		
	}

}
