package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Base64;
import java.util.UUID;
import java.io.UnsupportedEncodingException;

public class EncryptTestData extends TestDataReader {

	public static void main(String[] args) throws IOException {
		//String path = System.getProperty("user.dir");
		String path=new File("").getAbsolutePath();
		String filename = path + "\\TestData\\TestData_Encrypted.xlsx";
//		String filename = path + "\\TestData\\TestData.xlsx";
		TestDataReader t1 = new TestDataReader();
		utils u1 = new utils();
		HashMap l1 = t1.reader();

		Set s1 = l1.keySet();
		int row_count = 0;

		for (Object a : s1) {
			HashMap temp = (HashMap) l1.get(a);

			FileInputStream myxls = null;
			try {

				myxls = new FileInputStream(filename);
				XSSFWorkbook studentsSheet = new XSSFWorkbook(myxls);
			}

			catch (Exception E) {
				XSSFWorkbook studentsSheet = new XSSFWorkbook();
				XSSFSheet spreadsheet = studentsSheet.createSheet("TestData");
				FileOutputStream out = new FileOutputStream(new File(filename));
				studentsSheet.write(out);
				out.close();
				studentsSheet.close();
				System.out.println("Created the workbook.");
			}

			myxls = new FileInputStream(filename);
			XSSFWorkbook studentsSheet = new XSSFWorkbook(myxls);
			XSSFSheet spreadsheet = studentsSheet.getSheetAt(0);
			// Create row object
			XSSFRow row;
			// This data needs to be written (Object[])
			int rowid = 0;
			Set temp_key = temp.keySet();
			int rowCount = spreadsheet.getLastRowNum();

			row = spreadsheet.createRow(row_count);
			row_count++;
			Cell cell = row.createCell(0);
			String encode = u1.EncodeDecodeString((String) a, "encode");
//			String encode = u1.EncodeDecodeString((String) a,"decode");
			cell.setCellValue(encode);
			for (Object a1 : temp_key) {
				String rowval = ((String) a1).split("_")[1];
				String colval = ((String) a1).split("_")[0];
				int cell_col = Integer.parseInt(colval);
				int row_col = Integer.parseInt(rowval);
				int cellid = 0;
				cell = row.createCell(cell_col);
				encode = u1.EncodeDecodeString((String) temp.get(a1), "encode");
//				encode = u1.EncodeDecodeString((String) temp.get(a1), "decode");
				cell.setCellValue(encode);
			}

			// Write the workbook in file system
			FileOutputStream out = new FileOutputStream(new File(filename));
			studentsSheet.write(out);
			out.close();
			FileInputStream file = new FileInputStream(new File(filename));
			String formatted_String = "";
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
					cell = row_act.getCell(colcount);
					if (rowcount == 0) {
						formatted_String = u1.EncodeDecodeString(cell.toString(), "decode");
						header.add(formatted_String);
					}

					else {
						if (colcount == 0) {
							formatted_String = u1.EncodeDecodeString(cell.toString(), "decode");
							tcid = formatted_String;
						} else {
							if (cell != null) {
								formatted_String = u1.EncodeDecodeString(cell.toString(), "decode");
								td1.put(header.get(colcount).toString(), formatted_String);
							}
						}

					}
				}
				if (tcid != "")
					testdata.put(tcid, td1);

			}
			file.close();
			System.out.println(".");
		}

		System.out.println("Test data encrypted  successfully");
	}

	// EOC
}
