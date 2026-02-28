package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Properties;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.Base64;
import java.nio.charset.Charset;

public class utils {

	
	private VaultCredentialProvider credentialProvider = new VaultCredentialProvider();
	public LinkedHashMap ReadData(String key) throws IOException {
		String filename = null;
		// String path = System.getProperty("user.dir");
		String path = new File("").getAbsolutePath();
		if (propReader("environment").equalsIgnoreCase("sit"))
			filename = path + "\\TestData\\SIT_TestData_Encrypted.xlsx";
		else if (propReader("environment").equalsIgnoreCase("uat"))
			filename = path + "\\TestData\\UAT_TestData_Encrypted.xlsx";
		else if (propReader("environment").equalsIgnoreCase("perf"))
			filename = path + "\\TestData\\PERF_TestData_Encrypted.xlsx";
		else if (propReader("environment").equalsIgnoreCase("sand"))
			filename = path + "\\TestData\\SAND_TestData_Encrypted.xlsx";
		else if (propReader("environment").equalsIgnoreCase("dev"))
			filename = path + "\\TestData\\DEV_TestData_Encrypted.xlsx";
		//		filename = path + "\\TestData\\SIT_TestData_Encrypted.xlsx";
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
				Cell cell = row_act.getCell(colcount);
				if (rowcount == 0) {
					formatted_String = EncodeDecodeString(cell.toString(), "decode");

					header.add(formatted_String);
				}

				else {
					if (colcount == 0) {
						formatted_String = EncodeDecodeString(cell.toString(), "decode");
						tcid = formatted_String;
					}

					else {
						if (cell != null) {
							formatted_String = EncodeDecodeString(cell.toString(), "decode");
							td1.put(header.get(colcount).toString(), formatted_String);
						}
					}

				}
			}
			if (tcid != "")
				testdata.put(tcid, td1);

		}
		file.close();

		return (LinkedHashMap) testdata.get(key);

	}

	/*
	 * public LinkedHashMap ReadData(String key) throws IOException { String path =
	 * System.getProperty("user.dir"); FileInputStream file = new
	 * FileInputStream(new File(path + propReader("testdata_path")));
	 * 
	 * LinkedHashMap testdata = new LinkedHashMap(); ArrayList<String> header = new
	 * ArrayList<String>(); XSSFWorkbook workbook = new XSSFWorkbook(file);
	 * XSSFSheet sheet = workbook.getSheetAt(0);
	 * 
	 * int row1 = sheet.getPhysicalNumberOfRows(); for (int rowcount = 0; rowcount <
	 * row1; rowcount++) { String tcid = ""; LinkedHashMap<String, String> td1 = new
	 * LinkedHashMap<String, String>(); Row row_act = sheet.getRow(rowcount); int
	 * col = row_act.getLastCellNum(); for (int colcount = 0; colcount < col;
	 * colcount++) { Cell cell = row_act.getCell(colcount); if (rowcount == 0)
	 * header.add(cell.toString());
	 * 
	 * else { if (colcount == 0) tcid = cell.toString(); else { if (cell != null) {
	 * // System.out.println("\n ANS "+header.get(colcount).toString()+" --- "+ //
	 * cell.toString()); td1.put(header.get(colcount).toString(), cell.toString());
	 * } }
	 * 
	 * } } if (tcid != "") testdata.put(tcid, td1);
	 * 
	 * } file.close(); return (LinkedHashMap) testdata.get(key); }
	 */
	public String propReader(String key) {

		InputStream reader;
		Properties prop = new Properties();
		try {

			String file = "config.properties";
			reader = getClass().getClassLoader().getResourceAsStream(file);
			if (reader != null) {
				prop.load(reader);
			} else {
				throw new FileNotFoundException("PropFile not found");
			}

		} catch (Exception e) {
			System.out.println("\n Exception in prop file ! ");
		}
		return prop.getProperty(key);

	}public HashMap<String, String> createSQLConnection(String query, ArrayList<String> key, String api) {
		String db_Host = "";
		HashMap<String, String> results = new HashMap<String, String>();
		try {
			ResultSet rs = null;
			try {

				Class.forName("oracle.jdbc.driver.OracleDriver");

			} catch (Exception e) {

				System.out.println("Errorrrrr");
				// e.printStackTrace();
			}
			System.out.println("Oracle JDBC Driver Registered!");
			UserCredential credential = null;
			if (propReader("environment").equalsIgnoreCase("sand")) { // SAND ENV DB
				if (api.contains("Claim Details") || api.contains("ClaimAjustment API")

						|| api.contains("Claim Search")) {

					credential = credentialProvider.fetchCredential("sand_dataHub_service");

//					decoded_db_password = EncodeDecodeString(propReader("sand_db_pwd"), "decode");
//					service = propReader("sand_db_service");
//					user = propReader("db_user");
					// System.out.println("DB------- "+ service);
				}

				// String service = propReader("dataHub_service");
				// String decoded_db_password = EncodeDecodeString(propReader("dataHub_pwd"),
				// "decode");

				// System.out.println("DB------- "+ service);

				if (api.contains("Claim Search")|| api.contains("ClaimOverRide") || api.contains("APCCode") || api.contains("Provider Remittance")
						||api.contains("Provider Data")
						|| api.contains("ClaimHistoryDetails API") || api.contains("ClaimXten Details")
						|| api.contains("Contract ID") || api.contains("Cross Reference") || api.contains("DCN")
						|| api.contains("MemberDetail") || api.contains("OPL") || api.contains("Provider Legacy")
						|| api.contains("Summary") || api.contains("ClaimAjustment API")) {
					credential = credentialProvider.fetchCredential("sand_dataHub_service");
//					service = propReader("sand_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("sand_dataHub_pwd"), "decode");
//					user = propReader("db_user");
//					System.out.println("DB-------      " + service);
					db_Host = propReader("FEPNSB_DB_HOST");

				}
				if (api.contains("Xten")) {
					db_Host = propReader("SIT_db_host");
					credential = credentialProvider.fetchCredential("sit_dataHub_service");
				}
				if(api.contains("Claim Details")) {
					credential = credentialProvider.fetchCredential("perf_db_service");
					db_Host = propReader("PERF_db_host");
				}
				if (api.contains("NiteCrewLetter")) {
					credential = credentialProvider.fetchCredential("sand_dataHub_NiteCrew_service");
//					user = propReader("sand_db_NiteCrew_user");
//					service = propReader("sand_dataHub_NiteCrew_service");
//					decoded_db_password = EncodeDecodeString(propReader("sand_dataHub_NiteCrew_pwd"), "decode");
					// System.out.println("DB------- "+ service);
					// System.out.println("DB------- "+ user);
					db_Host = propReader("FEPCSSB_DB_HOST");
				}
			}

			if (propReader("environment").equalsIgnoreCase("dev")) { // DEV ENV DB
				if (api.contains("Provider Data") || api.contains("ClaimOverRide") || api.contains("APCCode")
						|| api.contains("Claim Details") || api.contains("Provider Remittance")
						|| api.contains("Reference") || api.contains("ClaimXten Details") || api.contains("Contract ID")
						|| api.contains("DCN") || api.contains("MemberDetail") || api.contains("OPL")
						|| api.contains("Legacy") || api.contains("Summary")
						|| api.contains("ClaimHistoryDetails API") || api.contains("Claim Search")) {

					credential = credentialProvider.fetchCredential("dev_dataHub_service");
//					user = propReader("db_user");
//					service = propReader("dev_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("dev_dataHub_pwd"), "decode");
//					System.out.println("DB-------      " + service);
					db_Host = propReader("DEV_db_host");
				}
				if (api.contains("ClaimAjustment")) {
					credential = credentialProvider.fetchCredential("dev_dataHub_service");
					db_Host = propReader("DEV_DB_HOST");
				}
				if (api.contains("Claim History") || api.contains("Contract Member")
						|| api.contains("Member Eligibility")) {
					credential = credentialProvider.fetchCredential("dev_db_service");
//					service = propReader("dev_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("dev_db_pwd"), "decode");
//					user = propReader("db_user");
//					System.out.println("DB-------      " + service);
					db_Host = propReader("DEV_db_host");
				}
//				if (api.contains("MemberDetail")) {
//					service = propReader("dev_perf_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("dev_perf_db_pwd"), "decode");
//					System.out.println("DB-------      " + service);
//					user = propReader("db_user");
//				}
				if (api.contains("NiteCrewLetter")) {
					credential = credentialProvider.fetchCredential("dev_dataHub_NiteCrew_service");
//					user = propReader("dev_db_NiteCrew_user");
//					service = propReader("dev_dataHub_NiteCrew_service");
//					decoded_db_password = EncodeDecodeString(propReader("dev_dataHub_NiteCrew_pwd"), "decode");
					// System.out.println("DB------- "+ service);
					// System.out.println("DB------- "+ user);
					db_Host = propReader("DEV_db_host");
				}
			}
			if (propReader("environment").equalsIgnoreCase("sit")) { // SIT ENVIRONMENT CHECKING...........
				if (api.contains("Member Eligibility")) {
					credential = credentialProvider.fetchCredential("sit_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("sit_db_pwd"), "decode");
//					service = propReader("sit_db_service");
//					user = propReader("db_user");
//					System.out.println("DB-------      " + service);
				}

				if (api.contains("ClaimXten Details") || api.contains("Claim History") || api.contains("APC") || api.contains("Claim Search")
						|| api.contains("Contract Member") || api.contains("Cross Reference") || api.contains("DCN")
						|| api.contains("Member OPL") || api.contains("Provider Data")
						|| api.contains("Provider Legacy") || api.contains("Provider Summary API")
						|| api.contains("Claim Details") || api.contains("ClaimHistoryDetails API")
						|| api.contains("Remittance") || api.contains("ClaimOverRide")
						|| api.contains("ClaimAjustment")) {
					credential = credentialProvider.fetchCredential("sit_dataHub_service");
//					service = propReader("sit_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_pwd"), "decode");
//					user = propReader("db_user");
//					System.out.println("DB------- " + service);
					db_Host = propReader("SIT_db_host");
				}
				if (api.contains("NiteCrewLetter")) {
					db_Host = propReader("sit_dataHub_NiteCrew_db_host");
					credential = credentialProvider.fetchCredential("sit_dataHub_NiteCrew_service");
//					user = propReader("sit_db_NiteCrew_user");
//					service = propReader("sit_dataHub_NiteCrew_service");
//					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_NiteCrew_pwd"), "decode");
//					// System.out.println("DB------- "+ service);
//					// System.out.println("DB------- "+ user);
				}
				if (api.contains("MemberDetail") || api.contains("Contract ID")) {
					credential = credentialProvider.fetchCredential("sit_dataHub_service");
					db_Host = propReader("SIT_db_host");
//					service = propReader("sit_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_pwd"), "decode");
//					user = propReader("db_user");
					// System.out.println("DB------- "+ service);
				}
			} else if (propReader("environment").equalsIgnoreCase("uat")) { // ENVIRONMENT CHECKING FOR UAT
				if (api.contains("Member Eligibility") || api.contains("Contract Member")) {
					credential = credentialProvider.fetchCredential("uat_db_service");
//					service = propReader("uat_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("uat_db_pwd"), "decode");
//					user = propReader("db_user");

					// System.out.println("DB------- "+ service);

				}
				if (api.contains("Claim History")) {
					credential = credentialProvider.fetchCredential("perf_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("perf_db_pwd"), "decode");
//					service = propReader("perf_db_service");
//					user = propReader("db_user");
					db_Host = propReader("PERF_db_host");
				}
				if (api.contains("Claim Search")) {
					credential = credentialProvider.fetchCredential("perf_db_service");
//					service = propReader("uat_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("uat_dataHub_pwd"), "decode");
//					user = propReader("db_user");
//					System.out.println("DB-------      " + service);
					db_Host = propReader("UAT_db_host");
				}
				if (api.contains("NiteCrewLetter")) {
					credential = credentialProvider.fetchCredential("uat_dataHub_NiteCrew_service");
//					user = propReader("uat_db_NiteCrew_user");
//					service = propReader("uat_dataHub_NiteCrew_service");
//					decoded_db_password = EncodeDecodeString(propReader("uat_dataHub_NiteCrew_pwd"), "decode");
					// System.out.println("DB------- "+ service);
					// System.out.println("DB------- "+ user);
					db_Host = propReader("UAT_db_host");
				}
				if (api.contains("APC") || api.contains("Provider Remittance") || api.contains("ClaimAjustment")
						|| api.contains("Claim Details") || api.contains("ClaimHistoryDetails API")
						|| api.contains("ClaimXten") || api.contains("ClaimOverRide") || api.contains("Contract ID")
						|| api.contains("Cross Reference") || api.contains("DCN") || api.contains("MemberDetail")
						|| api.contains("Member OPL") || api.contains("Provider Legacy")
						|| api.contains("Provider Data") || api.contains("Provider Summary API")) {
					credential = credentialProvider.fetchCredential("stage_replica_service");
//					user = propReader("db_user");
//					service = propReader("stage_replica_service");
//					decoded_db_password = EncodeDecodeString(propReader("stage_replica_service_pwd"), "decode");
					db_Host = propReader("stage_replica_host");
				}
			} else if (propReader("environment").equalsIgnoreCase("perf")) {
				db_Host = propReader("PERF_db_host");
				if (api.startsWith("z")) {
					credential = credentialProvider.fetchCredential("perf_dataHub_service");
//					service = propReader("perf_dataHub_service");
//					decoded_db_password = EncodeDecodeString(propReader("perf_dataHub_pwd"), "decode");
//					user = propReader("db_user");
//					System.out.println("DB-------      " + service);
				} else if (api.contains("NiteCrewLetter")) {
					credential = credentialProvider.fetchCredential("perf_dataHub_NiteCrew_service");
//					user = propReader("perf_db_NiteCrew_user");
//					service = propReader("perf_dataHub_NiteCrew_service");
//					decoded_db_password = EncodeDecodeString(propReader("perf_dataHub_NiteCrew_pwd"), "decode");

				} else {
					credential = credentialProvider.fetchCredential("perf_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("perf_db_pwd"), "decode");
//					service = propReader("perf_db_service");
//					user = propReader("db_user");
//
//					System.out.println("DB-------      " + service);
				}
			}

			try (Connection conn = DriverManager
					.getConnection(
							"jdbc:oracle:thin:@" + db_Host + ":" + propReader("db_port") + "/"
									+ credential.getServiceName(),
							credential.getUserName(), credential.getPassword())) {

				if (conn != null) {
					System.out.println("DB------- " + credential.getServiceName());
					System.out.println("Connected to the database!");
					Statement stmt = conn.createStatement();

					rs = stmt.executeQuery(query);

					while (rs.next()) {

						for (String key1 : key) {
							// key1 = key1.replaceAll("[^\\w\\s]", "");
							// System.out.println("----- "+key1+ rs.getObject(key1));
							results.put(key1, rs.getString(key1));
							// System.out.println("----- "+key1+ rs.getString(key1));
						}
					}

				} else {

					System.out.println("Failed to make connection!");
				}

				conn.close();

			} catch (Exception e) {
				// System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
			}

		} catch (Exception e) {
			// System.out.println(e);
		}
		return results;
	}

	public HashMap<String, String> createSQLConnectionOld(String query, ArrayList<String> key, String api) {
		HashMap<String, String> results = new HashMap<String, String>();
		try {
			ResultSet rs = null;
			try {

				Class.forName("oracle.jdbc.driver.OracleDriver");

			} catch (Exception e) {

				System.out.println("Errorrrrr");
				// e.printStackTrace();
			}
			System.out.println("Oracle JDBC Driver Registered!");
			String service = null;
			String decoded_db_password = null;
			String user = null;
			if (propReader("environment").equalsIgnoreCase("sand")) { // SAND ENV DB
				if (api.contains("Claim Details")  
						
						|| api.contains("Claim Search")) {
					decoded_db_password = EncodeDecodeString(propReader("sand_db_pwd"), "decode");
					service = propReader("sand_db_service");
					user = propReader("db_user");
					//					 System.out.println("DB-------      "+ service);
				}

				//				 String service = propReader("dataHub_service");
				//				 String decoded_db_password = EncodeDecodeString(propReader("dataHub_pwd"), "decode");
				
				//				 System.out.println("DB-------      "+ service);
				
				if (api.contains("ClaimAjustment API")||api.contains("ClaimOverRide") || api.contains("APCCode") || api.contains("Provider Remittance")|| api.contains("Claim Details")
						|| api.contains("Provider Data")||api.contains("Claim Search")||api.contains("Xten")|| api.contains("Contract ID")||api.contains("Cross Reference")|| api.contains("DCN")|| api.contains("MemberDetail")|| api.contains("OPL")|| api.contains("Provider Legacy")|| api.contains("Summary")) {
					service = propReader("sand_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("sand_dataHub_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
					
				}
				if (api.contains("NiteCrewLetter")) {
					user = propReader("sand_db_NiteCrew_user");
					service = propReader("sand_dataHub_NiteCrew_service");
					decoded_db_password = EncodeDecodeString(propReader("sand_dataHub_NiteCrew_pwd"), "decode");
					//				 System.out.println("DB-------      "+ service);
					//				 System.out.println("DB-------      "+ user);
				}
			}

			if (propReader("environment").equalsIgnoreCase("dev")) { // DEV ENV DB
				if (api.contains("Claim Search") 
						|| api.contains("Provider Data") || api.contains("ClaimOverRide") || api.contains("APCCode")||api.contains("Claim Details")
						|| api.contains("Provider Remittance") || api.contains("Reference")||api.contains("Xten")|| api.contains("Contract ID")|| api.contains("DCN")|| api.contains("MemberDetail")|| api.contains("OPL")|| api.contains("Legacy")|| api.contains("Summary")|| api.contains("ClaimHistoryDetails API")) {
					user =  propReader("db_user");
					service = propReader("dev_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("dev_dataHub_pwd"), "decode");
									 System.out.println("DB-------      "+ service);
				}
				if (api.contains("ClaimAjustment")) {
					service = propReader("dev_dataHub_service1");
					decoded_db_password = EncodeDecodeString(propReader("dev_dataHub_pwd1"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
				if (api.contains("Contract Member") 
						|| api.contains("Member Eligibility") 
						) {
					service = propReader("dev_db_service");
					decoded_db_password = EncodeDecodeString(propReader("dev_db_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
//				if (api.contains("MemberDetail")) {
//					service = propReader("dev_perf_db_service");
//					decoded_db_password = EncodeDecodeString(propReader("dev_perf_db_pwd"), "decode");
//					System.out.println("DB-------      " + service);
//					user = propReader("db_user");
//				}
				if (api.contains("NiteCrewLetter")) {
					user = propReader("dev_db_NiteCrew_user");
					service = propReader("dev_dataHub_NiteCrew_service");
					decoded_db_password = EncodeDecodeString(propReader("dev_dataHub_NiteCrew_pwd"), "decode");
					//				 System.out.println("DB-------      "+ service);
					//				 System.out.println("DB-------      "+ user);
				}
			}
			if (propReader("environment").equalsIgnoreCase("sit")) { // SIT ENVIRONMENT CHECKING...........

				if (api.contains("Member Eligibility")) {
					decoded_db_password = EncodeDecodeString(propReader("sit_db_pwd"), "decode");
					service = propReader("sit_db_service");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
				if(api.contains("ClaimAjustment API")) {
					service = propReader("sit_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
				if (api.contains("Xwalk")) {
					service = propReader("sit_dataHubStage_service");
					decoded_db_password = EncodeDecodeString(propReader("sit_dataHubStage_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
				if (api.contains("ClaimXten Details") || api.contains("Claim History")|| api.contains("APC")
						|| api.contains("Contract Member") || api.contains("Cross Reference") || api.contains("DCN")
						|| api.contains("Member OPL") || api.contains("Provider Data")
						|| api.contains("Provider Legacy") || api.contains("Provider Summary API")
						|| api.contains("Claim Details")||api.contains("ClaimHistoryDetails API")|| api.contains("Remittance")|| api.contains("ClaimOverRide")|| api.contains("ClaimAjustment")) {
					service = propReader("sit_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_pwd"), "decode");
					user = propReader("db_user");
					 System.out.println("DB------- "+ service);
				}
				if (api.contains("NiteCrewLetter")) {
					user = propReader("sit_db_NiteCrew_user");
					service = propReader("sit_dataHub_NiteCrew_service");
					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_NiteCrew_pwd"), "decode");
					// System.out.println("DB------- "+ service);
					// System.out.println("DB------- "+ user);
				}
				if (api.contains("MemberDetail") || api.contains("Contract ID")) {
					service = propReader("sit_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("sit_dataHub_pwd"), "decode");
					user = propReader("db_user");
					// System.out.println("DB------- "+ service);
				}
			} else if (propReader("environment").equalsIgnoreCase("uat")) { // ENVIRONMENT CHECKING FOR UAT
				if (api.contains("Member Eligibility") 
						|| api.contains("Contract Member")) {
					service = propReader("uat_db_service");
					decoded_db_password = EncodeDecodeString(propReader("uat_db_pwd"), "decode");
					user = propReader("db_user");

					// System.out.println("DB------- "+ service);

				}
				if(api.contains("Claim Search")) {
					decoded_db_password = EncodeDecodeString(propReader("perf_db_pwd"), "decode");
					service = propReader("perf_db_service");
					user = propReader("db_user");
				}
				if (api.contains("ClaimSearch")) {
					service = propReader("uat_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("uat_dataHub_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				}
				if (api.contains("NiteCrewLetter")) {
					user = propReader("uat_db_NiteCrew_user");
					service = propReader("uat_dataHub_NiteCrew_service");
					decoded_db_password = EncodeDecodeString(propReader("uat_dataHub_NiteCrew_pwd"), "decode");
					// System.out.println("DB------- "+ service);
					// System.out.println("DB------- "+ user);
				}
				if(api.contains("APC")|| api.contains("Provider Remittance")|| api.contains("ClaimAjustment")|| api.contains("Claim Details")|| api.contains("ClaimHistoryDetails API")|| api.contains("ClaimXten")|| api.contains("ClaimOverRide")|| api.contains("Contract ID")|| api.contains("Cross Reference")|| api.contains("DCN")||api.contains("MemberDetail")|| api.contains("Member OPL")|| api.contains("Provider Legacy")||api.contains("Provider Data")||api.contains("Provider Summary API")) {
					user = propReader("db_user");
					service = propReader("stage_replica_service");
					decoded_db_password = EncodeDecodeString(propReader("stage_replica_service_pwd"), "decode");
				}
			} else if (propReader("environment").equalsIgnoreCase("perf")) {
				if (api.startsWith("z") ) {
					service = propReader("perf_dataHub_service");
					decoded_db_password = EncodeDecodeString(propReader("perf_dataHub_pwd"), "decode");
					user = propReader("db_user");
					System.out.println("DB-------      " + service);
				} else if (api.contains("NiteCrewLetter")) {
					user = propReader("perf_db_NiteCrew_user");
					service = propReader("perf_dataHub_NiteCrew_service");
					decoded_db_password = EncodeDecodeString(propReader("perf_dataHub_NiteCrew_pwd"), "decode");

				} else {
					decoded_db_password = EncodeDecodeString(propReader("perf_db_pwd"), "decode");
					service = propReader("perf_db_service");
					user = propReader("db_user");

					System.out.println("DB-------      " + service);
				}
			}

			try (Connection conn = DriverManager.getConnection(
					"jdbc:oracle:thin:@" + propReader("db_host") + ":" + propReader("db_port") + "/" + service, user,
					decoded_db_password)) {

				if (conn != null) {
					 System.out.println("DB------- "+ service);
					 System.out.println("DB User: "+user);
					System.out.println("Connected to the database!");
					Statement stmt = conn.createStatement();

					rs = stmt.executeQuery(query);

					while (rs.next()) {

						for (String key1 : key) {
							// key1 = key1.replaceAll("[^\\w\\s]", "");
							// System.out.println("----- "+key1+ rs.getObject(key1));
							results.put(key1, rs.getString(key1));
							// System.out.println("----- "+key1+ rs.getString(key1));
						}
					}

				} else {

					System.out.println("Failed to make connection!");
				}

				conn.close();

			} catch (Exception e) {
				// System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
			}

		} catch (Exception e) {
			// System.out.println(e);
		}
		return results;
	}

	public String EncodeDecodeString(String key, String operation) {
		String coded_key = null;

		try {

			if (operation == "encode") {
				coded_key = Base64.getEncoder().encodeToString(key.getBytes(Charset.forName("UTF-8")));
			} else if (operation == "decode") {
				byte[] base64decodedBytes = Base64.getDecoder().decode(key);
				coded_key = new String(base64decodedBytes, Charset.forName("UTF-8"));

			}

			else {

			}
		} catch (Exception e) {
			System.out.println("Error for Encode and decode");

		}
		return coded_key;
	}

	// EOC
}