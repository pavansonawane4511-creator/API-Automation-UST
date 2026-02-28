package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Base64;
import java.util.UUID;
import java.io.UnsupportedEncodingException;

public class TestDataReader extends utils {

	public LinkedHashMap reader() throws IOException {

		//String path = System.getProperty("user.dir");
		String path=new File("").getAbsolutePath();
		FileInputStream file = new FileInputStream(new File(path + "\\TestData\\TestData.xlsx"));
//				new File( path + "\\TestData\\TestData_Encrypted.xlsx"));
		LinkedHashMap testdata = new LinkedHashMap();
		ArrayList<String> header = new ArrayList<String>();
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);

		int row1 = sheet.getPhysicalNumberOfRows();
		for (int rowcount = 0; rowcount < row1; rowcount++) {
			String tcid = "";
			LinkedHashMap<String, String> td1 = new LinkedHashMap<String, String>();
			Row row_act = sheet.getRow(rowcount);
			int col = row_act.getLastCellNum();
			for (int colcount = 0; colcount < col; colcount++) {
				Cell cell = row_act.getCell(colcount);

//			System.out.println("ROW = "+rowcount+" COL : "+colcount);
//			
				if (rowcount == 0) {
					header.add(cell.toString());
					td1.put(colcount + "_" + rowcount, cell.toString());
					tcid = "header";
					// System.out.println("header ----- > "+colcount+"_"+rowcount+" "+
					// cell.toString());
				} else {
					if (colcount == 0)
						tcid = cell.toString();
					else {
						if (cell != null) {
//						 System.out.println("\n ANS "+header.get(colcount).toString()+" --- "+
//						 cell.toString());
							td1.put(colcount + "_" + rowcount, cell.toString());
						}
					}

				}
			}

			testdata.put(tcid, td1);

		}
//		System.out.println("testdata : " + testdata.toString());
		file.close();
		return (LinkedHashMap) testdata;
	}

//					

	// EOC
}
