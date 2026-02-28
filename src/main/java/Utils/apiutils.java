package Utils;

import io.cucumber.java.Scenario;
//import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.Reporter;
//import junit.framework.Assert;
import org.testng.asserts.*;

public class apiutils {

	private static String baseURI = "";
	private static String basepath;
	utils utils = new utils();
	Response response = null;

	public void setupBasePath(String api) {
		if (utils.propReader("environment").equalsIgnoreCase("dev")
				|| utils.propReader("environment").equalsIgnoreCase("sit")
				|| utils.propReader("environment").equalsIgnoreCase("uat")
				|| utils.propReader("environment").equalsIgnoreCase("perf")) {
			if (api.contains("DCN") || (api.contains("Member Eligibility")
					|| (api.contains("MemberDetail") || (api.contains("Provider Data")
							|| (api.contains("Member OPL") || api.contains("ClaimHistoryDetails API"))))))
				baseURI = "https://environment.api.anthem.com";
			else if (api.contains("ClaimAjustment"))
				baseURI = "https://environment.api.anthem.com";
			else if (api.contains("Contract Member") || api.contains("Cross Reference"))
				baseURI = "https://environment.api.anthem.com";
			else
				baseURI = utils.propReader("baseURI");
		}else if(utils.propReader("environment").equalsIgnoreCase("sand")) {
			if(api.contains("Token")) 
				baseURI = "https://sit.anthem.com";
				
		
			if (api.contains("Provider Data")) 
				baseURI = "https://va33dlvapp304.wellpoint.com:11000/pds";
			else if (api.contains("Cross Reference"))
				baseURI = "https://va33dlvapp304.wellpoint.com:13000/pxgs";
			else if (api.contains("Claim Details"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20600/cld";
			else if (api.contains("Provider Remittance"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20700/rds/";
			else if (api.contains("ClaimHistoryDetails API"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20900/chd";
			else if (api.contains("Provider Legacy"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20300/pld";
			else if (api.contains("Provider Summary"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20400/psus";
			else if (api.contains("Claim Search"))
				baseURI = "https://va33dlvapp304.wellpoint.com:19000/rch";
			else if (api.contains("ClaimXten Details"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20800/cxds";
			else if (api.contains("APCCode"))
				baseURI = "https://va33dlvapp304.wellpoint.com:11100/apc";
			else if (api.contains("ClaimHistoryDetails"))
				baseURI = "https://va33dlvapp304.wellpoint.com:20900/chd";
			else if (api.contains("ClaimOverRide"))
				baseURI = "https://va33dlvapp304.wellpoint.com:11200/coc";
			else if (api.contains("NiteCrewLetter"))
				baseURI = "https://va33dlvapp304.wellpoint.com:18090/lis";
			else if (api.contains("Member Eligibility") && !(api.contains("History")))
				baseURI = "https://va33dlvapp304.wellpoint.com:10700/mes";
//			else if (api.contains("History"))
//				baseURI = "https://va33dlvapp304.wellpoint.com:10800/mehs";
			else if (api.contains("Member OPL"))
				baseURI = "https://va33dlvapp304.wellpoint.com:16000/mopl";
			else if (api.contains("DCN"))
				baseURI = "https://va33dlvapp304.wellpoint.com:10303/dcn";
			else if (api.contains("MemberDetail"))
				baseURI = "https://va33dlvapp304.wellpoint.com:10900/mds";
			else if (api.contains("Contract ID"))
				baseURI = "https://va33dlvapp304.wellpoint.com:10500/cos";
			else if (api.contains("ClaimAjustment"))
				baseURI = "https://va33dlvapp304.wellpoint.com:21000/cas";
		}
		String environment = utils.propReader("environment");

		if (environment.equalsIgnoreCase("dev")||environment.equalsIgnoreCase("sit") || environment.equalsIgnoreCase("uat")||environment.equalsIgnoreCase("perf")) {
			baseURI = baseURI.replace("environment", environment);
			System.out.println(" ********** environment set as " + environment);
		}
//		else
//			System.out.println("Check environment variable ! ! ! ! ! ");

//		System.out.println("\n Base Path sucessfully set as  " + environment);
	}

	public String setAPIBody(String api, HashMap<String, String> testdata) {
		String body = "";

		if (api.contains("Token Generator API")) {
			body = "grant_type=client_credentials&scope=public";
		} else if (api.contains("Provider API")) {
			if (api.contains("invalid")) {

				body = "{\r\n" + "    \"address\": {\"city\": \"" + testdata.get("address_city") + "\",\"state\": \""
						+ testdata.get("address_state") + "\",\"zip\":\"" + testdata.get("address_zip") + "\""
						+ "},\"addressType\": \"PHYSICAL\", \"offset\": " + Integer.parseInt(testdata.get("offset"))
						+ ", \"status\": \"" + testdata.get("status") + "\"}";

			} else if (api.contains("Provider ID")) {
				body = "{\r\n" + "    \"address\": {\"city\": \"" + testdata.get("address_city") + "\",\"state\": \""
						+ testdata.get("address_state") + "\",\"zip\":\"" + testdata.get("address_zip") + "\""
						+ "},\"addressType\": \"PHYSICAL\", \"providerId\":"
						+ Integer.parseInt(testdata.get("providerId")) + ", \"offset\": "
						+ Integer.parseInt(testdata.get("offset")) + ", \"status\": \"" + testdata.get("status")
						+ "\"}";

			} else if (api.contains("TAX ID")) {

				body = "{\r\n" + "    \"address\": {\"city\": \"" + testdata.get("address_city") + "\",\"state\": \""
						+ testdata.get("address_state") + "\",\"zip\":\"" + testdata.get("address_zip") + "\""
						+ "},\"addressType\": \"PHYSICAL\", \"taxId\":" + Integer.parseInt(testdata.get("taxId"))
						+ ", \"offset\": " + Integer.parseInt(testdata.get("offset")) + ", \"status\": \""
						+ testdata.get("status") + "\"}";

			}

			else {

				Object npi = testdata.get("npi");
				if (testdata.get("npi").contains("*"))
					npi = npi.toString();
				else
					npi = Integer.parseInt(npi.toString());

				body = "{\r\n" + "    \"address\": {\"city\": \"" + testdata.get("address_city") + "\",\"state\": \""
						+ testdata.get("address_state") + "\",\"zip\":\"" + testdata.get("address_zip") + "\""
						+ "},\"addressType\": \"PHYSICAL\", \"npi\":" + npi + ", \"offset\": "
						+ Integer.parseInt(testdata.get("offset")) + ", \"status\": \"" + testdata.get("status")
						+ "\"}";

			}

		} else if (api.contains("Provider Summary API")) {
			body = "{";
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if ((providerId.length() >= 0))
					body = body.concat("\"providerId\":\"" + providerId + "\"");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\"");
			}
			if (testdata.containsKey("offset")) {
				int offset = Integer.parseInt(testdata.get("offset"));
				if ((offset > 0))
					body = body.concat(",\"offset\":" + offset);
			}
			if (testdata.containsKey("pageNumber")) {
				int pageno = Integer.parseInt(testdata.get("pageNumber"));

				body = body.concat(",\"pageNumber\":" + pageno);
			}
			body = body + "}";
//			 System.out.println("BODY ------------------"+body);
		}else if (api.contains("ClaimHistoryDetails API")) {
			body = "{";
			if (testdata.containsKey("claimNumber")) {
				String claimNumber = testdata.get("claimNumber");
				if (!claimNumber.isEmpty())
					body = body.concat("\"claimNumber\":\"" + claimNumber + "\",");
			}
			if (testdata.containsKey("contractID")) {
				String contractID = testdata.get("contractID");
				if (!contractID.isEmpty())
					body = body.concat("\"contractID\":\"" + contractID + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("serviceFromDate")) {
				String serviceFromDate = testdata.get("serviceFromDate");
				if (!serviceFromDate.isEmpty())
					body = body.concat("\"serviceFromDate\":\"" + serviceFromDate + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("serviceToDate")) {
				String serviceToDate = testdata.get("serviceToDate");
				if (!serviceToDate.isEmpty())
					body = body.concat("\"serviceToDate\":\"" + serviceToDate + "\",");
			}
			if (body.length() > 2) {
				body = body.substring(0, body.length() - 1);
				body = body.concat("}");
//				 System.out.println("BODY ------------------" + body);
			}
		} else if (api.contains("APCCode")) {
			body = "{";
			if (testdata.containsKey("claimNbr")) {
				String claimNbr = testdata.get("claimNbr");
				if (!claimNbr.isEmpty())
					body = body.concat("\"claimNbr\":\"" + claimNbr + "\",");
			}
			if (testdata.containsKey("stateCode")) {
				String stateCode = testdata.get("stateCode");
				if (!stateCode.isEmpty())
					body = body.concat("\"stateCode\":\"" + stateCode + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("lineNbr")) {
				String lineNbr = testdata.get("lineNbr");
				if (!lineNbr.isEmpty())
					body = body.concat("\"lineNbr\":\"" + lineNbr + "\",");
			}
			if (testdata.containsKey("subscriberId")) {
				String subscriberId = testdata.get("subscriberId");
				if (!subscriberId.isEmpty())
					body = body.concat("\"subscriberId\":\"" + subscriberId + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("Provider Legacy")) {
			body = "{";
			if (testdata.containsKey("legacyProviderId")) {
				String legacyProviderId = testdata.get("legacyProviderId");
				if ((legacyProviderId.length() >= 0))
					body = body.concat("\"legacyProviderId\":\"" + legacyProviderId + "\",");
			}
			if (testdata.containsKey("npi")) {
				String npi = testdata.get("npi");
				if (!npi.isEmpty())
					body = body.concat("\"npi\":\"" + npi + "\",");
			}
			if (testdata.containsKey("legacyTaxId")) {
				String legacyTaxId = testdata.get("legacyTaxId");
				if (!legacyTaxId.isEmpty())
					body = body.concat("\"legacyTaxId\":\"" + legacyTaxId + "\",");
			}
			if (testdata.containsKey("billingNpi")) {
				String billingNpi = testdata.get("billingNpi");
				if (!billingNpi.isEmpty())
					body = body.concat("\"billingNpi\":\"" + billingNpi + "\",");
			}
			if (testdata.containsKey("offset")) {
				int offset = Integer.parseInt(testdata.get("offset"));
				if ((offset > 0))
					body = body.concat("\"offset\":" + offset + ",");
			}
			if (testdata.containsKey("pageNumber")) {
				int pageNumber = Integer.parseInt(testdata.get("pageNumber"));
				if ((pageNumber > 0))
					body = body.concat("\"pageNumber\":" + pageNumber + ",");
			}
			if (testdata.containsKey("taxonomy")) {
				String taxonomy = testdata.get("taxonomy");
				if (!taxonomy.isEmpty())
					body = body.concat("\"taxonomy\":\"" + taxonomy + "\",");
			}
			if (testdata.containsKey("stateCode")) {
				String stateCode = testdata.get("stateCode");
				if (!stateCode.isEmpty())
					body = body.concat("\"stateCode\":\"" + stateCode + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("planType")) {
				String planType = testdata.get("planType");
				if (!planType.isEmpty())
					body = body.concat("\"planType\":\"" + planType + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("Provider Data API")) {
			body = "{";
			body = body + " \"address\": {";
			if (testdata.containsKey("zip")) {
				String zip = testdata.get("zip");
				if (!zip.isEmpty())
					body = body.concat("\"zip\":\"" + zip + "\"");
			}
			body = body + "},";
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if ((providerId.length() >= 0))
					body = body.concat("\"providerId\":\"" + providerId + "\",");
			}
			if (testdata.containsKey("npi")) {
				String npi = testdata.get("npi");
				if (!npi.isEmpty())
					body = body.concat("\"npi\":\"" + npi + "\",");
			}
			if (testdata.containsKey("billingNpi")) {
				String billingNpi = testdata.get("billingNpi");
				if (!billingNpi.isEmpty())
					body = body.concat("\"billingNpi\":\"" + billingNpi + "\",");
			}
			if (testdata.containsKey("planType")) {
				String planType = testdata.get("planType");
				if (!planType.isEmpty())
					body = body.concat("\"planType\":\"" + planType + "\",");
			}
			if (testdata.containsKey("providerEffectiveDate")) {
				String providerEffectiveDate = testdata.get("providerEffectiveDate");
				if (!providerEffectiveDate.isEmpty())
					body = body.concat("\"providerEffectiveDate\":\"" + providerEffectiveDate + "\",");
			}
			if (testdata.containsKey("providerTermDate")) {
				String providerTermDate = testdata.get("providerTermDate");
				if (!providerTermDate.isEmpty())
					body = body.concat("\"providerTermDate\":\"" + providerTermDate + "\",");
			}
			if (testdata.containsKey("city")) {
				String city = testdata.get("city");
				if (!city.isEmpty())
					body = body.concat("\"city\":\"" + city + "\",");
			}
			if (testdata.containsKey("medicareNumber")) {
				String medicareNumber = testdata.get("medicareNumber");
				if (!medicareNumber.isEmpty())
					body = body.concat("\"medicareNumber\":\"" + medicareNumber + "\",");
			}
			if (testdata.containsKey("address1")) {
				String address1 = testdata.get("address1");
				if (!address1.isEmpty())
					body = body.concat("\"address1\":\"" + address1 + "\",");
			}
			if (testdata.containsKey("taxId")) {
				String taxId = testdata.get("taxId");
				if (!taxId.isEmpty())
					body = body.concat("\"taxId\":\"" + taxId + "\",");
			}
			if (testdata.containsKey("firstName")) {
				String firstName = testdata.get("firstName");
				if (!firstName.isEmpty())
					body = body.concat("\"firstName\":\"" + firstName + "\",");
			}
			if (testdata.containsKey("lastName")) {
				String lastName = testdata.get("lastName");
				if (!lastName.isEmpty())
					body = body.concat("\"lastName\":\"" + lastName + "\",");
			}
			if (testdata.containsKey("offset")) {
				int offset = Integer.parseInt(testdata.get("offset"));
				if ((offset > 0))
					body = body.concat("\"offset\":" + offset + ",");
			}
			if (testdata.containsKey("specialityCode")) {
				String specialityCode = testdata.get("specialityCode");
				if (!specialityCode.isEmpty())
					body = body.concat("\"specialityCode\":\"" + specialityCode + "\",");
			}
			if (testdata.containsKey("stateCode")) {
				String stateCode = testdata.get("stateCode");
				if (!stateCode.isEmpty())
					body = body.concat("\"stateCode\":\"" + stateCode + "\",");
			}
			if (testdata.containsKey("orgName")) {
				String orgName = testdata.get("orgName");
				if (!orgName.isEmpty())
					body = body.concat("\"orgName\":\"" + orgName + "\",");
			}
			if (testdata.containsKey("status")) {
				String status = testdata.get("status");
				if (!status.isEmpty())
					body = body.concat("\"status\":\"" + status + "\",");
			}
			body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			 System.out.println("BODY ------------------"+body);
		} else if (api.contains("ClaimOverRide")) {
			body = "{";
			if (testdata.containsKey("claimNbr")) {
				String claimNbr = testdata.get("claimNbr");
				if (!claimNbr.isEmpty())
					body = body.concat("\"claimNbr\":\"" + claimNbr + "\",");
			}
			if (testdata.containsKey("stateCode")) {
				String stateCode = testdata.get("stateCode");
				if (!stateCode.isEmpty())
					body = body.concat("\"stateCode\":\"" + stateCode + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("dispositionCode")) {
				String dispositionCode = testdata.get("dispositionCode");
				if (!dispositionCode.isEmpty())
					body = body.concat("\"dispositionCode\":\"" + dispositionCode + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("subscriberId")) {
				String subscriberId = testdata.get("subscriberId");
				if (!subscriberId.isEmpty())
					body = body.concat("\"subscriberId\":\"" + subscriberId + "\",");
			}
			if (testdata.containsKey("adjSeq")) {
				String adjSeq = testdata.get("adjSeq");
				if (!adjSeq.isEmpty())
					body = body.concat("\"adjSeq\":\"" + adjSeq + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
			System.out.println("BODY ------------------" + body);
		}
		 else if (api.contains("Member OPL")) {
			body = "{";
			if (testdata.containsKey("contractID")) {
				String contractID = testdata.get("contractID");
				if (!contractID.isEmpty())
					body = body.concat("\"contractID\":\"" + contractID + "\",");
			}
			if (testdata.containsKey("firstName")) {
				String firstname = testdata.get("firstName");
				if (!firstname.isEmpty())
					body = body.concat("\"firstName\":\"" + firstname + "\",");
			}
			if (testdata.containsKey("lastName")) {
				String lastname = testdata.get("lastName");
				if (!lastname.isEmpty())
					body = body.concat("\"lastName\":\"" + lastname + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------"+body);
		} else if (api.contains("MemberDetail")) {
			body = "{";
			if (testdata.containsKey("city")) {
				String city = testdata.get("city");
				if (!city.isEmpty())
					body = body.concat("\"city\":\"" + city + "\",");
			}
			if (testdata.containsKey("ssn")) {
				String ssn = testdata.get("ssn");
				if (!ssn.isEmpty())
					body = body.concat("\"ssn\":\"" + ssn + "\",");
			}
			if (testdata.containsKey("offset")) {
				String off = testdata.get("offset");
				if (!off.isEmpty()) {
					int offset = Integer.parseInt(testdata.get("offset"));
					if ((offset > 0))
						body = body.concat("\"offset\":" + offset + ",");
				}
			}
			if (testdata.containsKey("zip")) {
				String zip = testdata.get("zip");
				if (!zip.isEmpty())
					body = body.concat("\"zip\":\"" + zip + "\",");
			}
			if (testdata.containsKey("dob")) {
				String dob = testdata.get("dob");
				if (!dob.isEmpty())
					body = body.concat("\"dob\":\"" + dob + "\",");
			}
			if (testdata.containsKey("state")) {
				String state = testdata.get("state");
				if (!state.isEmpty())
					body = body.concat("\"state\":\"" + state + "\",");
			}
			if (testdata.containsKey("firstName")) {
				String firstname = testdata.get("firstName");
				if (!firstname.isEmpty())
					body = body.concat("\"firstName\":\"" + firstname + "\",");
			}
			if (testdata.containsKey("middleName")) {
				String middleName = testdata.get("middleName");
				if (!middleName.isEmpty())
					body = body.concat("\"middleName\":\"" + middleName + "\",");
			}
			if (testdata.containsKey("lastName")) {
				String lastname = testdata.get("lastName");
				if (!lastname.isEmpty())
					body = body.concat("\"lastName\":\"" + lastname + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------"+body);

		} else if (api.contains("Cross Reference")) {
			body = "{";

			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("npiID")) {
				String npiID = testdata.get("npiID");
				if (!npiID.isEmpty())
					body = body.concat("\"npiID\":\"" + npiID + "\",");
			}
			if (testdata.containsKey("npiIDs")) {
				String npiIDs = testdata.get("npiIDs");
				if (!npiIDs.isEmpty() && npiIDs.contains(","))
					npiIDs = npiIDs.replaceAll(",", "\",\"");
				body = body.concat("\"npiIDs\":[\"" + npiIDs + "\"],");
			}
			if (testdata.containsKey("legacyID")) {
				String legacyID = testdata.get("legacyID");
				if (!legacyID.isEmpty())
					body = body.concat("\"legacyID\":\"" + legacyID + "\",");
			}
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if (!providerId.isEmpty())
					body = body.concat("\"providerId\":\"" + providerId + "\",");
			}
			if (testdata.containsKey("firstName")) {
				String firstName = testdata.get("firstName");
				if (!firstName.isEmpty())
					body = body.concat("\"firstName\":\"" + firstName + "\",");
			}
			if (testdata.containsKey("lastName")) {
				String lastName = testdata.get("lastName");
				if (!lastName.isEmpty())
					body = body.concat("\"lastName\":\"" + lastName + "\",");
			}
			if (testdata.containsKey("state")) {
				String state = testdata.get("state");
				if (!state.isEmpty())
					body = body.concat("\"state\":\"" + state + "\",");
			}
			if (testdata.containsKey("taxID")) {
				String taxID = testdata.get("taxID");
				if (!taxID.isEmpty())
					body = body.concat("\"taxID\":\"" + taxID + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("effectiveDate")) {
				String effectiveDate = testdata.get("effectiveDate");
				if (!effectiveDate.isEmpty())
					body = body.concat("\"effectiveDate\":\"" + effectiveDate + "\",");
			}
			if (testdata.containsKey("cancelDate")) {
				String cancelDate = testdata.get("cancelDate");
				if (!cancelDate.isEmpty())
					body = body.concat("\"cancelDate\":\"" + cancelDate + "\",");
			}
			if (testdata.containsKey("npiType")) {
				String npiType = testdata.get("npiType");
				if (!npiType.isEmpty())
					body = body.concat("\"npiType\":\"" + npiType + "\",");
			}
			if (testdata.containsKey("status")) {
				String status = testdata.get("status");
				if (!status.isEmpty())
					body = body.concat("\"status\":\"" + status + "\",");
			}
			if (testdata.containsKey("claimType")) {
				String claimType = testdata.get("claimType");
				if (!claimType.isEmpty())
					body = body.concat("\"claimType\":\"" + claimType + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("Claim Details")) {
			body = "{";
			if (testdata.containsKey("claimNumber")) {
				String claimNumber = testdata.get("claimNumber");
				if (!claimNumber.isEmpty())
					body = body.concat("\"claimNumber\":\"" + claimNumber + "\",");
			}
			if (testdata.containsKey("claimSource")) {
				String claimSource = testdata.get("claimSource");
				if (!claimSource.isEmpty())
					body = body.concat("\"claimSource\":\"" + claimSource + "\",");
			}
//			if (testdata.containsKey("claimStatus")) {
//				String claimStatus = testdata.get("claimStatus");
//				if (!claimStatus.isEmpty() && claimStatus.contains(","))
//					claimStatus = claimStatus.replaceAll(",", "\",\"");
//				body = body.concat("\"claimStatus\":[\"" + claimStatus + "\"],");
//			}
			if (testdata.containsKey("totalChargeAmount")) {
				String totalChargeAmount = testdata.get("totalChargeAmount");
				if (!totalChargeAmount.isEmpty())
					body = body.concat("\"totalChargeAmount\":\"" + totalChargeAmount + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("dispositionCode")) {
				String dispositionCode = testdata.get("dispositionCode");
				if (!dispositionCode.isEmpty())
					body = body.concat("\"dispositionCode\":\"" + dispositionCode + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("contractID")) {
				String contractID = testdata.get("contractID");
				if (!contractID.isEmpty())
					body = body.concat("\"contractID\":\"" + contractID + "\",");
			}
			if (testdata.containsKey("patientFirstName")) {
				String patientFirstName = testdata.get("patientFirstName");
				if (!patientFirstName.isEmpty())
					body = body.concat("\"patientFirstName\":\"" + patientFirstName + "\",");
			}
			if (testdata.containsKey("npi")) {
				String npi = testdata.get("npi");
				if (!npi.isEmpty())
					body = body.concat("\"npi\":\"" + npi + "\",");
			}
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if (!providerId.isEmpty())
					body = body.concat("\"providerId\":\"" + providerId + "\",");
			}
			if (testdata.containsKey("denialCodes")) {
				String denialCodes = testdata.get("denialCodes");
				if (!denialCodes.isEmpty() && denialCodes.contains(","))
					denialCodes = denialCodes.replaceAll(",", "\",\"");
				body = body.concat("\"denialCodes\":[\"" + denialCodes + "\"],");
			}
			if (testdata.containsKey("diagnosisCodes")) {
				String diagnosisCodes = testdata.get("diagnosisCodes");
				if (!diagnosisCodes.isEmpty() && diagnosisCodes.contains(","))
					diagnosisCodes = diagnosisCodes.replaceAll(",", "\",\"");
				body = body.concat("\"diagnosisCodes\":[\"" + diagnosisCodes + "\"],");
			}
			if (testdata.containsKey("procedureCodes")) {
				String procedureCodes = testdata.get("procedureCodes");
				if (!procedureCodes.isEmpty() && procedureCodes.contains(","))
					procedureCodes = procedureCodes.replaceAll(",", "\",\"");
				body = body.concat("\"procedureCodes\":[\"" + procedureCodes + "\"],");
			}
			if (testdata.containsKey("state")) {
				String state = testdata.get("state");
				if (!state.isEmpty())
					body = body.concat("\"state\":\"" + state + "\",");
			}
			if (testdata.containsKey("revenueCodes")) {
				String revenueCodes = testdata.get("revenueCodes");
				if (!revenueCodes.isEmpty() && revenueCodes.contains(","))
					revenueCodes = revenueCodes.replaceAll(",", "\",\"");
				body = body.concat("\"revenueCodes\":[\"" + revenueCodes + "\"],");
			}
			if (testdata.containsKey("planType")) {
				String planType = testdata.get("planType");
				if (!planType.isEmpty())
					body = body.concat("\"planType\":\"" + planType + "\",");
			}
			if (testdata.containsKey("taxId")) {
				String taxId = testdata.get("taxId");
				if (!taxId.isEmpty())
					body = body.concat("\"taxId\":\"" + taxId + "\",");
			}
			if (testdata.containsKey("serviceFromDate")) {
				String serviceFromDate = testdata.get("serviceFromDate");
				if (!serviceFromDate.isEmpty())
					body = body.concat("\"serviceFromDate\":\"" + serviceFromDate + "\",");
			}
			if (testdata.containsKey("serviceToDate")) {
				String serviceToDate = testdata.get("serviceToDate");
				if (!serviceToDate.isEmpty())
					body = body.concat("\"serviceToDate\":\"" + serviceToDate + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("ClaimAjustment API")) {
			body = "{";
			if (testdata.containsKey("claimNumber")) {
				String claimNumber = testdata.get("claimNumber");
				if (!claimNumber.isEmpty())
					body = body.concat("\"claimNumber\":\"" + claimNumber + "\",");
			}

			if (testdata.containsKey("state")) {
				String state = testdata.get("state");
				if (!state.isEmpty())
					body = body.concat("\"state\":\"" + state + "\",");
			}
			if (testdata.containsKey("dispositionCode")) {
				String dispositionCode = testdata.get("dispositionCode");
				if (!dispositionCode.isEmpty())
					body = body.concat("\"dispositionCode\":\"" + dispositionCode + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}

			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			 System.out.println("BODY ------------------" + body);

		} else if (api.contains("ClaimXten Details")) {
			body = "{";
			if (testdata.containsKey("claimStatus")) {
				String claimStatus = testdata.get("claimStatus");
				if (!claimStatus.isEmpty() && claimStatus.contains(","))
					claimStatus = claimStatus.replaceAll(",", "\",\"");
				body = body.concat("\"claimStatus\":[\"" + claimStatus + "\"],");
			}
			if (testdata.containsKey("patientDob")) {
				String patientDob = testdata.get("patientDob");
				if (!patientDob.isEmpty())
					body = body.concat("\"patientDob\":\"" + patientDob + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("contractID")) {
				String contractID = testdata.get("contractID");
				if (!contractID.isEmpty())
					body = body.concat("\"contractID\":\"" + contractID + "\",");
			}
			if (testdata.containsKey("memberID")) {
				String memberID = testdata.get("memberID");
				if (!memberID.isEmpty())
					body = body.concat("\"memberID\":\"" + memberID + "\",");
			}
			if (testdata.containsKey("patientFirstName")) {
				String patientFirstName = testdata.get("patientFirstName");
				if (!patientFirstName.isEmpty())
					body = body.concat("\"patientFirstName\":\"" + patientFirstName + "\",");
			}
			if (testdata.containsKey("planType")) {
				String planType = testdata.get("planType");
				if (!planType.isEmpty())
					body = body.concat("\"planType\":\"" + planType + "\",");
			}
			if (testdata.containsKey("serviceFromDate")) {
				String serviceFromDate = testdata.get("serviceFromDate");
				if (!serviceFromDate.isEmpty())
					body = body.concat("\"serviceFromDate\":\"" + serviceFromDate + "\",");
			}
			if (testdata.containsKey("serviceToDate")) {
				String serviceToDate = testdata.get("serviceToDate");
				if (!serviceToDate.isEmpty())
					body = body.concat("\"serviceToDate\":\"" + serviceToDate + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("NiteCrewLetter")) {
			body = "{";
			if (testdata.containsKey("claimNbr")) {
				String claimNbr = testdata.get("claimNbr");
				if (!claimNbr.isEmpty())
					body = body.concat("\"claimNbr\":\"" + claimNbr + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------" + body);
		} else if (api.contains("Claim Search")) {
			body = "{";
			if (testdata.containsKey("claimNumber")) {
				String claimNumber = testdata.get("claimNumber");
				if (!claimNumber.isEmpty())
					body = body.concat("\"claimNumber\":\"" + claimNumber + "\",");
			}
			if (testdata.containsKey("claimStatus")) {
				String claimStatus = testdata.get("claimStatus");
				if (!claimStatus.isEmpty())
					body = body.concat("\"claimStatus\":\"" + claimStatus + "\",");
			}
			if (testdata.containsKey("totalChargeAmount")) {
				String totalChargeAmount = testdata.get("totalChargeAmount");
				if (!totalChargeAmount.isEmpty())
					body = body.concat("\"totalChargeAmount\":\"" + totalChargeAmount + "\",");
			}
			if (testdata.containsKey("pageNumber")) {
				String pageNumber = testdata.get("pageNumber");
				if (!pageNumber.isEmpty())
					body = body.concat("\"pageNumber\":\"" + pageNumber + "\",");
			}
			if (testdata.containsKey("dispositionCode")) {
				String dispositionCode = testdata.get("dispositionCode");
				if (!dispositionCode.isEmpty())
					body = body.concat("\"dispositionCode\":\"" + dispositionCode + "\",");
			}
			if (testdata.containsKey("contractID")) {
				String contractID = testdata.get("contractID");
				if (!contractID.isEmpty())
					body = body.concat("\"contractID\":\"" + contractID + "\",");
			}
			if (testdata.containsKey("patientFirstName")) {
				String patientFirstName = testdata.get("patientFirstName");
				if (!patientFirstName.isEmpty())
					body = body.concat("\"patientFirstName\":\"" + patientFirstName + "\",");
			}
			if (testdata.containsKey("patientLastName")) {
				String patientLastName = testdata.get("patientLastName");
				if (!patientLastName.isEmpty())
					body = body.concat("\"patientLastName\":\"" + patientLastName + "\",");
			}
			if (testdata.containsKey("patientMiddleName")) {
				String patientMiddleName = testdata.get("patientMiddleName");
				if (!patientMiddleName.isEmpty())
					body = body.concat("\"patientMiddleName\":\"" + patientMiddleName + "\",");
			}
			if (testdata.containsKey("npi")) {
				String npi = testdata.get("npi");
				if (!npi.isEmpty())
					body = body.concat("\"npi\":\"" + npi + "\",");
			}
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if (!providerId.isEmpty())
					body = body.concat("\"providerId\":\"" + providerId + "\",");
			}
			if (testdata.containsKey("state")) {
				String state = testdata.get("state");
				if (!state.isEmpty())
					body = body.concat("\"state\":\"" + state + "\",");
			}
			if (testdata.containsKey("planType")) {
				String planType = testdata.get("planType");
				if (!planType.isEmpty())
					body = body.concat("\"planType\":\"" + planType + "\",");
			}
			if (testdata.containsKey("taxId")) {
				String taxId = testdata.get("taxId");
				if (!taxId.isEmpty())
					body = body.concat("\"taxId\":\"" + taxId + "\",");
			}
			if (testdata.containsKey("serviceFromDate")) {
				String serviceFromDate = testdata.get("serviceFromDate");
				if (!serviceFromDate.isEmpty())
					body = body.concat("\"serviceFromDate\":\"" + serviceFromDate + "\",");
			}
			if (testdata.containsKey("serviceToDate")) {
				String serviceToDate = testdata.get("serviceToDate");
				if (!serviceToDate.isEmpty())
					body = body.concat("\"serviceToDate\":\"" + serviceToDate + "\",");
			}
			if (testdata.containsKey("offset")) {
				String offset = testdata.get("offset");
				if (!offset.isEmpty())
					body = body.concat("\"offset\":\"" + offset + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
			System.out.println("BODY ------------------" + body);
		} else if (api.contains("Provider Remittance")) {
			body = "{";
			if (testdata.containsKey("providerId")) {
				String providerId = testdata.get("providerId");
				if (!providerId.isEmpty())
					body = body.concat("\"providerId\":\"" + providerId + "\",");
			}
			if (testdata.containsKey("planId")) {
				String planId = testdata.get("planId");
				if (!planId.isEmpty())
					body = body.concat("\"planId\":\"" + planId + "\",");
			}
			if (testdata.containsKey("test")) {
				String test = testdata.get("test");
				if (!test.isEmpty())
					body = body.concat("\"test\":\"" + test + "\",");
			}
			if (testdata.containsKey("performingProviderID")) {
				String performingProviderID = testdata.get("performingProviderID");
				if (!performingProviderID.isEmpty())
					body = body.concat("\"performingProviderID\":\"" + performingProviderID + "\",");
			}
			if (testdata.containsKey("stateCode")) {
				String stateCode = testdata.get("stateCode");
				if (!stateCode.isEmpty())
					body = body.concat("\"stateCode\":\"" + stateCode + "\",");
			}
			if (body.length() > 2)
				body = body.substring(0, body.length() - 1);
			body = body.concat("}");
//			System.out.println("BODY ------------------"+body);
		} else if (api.contains("HCPC") || (api.contains("ICD"))
				|| (api.contains("Revenue") || api.contains("DiagnosisCode") || api.contains("POS")
						|| api.contains("TOB") || api.contains("Occurrence") || api.contains("MODIFIER")
						|| api.contains("MSI") || api.contains("MPI") || api.contains("TOS")
						|| api.contains("RejectRemarks"))) {
			String code_value = testdata.get("codeValue");
			String code_type = testdata.get("codeType");
			if (code_value == null)
				code_value = "";
			if (code_type == null)
				code_type = "";

			body = "{\r\n" + "    \"codeType\":\"" + code_type + "\",\r\n" + "    \"codeValue\":\"" + code_value
					+ "\"\r\n" + " }";
		}
		else if (api.contains("Contract ID")) {
			String contract_id = testdata.get("contractID");
			if (contract_id == null)
				contract_id = "";

			body = "{\r\n" + "    \"contractID\":\"" + contract_id + "\" }";
//			System.out.println("BODY ------------------"+body);

			Reporter.log("Request body: " + body.toString());
		}

		else if (api.contains("DCN")) {
			String state = testdata.get("state_id");
			state = state.replaceAll("!", "");
			body = "{\"docCtrlNbr\": \"" + testdata.get("doc_ctrl_nbr") + "\",\"state\": \"" + state + "\"}";

		} else {

			String mem_id = testdata.get("member_id");
			String mem_key = testdata.get("member_key");
			String subscriber_id = testdata.get("subscriber_id");

			body = "{\"member_id\": \"" + mem_id + "\",\"member_key\": \"" + mem_key + "\", \"subscriber_id\": \""
					+ subscriber_id + "\"}";
		}
		return body;

	}

	public RequestSpecification formatAPIBody(String basepath, String body, HashMap headers) {
		RequestSpecification request = RestAssured.given();
		request.baseUri(baseURI);
		request.basePath(basepath);
		request.relaxedHTTPSValidation();
		request.headers(headers);
		request.body(body);
//		System.out.println("URL"+basepath);
		return request;
	}

	public Response makeAPICall(String method, RequestSpecification body) throws InterruptedException {
		if (method.equalsIgnoreCase("get")) {
			response = body.get();
		} else if (method.equalsIgnoreCase("put")) {
			response = body.put();
		} else if (method.equalsIgnoreCase("post")) {
			response = body.post();
		} else {
			assert (1 == 0);
			System.out.println("Invalid API METHOD");
		}
		System.out.println("\n Made API Call sucessully ");
		Thread.sleep(200);

		return response;
	}

	public Response returnLatestResponse() {
		return response;
	}

	public int getStatusCode(Response response) {
		return response.getStatusCode();
	}

	public void getStatusLineForPositiveScenario() {
		String statusLine = response.statusLine();
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK");
		System.out.println("Status Line validation passed");
	}

	public void getStatusLineForNegativeScenario() {
		String statusLine = response.statusLine();
		Assert.assertEquals(statusLine, "HTTP/1.1 400 Bad Request");
		System.out.println("Status Line validation passed for negative scenario");
	}

	public ResponseBody getResponseBody(Response response) {
		return response.getBody();
	}

	public void verifyStatusCode(int actual, int expected) {
		Assert.assertTrue(actual == expected);
		System.out.println("Status Code valdiation Passed");
	}

	public String getDataFromResponse(Response response, String path) {
		return response.getBody().jsonPath().getString(path);

	}

	public Boolean VerifyDataFromResponse(Response response, String value) {
		// return response.getBody().jsonPath().getString(path);
		return response.getBody().asString().contains(value);
	}
	public String fetchTimeStamp() {
		Date date = new Date(); 
		DateFormat formatter = new SimpleDateFormat("dd MMM yyyy HH:mm:ss:SSS");
		formatter.setTimeZone(TimeZone.getTimeZone("US/Eastern")); 
		return formatter.format(date);
	}

	public void verifyDataFromResponse(String actual, String expected) {
		Boolean flag = false;
		flag = actual.equalsIgnoreCase(expected);
		if (!flag) {
			if (expected.contains("||")) {
				String[] exp = expected.split("||");
				for (String expec : exp) {

					flag = actual.contains(expec);
					if (flag)
						break;
				}
			} else
				flag = expected.contains(actual);
		}
		if (!flag)
			flag = actual.contains(expected);
		System.out.println("ACT : " + actual);
		System.out.println("EXP :" + expected);
		Assert.assertTrue(flag);

	}

	public void verifyDataFromDB(String query, ArrayList<String> expected, HashMap<String, String> testdata) {
		HashMap<String, String> results = new HashMap<String, String>();
		results = utils.createSQLConnection(query, expected, "test");
		for (Entry<String, String> set : results.entrySet()) {
			if (testdata.get(set.getKey()).contains("!")) {
				String data = testdata.get(set.getKey());
				data = data.replaceAll("!", "");
				assert !set.getValue().equalsIgnoreCase(data);
//				System.out.println("Not present DB Validation passed for " + set.getKey());
			} else {
				assert set.getValue().equalsIgnoreCase(testdata.get(set.getKey()));
//				System.out.println("DB Validation passed for " + set.getKey());
			}
		}
	}

	private static String getString(Object obj) {
	    return obj == null ? "" : obj.toString().trim();
	}

		private static String normalizeDate(Object obj) {
			if (obj == null)
				return "";
	
			try {
				// API format: "2015-01-19"
				SimpleDateFormat apiFormat = new SimpleDateFormat("yyyy/MM/dd");
	
				// DB format: "2015/01/19"
				SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
	
				Date date = apiFormat.parse(obj.toString().trim());
				return dbFormat.format(date);
			} catch (Exception e) {
				// fallback to raw string if parsing fails
				return obj.toString().trim();
			}
		}

	private static String getFirstValue(Object obj) {
	    if (obj instanceof List && !((List<?>) obj).isEmpty()) {
	        return ((List<?>) obj).get(0).toString().trim();
	    }
	    return obj == null ? "" : obj.toString().replaceAll("[\\[\\]\\s]", "").trim();
	}

	public void verifyFormattedDataFromDB(String query, ArrayList<String> expected, HashMap<String, String> testdata,
			String api) {
		HashMap<String, String> results = new HashMap<String, String>();
		String exp_msg;
		System.out.println("\n \n ------> QUERY  : " + query);
//		System.out.println("Expected  : "+expected);
		results = utils.createSQLConnection(query, expected, api);
		System.out.println("Results : "+results.toString());
		if (results.size() == 0) {
			if(api.contains("Claim Details")) {

				int start = query.indexOf('(');
				int end = query.lastIndexOf(')');
				String paramString = query.substring(start + 1, end);

				String[] rawParams = paramString.split(",(?![^()]*\\))");
			}
			else {
				String code = query.split("=")[1].replace("'", "");
			if (query.contains("ICD9_CODE") || query.contains("type_of_bill_code") || query.contains("occurrence_code"))

				Assert.assertEquals(testdata.get("body"), "No data found for " + code);
			else if (query.contains("modifier_code"))
				Assert.assertEquals(testdata.get("body"), "No data found for" + code);
			else if(query.contains("FEPCS_CLAIM_ADJSTMNT_VW")|| query.contains("FEPCS_CLAIM_LINE_ADJSTMNT_VW"))
			    Assert.assertEquals(testdata.get("details"), "No Data found for the given details");
			else if (query.contains("POS_VW") || query.contains("TOS_VW") || query.contains("REJECT_REMARKS"))
				Assert.assertEquals(testdata.get("body"), "No data found for " + testdata.get("codeValue"));
			else if (query.contains("Member_id"))
				Assert.assertEquals(testdata.get("details"), "No Data found for the given contractID and memberID");
			else if (query.contains("LGCY_MSTR.clm005_night_crew_letters")|| query.contains("FEPCS_FUSION_CLAIM_SEARCH_VW"))
				Assert.assertEquals(testdata.get("details"), "No Data found for the given details");
			else if (query.contains("FEPCS_PROV_REMIT_API_VW"))
				Assert.assertEquals(testdata.get("details"), "No Data Found");
			else if(query.contains("FEPCS_CLAIM_ADJSTMNT_VW"))
				Assert.assertEquals(testdata.get("body"), "No data found for " + testdata.get("codeValue"));
			else if (query.contains("FEPCS_MEMBER_DTL_API_VW")) {
				if(response.time()<5000)
					 exp_msg = "No Data found for the given details";
				else 
					 exp_msg = "The DataBase request has timed out";
				if (!testdata.get("details").equalsIgnoreCase(exp_msg.trim()))
					exp_msg = "No Data found for the given details";
				Assert.assertEquals(testdata.get("details"), exp_msg);
			} else if (query.contains("fusi_mstr.fepcs_fusion_claim_vw")
					&& query.contains("fusi_mstr.fepcs_fusion_claim_line_vw") || query.contains("FEPCS_CLAIM_APC_OVERRIDE_CD_VW")) {

				Assert.assertEquals(testdata.get("details"), "No Data Found");
			} else if (query.contains("FEPCS_MEMBER_OPL_API_VW"))
				Assert.assertEquals(testdata.get("message"), "No Data found for the given request");
			else if (query.contains("FEPCS_PROVIDER_SEARCH_API_VW") || query.contains("FEPCS_PROV_LGCY_DTLS_SRVC_VW")|| query.contains("FEPCS_PROV_REMITTANCE_VW") || query.contains("FEPCS_PROV_DATA_FUSION_PRIM_MV")
					|| query.contains("FEPCS_PROV_ORG_SUMM_SRVC_VW")) {
				 exp_msg = "No Data Found";
				if (!testdata.get("details").equalsIgnoreCase(exp_msg.trim()))
					exp_msg = "No Providers Found Affiliated with ORG";
				if (!testdata.get("details").equalsIgnoreCase(exp_msg.trim()))
					exp_msg = "No Data Found ";
				Assert.assertEquals(testdata.get("details"), exp_msg);
			} else if (query.contains("FUSION_CLAIM_HIST_VW") || query.contains("FEPCS_PROV_NPI_XREF_VW") || query.contains("FEPCS_FUSION_CLAIM_HIST_VW") || api.contains("FEPCS_FUSION_CLAIM_SEARCH_VW")
					 || query.contains("FUSI_MSTR.PKG_CLAIMSXTEN_API.FUNC_CLAIMSXTEN_HDR_API")|| query.contains("FEPCS_CLAIM_HIST_DTLS_API_VW ")||api.contains("FEPCS_FUSION_CLM_LINE_DTL_VW ")) {
					exp_msg = "No Data found for the given details";
				Assert.assertEquals(testdata.get("message"), exp_msg);
			}else if(query.contains("FEPCS_CLAIM_DETAIL_API_FN")) {
				exp_msg = "No Data found for the given details";
			}
			else
				Assert.assertEquals(testdata.get("body"), "No data found for" + code);
			System.out.println("DB Validation passed for values not in DB");
		}
		} else {
			if (api.contains("Xten")||api.contains("Claim Details")) {

				Pattern datePattern = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}.*");
				
				for (Map.Entry<String, String> entry : results.entrySet()) {
				    String value = entry.getValue();
				    if (value != null && datePattern.matcher(value).matches()) {
				        results.put(entry.getKey(), value.substring(0, value.indexOf(" ")));
				    }
				}

			}
			for (Entry<String, String> set : results.entrySet()) {
			System.out.println("VALUEE DB- -- - - " + set.getValue() + "  -  " + set.getKey() + " API-- " + testdata.get(set.getKey()));
				if (set.getValue() != null) {
					if (set.getKey().equalsIgnoreCase("claim_key")) {
						testdata.put("claim_key", set.getValue());

					} else
						Assert.assertEquals(set.getValue().trim(), testdata.get(set.getKey()).trim());

				}

				else {

					Boolean flag = false;
					try {
						flag = testdata.get(set.getKey()).equalsIgnoreCase("");
						if (flag)
							Assert.assertEquals(testdata.get(set.getKey()), "");
					} catch (Exception e) {
						try {
							Assert.assertEquals(null, testdata.get(set.getKey()));
						} catch (Exception e1) {
							Assert.assertEquals("null", testdata.get(set.getKey()));
						}
					}

				}

				System.out.println("DB Validation passed for " + set.getKey());
			}
		}
	}

    public String fetchClaimKey(String query, ArrayList<String> expected,String api) {
    	HashMap<String, String> results = new HashMap<String, String>();
    	expected.add("CLAIM_KEY");
//    	System.out.println("\n \n ------> QUERY  : " + query);
//		System.out.println("Expected  : "+expected);
		results = utils.createSQLConnection(query, expected, api);
		return results.get("CLAIM_KEY");
	}
	public void verifyMultipleDataFromDB(String query, ArrayList<String> expected, HashMap<String, String> testdata,
			String api) {
		Response resp = returnLatestResponse();
		HashMap<String, String> results = new HashMap<String, String>();
//		System.out.println("\n \n ------> QUERY  : " + query);
//		System.out.println("Expected  : "+expected);
		results = utils.createSQLConnection(query, expected, api);
//		System.out.println("Results : "+results.toString());
		for (Entry<String, String> set : results.entrySet()) {
//		System.out.println("VALUEE DB- -- - - " + set.getValue() + "  -  " + set.getKey() + " API-- " + testdata.get(set.getKey()));
			if (set.getValue() != null) {

				String[] value = set.getValue().trim().split(",");
				String[] data;
//				System.out.println(" key "+set.getKey());
				if (set.getKey() == "PATIENT_REASON_CODE") {
					String temp = resp.getBody().jsonPath().get("content[0].reasonForVisitCodes").toString();
					data = temp.split("reasonForVisitCode");
					for (int i = 0; i < data.length - 1; i++) {
//						System.out.println("VALUEE DB- -- - - "+value[i]+"  - reasonForVisitCode -- "+resp.getBody().jsonPath().get("content[0].reasonForVisitCodes["+i+"].reasonForVisitCode").toString());
						Assert.assertEquals(value[i], resp.getBody().jsonPath()
								.get("content[0].reasonForVisitCodes[" + i + "].reasonForVisitCode").toString());

					}
//					System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "PROVIDER_SPECIALTY") {
					String temp = resp.getBody().jsonPath().get("content[0].providerSpecialities").toString();
					data = temp.split("providerSpeciality");
					for (int i = 0; i < data.length - 1; i++) {
//					System.out.println("VALUEE DB- -- - - "+value[i]+"  -  providerSpeciality -- "+resp.getBody().jsonPath().get("content[0].providerSpecialities["+i+"].providerSpeciality").toString());
						Assert.assertEquals(value[i], resp.getBody().jsonPath()
								.get("content[0].providerSpecialities[" + i + "].providerSpeciality").toString());

					}
//				System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "PRINCIPAL_DIAGNOSIS_CODE") {
					String temp = resp.getBody().jsonPath().get("content[0].diagnosisCodes").toString();
					data = temp.split("principalDiagnosisCode");
					for (int i = 0; i < data.length - 1; i++) {

//							System.out.println("VALUEE DB- -- - - "+value[i]+"  - principalDiagnosisCode -- "+resp.getBody().jsonPath().get("content[0].diagnosisCodes["+i+"].principalDiagnosisCode").toString());
						Assert.assertEquals(value[i], resp.getBody().jsonPath()
								.get("content[0].diagnosisCodes[" + i + "].principalDiagnosisCode").toString());

					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "OCCUR_INFO") {
					String temp = resp.getBody().jsonPath().get("content[0].occuranceCodes").toString();
					data = temp.split("occuranceCode");
					for (int i = 0; i < data.length - 1; i++) {
						String[] val = null;
						if (value[i].contains(";"))
							val = value[i].split(";");

						if (val[0].equalsIgnoreCase("(null)"))
							val[0] = null;
						if (val[1].equalsIgnoreCase("(null)"))
							val[1] = null;
						String resp_val = resp.getBody().jsonPath()
								.get("content[0].occuranceCodes[" + i + "].occuranceDate");
						if (resp_val.isEmpty())
							resp_val = null;

//							System.out.println("VALUEE DB- -- - - "+val[0]+"  - occuranceCode -- "+resp.getBody().jsonPath().get("content[0].occuranceCodes["+i+"].occuranceCode"));
						Assert.assertEquals(val[0],
								resp.getBody().jsonPath().get("content[0].occuranceCodes[" + i + "].occuranceCode"));
//							System.out.println("VALUEE DB- -- - - "+val[1]+"  - occuranceDate -- "+resp.getBody().jsonPath().get("content[0].occuranceCodes["+i+"].occuranceDate"));
						Assert.assertEquals(val[1], resp_val);

					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}

				if (set.getKey() == "ORIGINAL_CAUSE_INFO") {
					String temp = resp.getBody().jsonPath().get("content[0].otherDiagnosisCodes").toString();
					data = temp.split("otherDiagnosisCode");
					for (int i = 0; i < data.length - 1; i++) {
						String[] val = null;
						if (value[i].contains(";"))
							val = value[i].split(";");

						if (val[0].equalsIgnoreCase("(null)"))
							val[0] = null;
						if (val[1].equalsIgnoreCase("(null)"))
							val[1] = null;

//							System.out.println("VALUEE DB- -- - - "+val[0]+"  - otherDiagnosisCode -- "+resp.getBody().jsonPath().get("content[0].otherDiagnosisCodes["+i+"].otherDiagnosisCode"));
						Assert.assertEquals(val[0], resp.getBody().jsonPath()
								.get("content[0].otherDiagnosisCodes[" + i + "].otherDiagnosisCode"));
//							System.out.println("VALUEE DB- -- - - "+val[1]+"  - otherDiagnosisAdmissionIndicator -- "+resp.getBody().jsonPath().get("content[0].otherDiagnosisCodes["+i+"].otherDiagnosisAdmissionIndicator"));
						Assert.assertEquals(val[1], resp.getBody().jsonPath()
								.get("content[0].otherDiagnosisCodes[" + i + "].otherDiagnosisAdmissionIndicator"));

					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "VALUE_CODE_INFO") {
					String temp = resp.getBody().jsonPath().get("content[0].valueCodes").toString();
					data = temp.split("valueCodeAmount");
					for (int i = 0; i < data.length - 1; i++) {
						String[] val = null;
						if (value[i].contains(";"))
							val = value[i].split(";");

						if (val[0].equalsIgnoreCase("(null)"))
							val[0] = null;
						if (val[1].equalsIgnoreCase("(null)"))
							val[1] = null;

//							System.out.println("VALUEE DB- -- - - "+val[0]+"  - valueCode -- "+resp.getBody().jsonPath().get("content[0].valueCodes["+i+"].valueCode"));
						Assert.assertEquals(val[0],
								resp.getBody().jsonPath().get("content[0].valueCodes[" + i + "].valueCode"));
//							System.out.println("VALUEE DB- -- - - "+val[1]+"  - valueCodeAmount -- "+resp.getBody().jsonPath().get("content[0].valueCodes["+i+"].valueCodeAmount"));
						Assert.assertEquals(val[1],
								resp.getBody().jsonPath().get("content[0].valueCodes[" + i + "].valueCodeAmount"));

					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "PRINCIPAL_PROCEDURE_CODE") {
					String temp = resp.getBody().jsonPath().get("content[0].procedureCodes").toString();
					data = temp.split("principalProcedureCode");
					for (int i = 0; i < data.length - 1; i++) {
						String[] val = null;
						if (value[i].contains(";"))
							val = value[i].split(";");

						if (val[0].equalsIgnoreCase("(null)"))
							val[0] = null;
						if (val[1].equalsIgnoreCase("(null)"))
							val[1] = null;
						if (val[2].equalsIgnoreCase("(null)"))
							val[2] = null;

//							System.out.println("VALUEE DB- -- - - "+val[0]+"  - principalProcedureCode -- "+resp.getBody().jsonPath().get("content[0].procedureCodes["+i+"].principalProcedureCode"));
						Assert.assertEquals(val[0], resp.getBody().jsonPath()
								.get("content[0].procedureCodes[" + i + "].principalProcedureCode"));
//							System.out.println("VALUEE DB- -- - - "+val[1]+"  - principalProcedureCodeDate -- "+resp.getBody().jsonPath().get("content[0].procedureCodes["+i+"].principalProcedureCodeDate"));
						Assert.assertEquals(val[1], resp.getBody().jsonPath()
								.get("content[0].procedureCodes[" + i + "].principalProcedureCodeDate"));
//							System.out.println("VALUEE DB- -- - - "+val[2]+"  - SecondaryPrincipalProcedureCode -- "+resp.getBody().jsonPath().get("content[0].procedureCodes["+i+"].SecondaryPrincipalProcedureCode"));
						Assert.assertEquals(val[2], resp.getBody().jsonPath()
								.get("content[0].procedureCodes[" + i + "].SecondaryPrincipalProcedureCode"));
					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "CONDITION_CODE") {
					String temp = resp.getBody().jsonPath().get("content[0].conditionCodes").toString();
					data = temp.split("conditionCode");
					for (int i = 0; i < data.length - 1; i++) {
						String val = set.getValue().toString();
//							System.out.println("VALUEE DB- -- - - "+val+"  - conditionCode -- "+resp.getBody().jsonPath().get("content[0].conditionCodes["+i+"].conditionCode"));
						Assert.assertEquals(val,
								resp.getBody().jsonPath().get("content[0].conditionCodes[" + i + "].conditionCode"));
					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}
				if (set.getKey() == "EXTERNAL_DIAG_INFO") {
					String temp = resp.getBody().jsonPath().get("content[0].eciCodes").toString();
					data = temp.split("eciAdmissionIndicator");
					for (int i = 0; i < data.length - 1; i++) {
						String[] val = null;
						if (value[i].contains(";"))
							val = value[i].split(";");

						if (val[0].equalsIgnoreCase("(null)"))
							val[0] = null;
						if (val[1].equalsIgnoreCase("(null)"))
							val[1] = null;

//							System.out.println("VALUEE DB- -- - - "+val[0]+"  - eciCode -- "+resp.getBody().jsonPath().get("content[0].eciCodes["+i+"].eciCode"));
						Assert.assertEquals(val[0],
								resp.getBody().jsonPath().get("content[0].eciCodes[" + i + "].eciCode"));
//							System.out.println("VALUEE DB- -- - - "+val[1]+"  - eciAdmissionIndicator -- "+resp.getBody().jsonPath().get("content[0].eciCodes["+i+"].eciAdmissionIndicator"));
						Assert.assertEquals(val[1],
								resp.getBody().jsonPath().get("content[0].eciCodes[" + i + "].eciAdmissionIndicator"));

					}
//						System.out.println("DB Validation passed for "+set.getKey());
				}

			} else {

				Boolean flag = false;
				try {
					flag = testdata.get(set.getKey()).equalsIgnoreCase("");
					if (flag)
						Assert.assertEquals(testdata.get(set.getKey()), "");
				} catch (Exception e) {
					try {
						Assert.assertEquals(null, testdata.get(set.getKey()));
					} catch (Exception e1) {
						Assert.assertEquals("null", testdata.get(set.getKey()));
					}
				}
			}
		}

	}

	public void verifyDataFromArray(String jsonpath, String actual_path, String expected) {
		List<Object> values = new ArrayList();
		HashMap<String, String> resp_values = new HashMap<String, String>();
		values = response.getBody().jsonPath().getList(jsonpath);
		for (Object row : values) {
			HashMap<String, String> resp_values1 = new HashMap<String, String>();
			Map<String, Object> temp = new HashMap<String, Object>();
			JSONObject resp_json = new JSONObject(row.toString().replaceAll("=", ":"));
			temp = resp_json.toMap();
			for (Object keys : temp.keySet()) {
				try {
					if (temp.get(keys).toString().contains("{")) {
						String a = temp.get(keys).toString();
						String[] split_values = a.split(",");

						for (String a1 : split_values) {
							String a2 = "";

							for (int i = 0; i < a1.length(); i++) {
								char c = a1.charAt(i);
								if (!(c == '}' || c == '{' || c == '[' || c == ']')) {
									a2 += c;

								}
							}

							for (int i1 = 0; i1 < a1.length(); i1++) {
								resp_values1.put(keys.toString() + "_" + a2.split("=")[0].trim(),
										a2.split("=")[1].trim());
							}
						}
					}

					else {
						resp_values1.put(keys.toString(), temp.get(keys).toString());

					}

				}

				catch (Exception e) {

				}
			}
			assert resp_values1.get(actual_path).equalsIgnoreCase(expected);

		}

	}

	public void CheckValuesinDB(String api, HashMap testdata) {
		Response resp = returnLatestResponse();
		Reporter.log("Response body::: " + response.asString());

		HashMap<String, String> actual_data = new HashMap<String, String>();
		ArrayList<String> key = new ArrayList<String>();
		ArrayList<String> ClaimKey = new ArrayList<String>();
		if (api.contains("HCPC")) {
			String resp_body = "";

			try {
				resp_body = resp.getBody().jsonPath().get("body").toString();
			} catch (Exception e) {
				resp_body = resp.getBody().jsonPath().get("details").toString();
			}
			resp_body = resp_body.replaceAll("[\\[|\\]|{|}]", "");
			String resp_values[] = resp_body.split(",");

			for (String values : resp_values) {

				if (values.contains("=")) {
					String temp_key = "";
					if (values.split("=")[0].contains("forcetoscd"))
						temp_key = "FORCE_TOS_CD";
					if (values.split("=")[0].contains("canceldate"))
						temp_key = "CANCEL_DATE";
					if (values.split("=")[0].contains("xrefhcpccd"))
						temp_key = "XREF_HCPC_CD";
					if (values.split("=")[0].contains("xreflagisucr"))
						temp_key = "XREFLAG_IS_UCR";
					if (values.split("=")[0].contains("description"))
						temp_key = "DESCRIPTION";
					if (values.split("=")[0].contains("effectivedate"))
						temp_key = "EFFECTIVE_DATE";
					if (values.split("=")[0].contains("hcpcCode"))
						temp_key = "HCPC_CODE";
					if (values.split("=")[0].contains("toothind"))
						temp_key = "TOOTH_IND";
					if (values.split("=")[0].contains("createdDate"))
						temp_key = "CREATED_DATE";
					if (values.split("=")[0].contains("updatedDate"))
						temp_key = "UPDATED_DATE";
					String value = "";
					if (values.contains("=")) {

						value = values.split("=")[1];
						if (value.contains("."))
							value = value.substring(0, value.indexOf("."));

					}
					actual_data.put(temp_key, value);
					key.add("HCPC_CODE");
					key.add("FORCE_TOS_CD");
					key.add("XREF_HCPC_CD");
					key.add("XREFLAG_IS_UCR");
					key.add("DESCRIPTION");
					key.add("TOOTH_IND");
					key.add("EFFECTIVE_DATE");
					key.add("CANCEL_DATE");
					key.add("CREATED_DATE");
					key.add("UPDATED_DATE");
				} else {
					actual_data.put("body", values);
					key.add("body");
				}
			}
			verifyFormattedDataFromDB(
					"select HCPC_CODE as HCPC_CODE, FORCE_TOS_CD as FORCE_TOS_CD, XREF_HCPC_CD as XREF_HCPC_CD,"
							+ " XREFLAG_IS_UCR as XREFLAG_IS_UCR,DESCRIPTION as DESCRIPTION , TOOTH_IND as TOOTH_IND, TO_CHAR(EFFECTIVE_DATE,'YYYY-MM-DD'"
							+ ") as EFFECTIVE_DATE, TO_CHAR(CANCEL_DATE ,'YYYY-MM-DD') as CANCEL_DATE, TO_CHAR(created_date,'YYYY-MM-DD\"T\"HH24:MI:SS') as created_date,TO_CHAR(updated_date,'YYYY-MM-DD\"T\"HH24:MI:SS') as updated_date from FUSI_MSTR.fepcs_hcpc_vw where HCPC_CODE = \'"
							+ testdata.get("codeValue") + "\'",
					key, actual_data, api);

		} else if (api.contains("Member OPL")) {
			String resp_body = "";
			String query_string = "";

			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

				String[] count = resp.getBody().asString().split("dependentStatusCodeDescription");

				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("SUBSCRIBER_ID", resp.getBody().jsonPath().get("content[" + i + "].contractID"));
					actual_data.put("MEMBER_ID", resp.getBody().jsonPath().get("content[" + i + "].memberID"));
					actual_data.put("OPL_RECORD_TYPE",
							resp.getBody().jsonPath().get("content[" + i + "].oplRecordType"));
					actual_data.put("FIRST_NAME", resp.getBody().jsonPath().get("content[" + i + "].firstName"));
					actual_data.put("MIDDLE_NAME", resp.getBody().jsonPath().get("content[" + i + "].middleName"));
					actual_data.put("LAST_NAME", resp.getBody().jsonPath().get("content[" + i + "].lastName"));
					actual_data.put("GENDER", resp.getBody().jsonPath().get("content[" + i + "].gender"));
					actual_data.put("STATUS_CODE", resp.getBody().jsonPath().get("content[" + i + "].statusCode"));
					actual_data.put("DOB", resp.getBody().jsonPath().get("content[" + i + "].dob"));
					actual_data.put("OPL_REASON_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].oplReasonCode"));
					actual_data.put("OPL_EFF_DATE",
							resp.getBody().jsonPath().get("content[" + i + "].oplEffectiveDate"));
					actual_data.put("OPL_TERM_DATE",
							resp.getBody().jsonPath().get("content[" + i + "].oplTerminationDate"));
					actual_data.put("DEP_STATUS_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].dependentStatusCode"));
					actual_data.put("DEP_COVER_REASON",
							resp.getBody().jsonPath().get("content[" + i + "].dependentCoverageReason"));
					actual_data.put("DEP_NUM", resp.getBody().jsonPath().get("content[" + i + "].dependentNumber"));
					actual_data.put("REL_TO_SUB",
							resp.getBody().jsonPath().get("content[" + i + "].relationToSubscriber"));
					actual_data.put("COVERAGE_LVL", resp.getBody().jsonPath().get("content[" + i + "].coverageLevel"));
					actual_data.put("OPL_MED_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplMedCode"));
					actual_data.put("OPL_HOSP_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplHospCode"));
					actual_data.put("OPL_MC_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplMcCode"));
					actual_data.put("OPL_DNTL_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplDentalCode"));
					actual_data.put("OPL_DRUG_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplDrugCode"));
					actual_data.put("OPL_VSN_CODE", resp.getBody().jsonPath().get("content[" + i + "].oplVsnCode"));
					actual_data.put("DIAG_SEQ",
							resp.getBody().jsonPath().get("content[" + i + "].diagnosisSequenceNumber"));
					actual_data.put("DIAG_CODE", resp.getBody().jsonPath().get("content[" + i + "].diagnosisCode"));
					actual_data.put("OPL_RECORD_TYPE_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].oplRecordTypeDescription"));
					actual_data.put("STATUS_CODE_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].statusCodeDescription"));
					actual_data.put("OPL_REASON_CODE_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].oplReasonCodeDescription"));
					actual_data.put("DEP_STATUS_CODE_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].dependentStatusCodeDescription"));
					actual_data.put("REL_TO_SUB_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].relationToSubscriberDescription"));
					actual_data.put("COVERAGE_LVL_DESC",
							resp.getBody().jsonPath().get("content[" + i + "].coverageLevelDescription"));
					actual_data.put("OTHER_CARRIER_ID",
							resp.getBody().jsonPath().get("content[" + i + "].otherCarrierId"));
					actual_data.put("OPL_RECORD_ID", resp.getBody().jsonPath().get("content[" + i + "].oplRecordId"));
					actual_data.put("OPL_EMPLOYER_NAME",
							resp.getBody().jsonPath().get("content[" + i + "].oplEmployerName"));
					actual_data.put("OPL_FIRST_NAME", resp.getBody().jsonPath().get("content[" + i + "].oplFirstName"));
					actual_data.put("OPL_LAST_NAME", resp.getBody().jsonPath().get("content[" + i + "].oplLastName"));
					actual_data.put("OPL_DOB", resp.getBody().jsonPath().get("content[" + i + "].oplDob"));
					actual_data.put("OPL_SEX", resp.getBody().jsonPath().get("content[" + i + "].oplGender"));
					actual_data.put("CARRIER_NAME", resp.getBody().jsonPath().get("content[" + i + "].carrierName"));
					actual_data.put("CARRIER_STREET_1",
							resp.getBody().jsonPath().get("content[" + i + "].carrierStreet1"));
					actual_data.put("OPL_UPDATED_DATE",
							resp.getBody().jsonPath().get("content[" + i + "].oplUpdatedDate"));
					actual_data.put("CARRIER_STREET_2",
							resp.getBody().jsonPath().get("content[" + i + "].carrierStreet2"));
					actual_data.put("CARRIER_CITY", resp.getBody().jsonPath().get("content[" + i + "].carrierCity"));
					actual_data.put("CARRIER_STATE", resp.getBody().jsonPath().get("content[" + i + "].carrierState"));
					actual_data.put("CARRIER_ZIPCODE",
							resp.getBody().jsonPath().get("content[" + i + "].carrierZipCode"));
					actual_data.put("CARRIER_PHONE_NBR",
							resp.getBody().jsonPath().get("content[" + i + "].carrierPhoneNumber"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					int j = i;
					++j;
					if (testdata.get("firstName") != null)
						query_string = query_string + " and first_name like \'%"
								+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "%\'";
					if (testdata.get("lastName") != null)
						query_string = query_string + " and last_name like \'%"
								+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "%\'";

					verifyFormattedDataFromDB(
							"select SUBSCRIBER_ID, FIRST_NAME, MIDDLE_NAME,GENDER,TO_CHAR(OPL_UPDATED_DATE, 'YYYY-MM-DD')as OPL_UPDATED_DATE, OPL_FIRST_NAME, OPL_RECORD_ID, OPL_EMPLOYER_NAME, OTHER_CARRIER_ID, LAST_NAME, TO_CHAR(DOB, 'YYYY-MM-DD') as DOB, OPL_RECORD_TYPE, STATUS_CODE, OPL_REASON_CODE,\r\n"
									+ "TO_CHAR(OPL_EFF_DATE, 'YYYY-MM-DD') as OPL_EFF_DATE, TO_CHAR(OPL_TERM_DATE, 'YYYY-MM-DD') as OPL_TERM_DATE, CARRIER_STREET_2, CARRIER_CITY, CARRIER_STATE, CARRIER_ZIPCODE, CARRIER_PHONE_NBR, DEP_STATUS_CODE, DEP_COVER_REASON,\r\n"
									+ "DEP_NUM, OPL_LAST_NAME, OPL_DOB, OPL_SEX, CARRIER_NAME, CARRIER_STREET_1, REL_TO_SUB, COVERAGE_LVL, DEP_STATUS_CODE_DESC, COVERAGE_LVL_DESC, OPL_REASON_CODE_DESC, OPL_MED_CODE, STATUS_CODE_DESC, REL_TO_SUB_DESC, OPL_RECORD_TYPE_DESC, OPL_HOSP_CODE, OPL_MC_CODE, OPL_DNTL_CODE, OPL_DRUG_CODE, OPL_VSN_CODE, DIAG_SEQ, DIAG_CODE,\r\n"
									+ "MEMBER_ID from FUSI_MSTR.FEPCS_MEMBER_OPL_API_VW where subscriber_id =\'"
									+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "\'"
									+ query_string + " fetch first " + j + "rows only",
							key, actual_data, api);

				}
			} catch (Exception e) {
				int j = 0;
				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);
				verifyFormattedDataFromDB(
						"select SUBSCRIBER_ID, FIRST_NAME, MIDDLE_NAME, OPL_FIRST_NAME, OPL_RECORD_ID, OPL_EMPLOYER_NAME, OTHER_CARRIER_ID, LAST_NAME, TO_CHAR(DOB, 'YYYY-MM-DD') as DOB, OPL_RECORD_TYPE, STATUS_CODE, OPL_REASON_CODE,\r\n"
								+ "TO_CHAR(OPL_EFF_DATE, 'YYYY-MM-DD') as OPL_EFF_DATE, TO_CHAR(OPL_TERM_DATE, 'YYYY-MM-DD') as OPL_TERM_DATE, CARRIER_STREET_2, CARRIER_CITY, CARRIER_STATE, CARRIER_ZIPCODE, CARRIER_PHONE_NBR, DEP_STATUS_CODE, DEP_COVER_REASON,\r\n"
								+ "DEP_NUM, OPL_LAST_NAME, OPL_DOB, OPL_SEX, CARRIER_NAME, CARRIER_STREET_1, REL_TO_SUB, COVERAGE_LVL, DEP_STATUS_CODE_DESC, COVERAGE_LVL_DESC, OPL_REASON_CODE_DESC, OPL_MED_CODE, STATUS_CODE_DESC, REL_TO_SUB_DESC, OPL_RECORD_TYPE_DESC, OPL_HOSP_CODE, OPL_MC_CODE, OPL_DNTL_CODE, OPL_DRUG_CODE, OPL_VSN_CODE, DIAG_SEQ, DIAG_CODE,\r\n"
								+ "MEMBER_ID from FUSI_MSTR.FEPCS_MEMBER_OPL_API_VW where subscriber_id =\'"
								+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "\'" + query_string
								+ " fetch first " + j + "rows only",
						key, actual_data, api);
			}

		} else if (api.contains("Claim Search")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
//				System.out.println("Resp : " + resp_body);

			} catch (Exception e) {
//				System.out.println("API  -- -- --"+resp.getBody().asString());
				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);

			}
			String[] count = resp.getBody().asString().split("claimNumber");

			for (int i = 0; i < count.length - 1; i++) {

				actual_data.put("PLAN_TYPE", resp.getBody().jsonPath().get("content[" + i + "].planType"));
				actual_data.put("CLAIM_NBR", resp.getBody().jsonPath().get("content[" + i + "].claimNumber"));
				actual_data.put("LOC_CODE", resp.getBody().jsonPath().get("content[" + i + "].claimStatus"));
				actual_data.put("STMT_FROM_DATE", resp.getBody().jsonPath().get("content[" + i + "].serviceFromDate"));
				actual_data.put("STMT_TO_DATE", resp.getBody().jsonPath().get("content[" + i + "].serviceToDate"));
				actual_data.put("SUBSCRIBER_ID", resp.getBody().jsonPath().get("content[" + i + "].contractID"));
				actual_data.put("DISPOSITION", resp.getBody().jsonPath().get("content[" + i + "].dispositionCode"));
				actual_data.put("TOTAL_CHARGES", resp.getBody().jsonPath().get("content[" + i + "].totalChargeAmount"));
				actual_data.put("PROVIDER_ID", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
				actual_data.put("PROVIDER_NAME", resp.getBody().jsonPath().get("content[" + i + "].providerName"));
				actual_data.put("DOB", resp.getBody().jsonPath().get("content[" + i + "].dob"));
				actual_data.put("STATE_ID", resp.getBody().jsonPath().get("content[" + i + "].state"));
				actual_data.put("NPI_ID", resp.getBody().jsonPath().get("content[" + i + "].npi"));
				actual_data.put("TAX_ID", resp.getBody().jsonPath().get("content[" + i + "].taxId"));
				actual_data.put("AMT_PAID", resp.getBody().jsonPath().get("content[" + i + "].amountPaid"));
				actual_data.put("PATIENT_MIDDLE_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientMiddleName"));
				actual_data.put("PATIENT_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientFirstName"));
				actual_data.put("PATIENT_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientLastName"));
				actual_data.put("PAY", resp.getBody().jsonPath().get("content[" + i + "].pay"));
				actual_data.put("ENROLL_STATUS", resp.getBody().jsonPath().get("content[" + i + "].enrollmentCode"));
				actual_data.put("PAID_DATE", resp.getBody().jsonPath().get("content[" + i + "].paidDate"));
				actual_data.put("DOC_CTRL_NBR", resp.getBody().jsonPath().get("content[" + i + "].docCtrlNbr"));
				actual_data.put("CLAIM_SOURCE", resp.getBody().jsonPath().get("content[" + i + "].claimSource"));
				actual_data.put("SRC_SYS_CD", resp.getBody().jsonPath().get("content[" + i + "].claimFeed"));

				Set s1 = actual_data.keySet();
				key.addAll(s1);
//				System.out.println("------------------   key "+key.toString());
//				System.out.println("\n dataa actual  : "+actual_data);
			}

			String query_string = "";

			if (testdata.get("claimNumber")!=null&&testdata.get("claimNumber").toString().isEmpty()==false)
				query_string = query_string + "CLAIM_NBR = \'"
						+ testdata.get("claimNumber").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("claimStatus")!=null && testdata.get("claimStatus").toString().isEmpty()==false)
				query_string = query_string + " and LOC_CODE = '"
						+ testdata.get("claimStatus").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("dispositionCode")!=null&&testdata.get("dispositionCode").toString().isEmpty()==false)
				query_string = query_string + " and DISPOSITION = '" + testdata.get("dispositionCode") + "\'";
			if (testdata.get("state")!=null&&testdata.get("state").toString().isEmpty()==false)
				query_string = query_string + " and STATE_ID = '"
						+ testdata.get("state").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("contractID")!=null&&testdata.get("contractID").toString().isEmpty()==false)
				query_string = query_string + " and SUBSCRIBER_ID = '"
						+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("patientFirstName")!= null && testdata.get("patientFirstName").toString().isEmpty()!=true)
				query_string = query_string + " and PATIENT_FIRST_NAME = '"
						+ testdata.get("patientFirstName").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("patientLastName") != null && testdata.get("patientLastName").toString().isEmpty()!=true)
				query_string = query_string + " and PATIENT_LAST_NAME = '"
						+ testdata.get("patientLastName").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("patientMiddleName")!=null&&testdata.get("patientMiddleName") .toString().isEmpty()!=true)
				query_string = query_string + " and PATIENT_MIDDLE_NAME = '"
						+ testdata.get("patientMiddleName").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("providerId")!=null&&testdata.get("providerId").toString().isEmpty()!=true)
				query_string = query_string + " and PROVIDER_ID = '" + testdata.get("providerId") + "\'";
			if (testdata.get("npi") != null && testdata.get("npi").toString().isEmpty()!=true)
				query_string = query_string + " and NPI_ID = '" + testdata.get("npi") + "\'";
			if (testdata.get("serviceFromDate") != null && (testdata.get("serviceToDate") != null)) {
				String serviceFromDate = (String) testdata.get("serviceFromDate");
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Date serviceFromDate_formatted = null;
				String ans = "";
				try {
					serviceFromDate_formatted = sdf.parse(serviceFromDate);
					sdf.applyPattern("dd-MMM-yy");
					ans = sdf.format(serviceFromDate_formatted);

				} catch (ParseException e) {
					// TODO Auto-generated catch block
					System.out.println("Error for ServiceFromDate");
				}
				String serviceToDate = (String) testdata.get("serviceToDate");
				sdf = new SimpleDateFormat("yyyy-MM-dd");
				Date serviceToDate_formatted = null;
				ans = "";
				try {
					serviceToDate_formatted = sdf.parse(serviceToDate);
					sdf.applyPattern("dd-MMM-yy");
					ans = sdf.format(serviceToDate_formatted);

				} catch (ParseException e) {
					// TODO Auto-generated catch block
					System.out.println("Error for serviceToDate");
				}
				query_string = query_string + "and (STMT_FROM_DATE <= TO_DATE('" + serviceFromDate
						+ "','YYYY/MM/DD') AND STMT_TO_DATE >= TO_DATE('" + serviceToDate + "','YYYY/MM/DD')"
						+ "OR STMT_FROM_DATE <= TO_DATE('" + serviceToDate
						+ "','YYYY/MM/DD') AND STMT_TO_DATE >= TO_DATE('" + serviceToDate + "','YYYY/MM/DD')"
						+ "OR STMT_FROM_DATE  <= TO_DATE('" + serviceFromDate
						+ "','YYYY/MM/DD') AND STMT_TO_DATE >= TO_DATE('" + serviceFromDate + "','YYYY/MM/DD'))";
			}
			if (testdata.get("taxId")!=null&&testdata.get("taxId").toString().isEmpty()!=true)
				query_string = query_string + " and TAX_ID = '" + testdata.get("taxId") + "\'";
			if (testdata.get("totalChargeAmount")!=null&&testdata.get("totalChargeAmount").toString().isEmpty()!=true)
				query_string = query_string + " and TOTAL_CHARGES = '" + testdata.get("totalChargeAmount") + "\'";
			if (testdata.get("planType")!=null&&testdata.get("planType").toString().isEmpty()!=true)
				query_string = query_string + " and PLAN_TYPE = '"
						+ testdata.get("planType").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("denialCodes")!=null&&testdata.get("denialCodes").toString().isEmpty()==false) {

				String denialcodes = (String) testdata.get("denialCodes");
				String ans = "(";

				if (denialcodes.contains(",")) {
					String temp[] = denialcodes.split(",");

					for (String code : temp)
						ans += "denial_code LIKE ('%" + code + "%') OR ";

					ans = ans.substring(0, ans.length() - 3);

				}

				else {
					ans += "denial_code LIKE ('%" + denialcodes.toUpperCase(Locale.ROOT).toString() + "%')";
				}

				ans += ")";

				query_string = query_string + "AND " + ans;

			}
			if (testdata.get("diagnosisCodes") != null) {

				String diagnosisCodes = (String) testdata.get("diagnosisCodes");
				String ans = "(";

				if (diagnosisCodes.contains(",")) {
					String temp[] = diagnosisCodes.split(",");

					for (String code : temp)
						ans += "ICD_CODE LIKE ('%" + code + "%') OR ";

					ans = ans.substring(0, ans.length() - 3);

				}

				else
					ans += "ICD_CODE LIKE ('%" + diagnosisCodes.toUpperCase(Locale.ROOT).toString() + "%')";

				ans += ")";

				query_string = query_string + "AND " + ans;

			}

			if (testdata.get("procedureCodes") != null) {
				String procedurecodes = (String) testdata.get("procedureCodes");
				String ans = "(";

				if (procedurecodes.contains(",")) {
					String temp[] = procedurecodes.split(",");

					for (String code : temp)
						ans += "HCPC_CODE LIKE ('%" + code + "%') OR ";

					ans = ans.substring(0, ans.length() - 3);

				}

				else

					ans += "HCPC_CODE LIKE ('%" + procedurecodes.toUpperCase(Locale.ROOT).toString() + "%')";

				ans += ")";

				query_string = query_string + "AND " + ans;
			}

			if (testdata.get("revenueCodes") != null) {
				String revcode = (String) testdata.get("revenueCodes");
				String ans = "(";

				if (revcode.contains(",")) {
					String temp[] = revcode.split(",");

					for (String code : temp)
						ans += "REV_CODE LIKE ('%" + code + "%') OR ";

					ans = ans.substring(0, ans.length() - 3);

				}

				else

					ans += "REV_CODE LIKE ('%" + revcode.toUpperCase(Locale.ROOT).toString() + "%')";

				ans += ")";

				query_string = query_string + "AND " + ans;

			}

			if (query_string.startsWith(" and"))
				query_string = query_string.substring(4);
//			System.out.println("QUERY : " + query_string);
			verifyFormattedDataFromDB(
					"select TO_CHAR(STMT_FROM_DATE, 'YYYY-MM-DD') as STMT_FROM_DATE,PLAN_TYPE,TO_CHAR(PAID_DATE, 'YYYY-MM-DD') as PAID_DATE,CLAIM_NBR,PATIENT_FIRST_NAME,"
							+ "LOC_CODE, TO_CHAR(STMT_TO_DATE, 'YYYY-MM-DD') as STMT_TO_DATE,SUBSCRIBER_ID,DISPOSITION,TOTAL_CHARGES,PROVIDER_ID,PATIENT_MIDDLE_NAME,PATIENT_FIRST_NAME,"
							+ "PATIENT_LAST_NAME,ENROLL_STATUS,PAY,PROVIDER_NAME,STATE_ID,NPI_ID,TAX_ID,AMT_PAID,TO_CHAR(DOB, 'YYYY-MM-DD') as DOB,DOC_CTRL_NBR,CLAIM_SOURCE,SRC_SYS_CD from FUSI_MSTR.FEPCS_FUSION_CLAIM_SEARCH_VW\r\n"
							+ "WHERE " + query_string + " ORDER BY CLAIM_NBR, STMT_FROM_DATE ASC",
					key, actual_data, api);
		}else if (api.contains("Claim Details")) {
			String resp_body = "";
			String resp_body_claim_Details="";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
//					System.out.println("Resp : " + resp_body);

			} catch (Exception e) {
//					System.out.println("API  -- -- --"+resp.getBody().asString());
				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);

			}
			String[] count = resp.getBody().asString().split("providerId");

			for (int i = 0; i < count.length - 1; i++) {

				actual_data.put("PATIENT_ACCOUNT_NUMBER",
						resp.getBody().jsonPath().get("content[" + i + "].patientAccountnumber"));
				actual_data.put("CLAIM_SOURCE", resp.getBody().jsonPath().get("content[" + i + "].claimSource"));
				actual_data.put("ATTACHMENT_INDICATOR",
						resp.getBody().jsonPath().get("content[" + i + "].attachmentIndicator"));
				actual_data.put("STMT_FROM_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].statementFromDate"));
				actual_data.put("STMT_TO_DATE", resp.getBody().jsonPath().get("content[" + i + "].statementToDate"));
				actual_data.put("DISPOSITION", resp.getBody().jsonPath().get("content[" + i + "].dispositionCode"));
				actual_data.put("TOTAL_CHARGE_AMT",
						resp.getBody().jsonPath().get("content[" + i + "].totalChargeAmount"));
				actual_data.put("PROCESS_DATE", resp.getBody().jsonPath().get("content[" + i + "].processDate"));
				actual_data.put("RECEIVE_DATE", resp.getBody().jsonPath().get("content[" + i + "].receiveDate"));
				actual_data.put("PATIENT_DOB", resp.getBody().jsonPath().get("content[" + i + "].patientDob"));
				actual_data.put("PATIENT_GENDER", resp.getBody().jsonPath().get("content[" + i + "].patientGender"));
				actual_data.put("PROVIDER_ID", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
				actual_data.put("TAX_ID", resp.getBody().jsonPath().get("content[" + i + "].taxId"));
				actual_data.put("BILL_TYPE", resp.getBody().jsonPath().get("content[" + i + "].typeOfBill"));
				actual_data.put("PATIENT_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientFirstName"));
				actual_data.put("PATIENT_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientLastName"));
				actual_data.put("PATIENT_ADMIT_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].patientAdmitDate"));
				actual_data.put("ACCIDENT_AUTO",
						resp.getBody().jsonPath().get("content[" + i + "].autoAccident"));
				actual_data.put("ACCIDENT_JOB",
						resp.getBody().jsonPath().get("content[" + i + "].employment"));
				actual_data.put("ACCIDENT_OTHER",
						resp.getBody().jsonPath().get("content[" + i + "].otherAccident"));
				actual_data.put("ACCIDENT_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].accidentDate"));
				String pd = null;
				if (resp.getBody().jsonPath().get("content[0].principalDiagnosisCode") != null) {
					pd = resp.getBody().jsonPath().get("content[0].principalDiagnosisCode").toString();
					pd = pd.replaceAll("\\[", "").replaceAll("\\]", "");
					pd = pd.replace(" ", "");
				}
				actual_data.put("PRINCIPAL_DIAGNOSIS_CODE", pd);
				String pp = null;
				if (resp.getBody().jsonPath().get("content[0].principalProcedureCode") != null) {
					pp = resp.getBody().jsonPath().get("content[0].principalProcedureCode").toString();
					pp = pp.replaceAll("\\[", "").replaceAll("\\]", "");
					pp = pp.replace(" ", "");
				}
				actual_data.put("PRINCIPAL_PROCEDURE_CODE", pp);
				actual_data.put("ADMISSION_HOUR", resp.getBody().jsonPath().get("content[" + i + "].admissionHour"));
				String vc = null;
				if (resp.getBody().jsonPath().get("content[0].valueCode") != null) {
					vc = resp.getBody().jsonPath().get("content[0].valueCode").toString();
					vc = vc.replaceAll("\\[", "").replaceAll("\\]", "");
					vc = vc.replace(" ", "");
				}
				actual_data.put("VALUE_CODE", vc);
				String vca = null;
				if (resp.getBody().jsonPath().get("content[0].valueCodeAmount") != null) {
					vca = resp.getBody().jsonPath().get("content[0].valueCodeAmount").toString();
					vca = vca.replaceAll("\\[", "").replaceAll("\\]", "");
					vca = vca.replace(" ", "");
				}
				actual_data.put("VALUE_CODE_AMOUNT", vca);
				actual_data.put("CLAIM_STATUS", resp.getBody().jsonPath().get("content[" + i + "].claimStatus"));
				actual_data.put("ICD_INDICATOR", resp.getBody().jsonPath().get("content[" + i + "].icdIndicator"));
				actual_data.put("CLAIM_KEY", resp.getBody().jsonPath().get("content[" + i + "].icdIndicator"));
				actual_data.put("plan_type", resp.getBody().jsonPath().get("content[" + i + "].planType"));
				actual_data.put("claim_nbr", resp.getBody().jsonPath().get("content[" + i + "].claimNumber"));
				
				Set s1 = actual_data.keySet();
				key.addAll(s1);
			}

			StringBuilder queryBuilder = new StringBuilder("SELECT * FROM FUSI_MSTR.FEPCS_CLAIM_DETAIL_API_FN (");

			String subscriberId = testdata.get("contractID") != null ? "'" + testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "'" : "NULL"; //mandatory field
			String stateId = testdata.get("state") != null ? "'" + testdata.get("state").toString().toUpperCase(Locale.ROOT) + "'" : "NULL"; 		//mandatory field

			String serviceFromDate = "NULL";
			if (testdata.get("serviceFromDate") != null) {
			    try {
			        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
			        Date date = inputFormat.parse((String) testdata.get("serviceFromDate"));
			        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy/MM/dd");
			        serviceFromDate = "TO_DATE('" + outputFormat.format(date) + "', 'YYYY/MM/DD')";
			    } catch (ParseException e) {
			        System.out.println("Error for ServiceFromDate");
			    }
			}
			String serviceToDate = "NULL";
			if (testdata.get("serviceToDate") != null) {
			    try {
			        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
			        Date date = inputFormat.parse((String) testdata.get("serviceToDate"));
			        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy/MM/dd");
			        serviceToDate = "TO_DATE('" + outputFormat.format(date) + "', 'YYYY/MM/DD')";
			    } catch (ParseException e) {
			        System.out.println("Error for ServiceToDate");
			    }
			}

			String patientFirstName = testdata.get("patientFirstName") != null ? "'" + testdata.get("patientFirstName").toString().toUpperCase(Locale.ROOT) + "'" : "NULL"; //Mandatory fields
			String claimNumber = testdata.get("claimNumber") != null ? "'" + testdata.get("claimNumber").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String claimSource = testdata.get("claimSource") != null ? "'" + testdata.get("claimSource").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String locaionCode = "NULL";
			
			String claimStatus = testdata.get("claimStatus") != null ? "'" + testdata.get("claimStatus").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String denialCodes = testdata.get("denialCodes") != null ? "'" + testdata.get("denialCodes").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String diagnosisCodes = testdata.get("diagnosisCodes") != null ? "'" + testdata.get("diagnosisCodes").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";

			String dispositionCode = testdata.get("dispositionCode") != null ? "'" + testdata.get("dispositionCode").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String npi = testdata.get("npi") != null ? "'" + testdata.get("npi").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String planType = testdata.get("planType") != null ? "'" + testdata.get("planType").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String procedureCodes = testdata.get("procedureCodes") != null ? "'" + testdata.get("procedureCodes").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String providerId = testdata.get("providerId") != null ? "'" + testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String revenueCodes = testdata.get("revenueCodes") != null ? "'" + testdata.get("revenueCodes").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String taxId = testdata.get("taxId") != null ? "'" + testdata.get("taxId").toString().toUpperCase(Locale.ROOT) + "'" : "NULL";
			String totalChargeAmount = testdata.get("totalChargeAmount") != null ? "'" + testdata.get("totalChargeAmount").toString() + "'" : "NULL";


			queryBuilder.append("");

			queryBuilder.append(String.join(", ", subscriberId, // SUBSCRIBER_ID
					stateId, // STATE_ID
					serviceFromDate, // STMT_FROM_DATE
					serviceToDate, // STMT_TO_DATE
					patientFirstName, // PATIENT_FIRST_NAME
					claimNumber, // CLAIM_NBR
					claimSource, // CLAIM_SOURCE
					locaionCode,
					claimStatus, // CLAIM_STATUS
					denialCodes, // DENIAL_CODE
					diagnosisCodes, // ICD_CODE
					dispositionCode, // DISPOSITION
					npi, // NPI_ID
					planType, // PLAN_TYPE
					procedureCodes, // HCPC_CODE
					providerId, // PROVIDER_ID
					revenueCodes, // REV_CODE
					taxId, // TAX_ID
					totalChargeAmount, // TOTAL_CHARGE_AMT
					"1", 
					"4" +")"
			));
			String createdQuery = queryBuilder.toString();

			verifyFormattedDataFromDB(createdQuery,key, actual_data, api);
			
			
			String claim_key = actual_data.get("claim_key");
			
			actual_data.remove("claim_key");

			List<Map<String, Object>> contentList = resp.getBody().jsonPath().getList("content");

			if (contentList != null && !contentList.isEmpty()) {
			    // Get the first item in 'content'
			    Map<String, Object> firstContent = contentList.get(0);

			    // Safely extract 'claimLineInfo' from the first content item
			    List<Map<String, Object>> claimLineInfo = (List<Map<String, Object>>) firstContent.get("claimLineInfo");

			    if (claimLineInfo != null && !claimLineInfo.isEmpty()) {
			        // Now it's safe to loop through claimLineInfo
			        for (int i = 0; i < claimLineInfo.size(); i++) {
			            Map<String, Object> line = claimLineInfo.get(i);
			            HashMap<String, String> lineData = new HashMap<>();
			            ArrayList<String> lineKey = new ArrayList<>();

			            lineData.put("HCPC_CODE", getFirstValue(line.get("procedureCode")));
			            lineData.put("MODIFIER", getString(line.get("modifier")));
			            lineData.put("PROCEDURE_BEGIN_DATE", normalizeDate(line.get("procedureBeginDate")));
			            lineData.put("PROCEDURE_END_DATE", normalizeDate(line.get("procedureEndDate")));
			            lineData.put("PLACE_OF_SERVICE", getString(line.get("placeOfService")));
			            lineData.put("SERVICE_UNIT", getString(line.get("serviceUnits")));
			            lineData.put("LINE_CHARGE", getString(line.get("lineCharge")));
			            lineData.put("TOOTH_NUMBER", getString(line.get("toothNumber")));
			            lineData.put("TOOTH_SURFACE", getString(line.get("toothSurface")));
			            lineData.put("MEDICARE_PRIMARY_INDICATOR", getString(line.get("medicarePrimaryIndicator")));
			            lineData.put("OTHER_INSURANCE_ALLOWED_AMT", getString(line.get("otherInsuranceAllowedAmount")));
			            lineData.put("OTHER_INSURANCE_PAID_AMT", getString(line.get("otherInsurancePaidAmount")));
			            lineData.put("MEDICARE_ASSIGNMENT_INDICATOR", getString(line.get("medicareAssignmentIndicator")));
			            lineData.put("MEDICARE_ALLOWED_AMT", getString(line.get("medicareAllowedAmount")));
			            lineData.put("MEDICARE_PAID_AMT", getString(line.get("medicarePaidAmount")));
			            lineData.put("DONOR_RCPT_IND", getString(line.get("donorRecipientIndicator")));
			            lineData.put("MEDICARE_DEDUCTABLE_AMT", getString(line.get("medicareDeductibleAmount")));
			            lineData.put("OTHER_INSURANCE_DEDUCTABLE_AMT", getString(line.get("otherInsuranceDeductible")));
			            lineData.put("ATTACHMENT_INDICATOR", getString(line.get("attachmentIndicator")));
			            lineData.put("ClAIM_FILING_INDICATOR", getString(line.get("claimFilingIndicator")));
			            lineData.put("DIAG_POINTER", getString(line.get("diagnosisPointer")));
			            lineData.put("ICD_CODE", getFirstValue(line.get("diagnosisCodes")));
			            lineData.put("REVENUE_CODE", getFirstValue(line.get("revenueCode")));
			            lineData.put("NDC_CODE", getString(line.get("ndc")));
			            lineData.put("DENIAL_CODE", getFirstValue(line.get("denialCodes")));

			            lineKey.addAll(lineData.keySet());

			            if (claim_key != null) {
			                verifyFormattedDataFromDB(createdQuery, lineKey, lineData, api);
			            }
			        }
			    } else {
			        System.out.println("No claimLineInfo found in the response.");
			    }
			} else {
			    System.out.println("No content found in the response.");
			}

		} else if (api.contains("APCCode")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
				String[] count = resp.getBody().asString().split("claimNbr");
				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("LINE_NBR", resp.getBody().jsonPath().get("content[" + i + "].lineNbr"));
					actual_data.put("CLAIM_NBR", resp.getBody().jsonPath().get("content[" + i + "].claimNbr"));
					actual_data.put("APC_CODE", resp.getBody().jsonPath().get("content[" + i + "].apcCode"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";
					if (testdata.get("stateCode") != null)
						query_string = query_string + " state_id=\'"
								+ testdata.get("stateCode").toString().toUpperCase(Locale.ROOT) + "\' and";
					if (testdata.get("lineNbr") != null)
						query_string = query_string + " line_nbr=\'"
								+ testdata.get("lineNbr").toString().toUpperCase(Locale.ROOT) + "\' and";
					if (testdata.get("subscriberId") != null)
						query_string = query_string + " subscriber_id=\'"
								+ testdata.get("subscriberId").toString().toUpperCase(Locale.ROOT) + "\' and";
					if (testdata.get("claimNbr") != null)
						query_string = query_string + " CLAIM_NBR=\'"
								+ testdata.get("claimNbr").toString().toUpperCase(Locale.ROOT) + "\' ";

					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"select claim_nbr,state_id,subscriber_id,line_nbr,APC_CODE\r\n"
									+ "FROM FUSI_MSTR.FEPCS_CLAIM_APC_OVERRIDE_CD_VW\r\n"
									+ "WHERE " + query_string + " order by line_nbr asc fetch first " + j
									+ " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {
				String query_string = "";
				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);
				if (testdata.get("stateCode") != null)
					query_string = query_string + " state_id=\'"
							+ testdata.get("stateCode").toString().toUpperCase(Locale.ROOT) + "\' and";
				if (testdata.get("lineNbr") != null)
					query_string = query_string + " line_nbr=\'"
							+ testdata.get("lineNbr").toString().toUpperCase(Locale.ROOT) + "\' and";
				if (testdata.get("subscriberId") != null)
					query_string = query_string + " subscriber_id=\'"
							+ testdata.get("subscriberId").toString().toUpperCase(Locale.ROOT) + "\' and";
				if (testdata.get("claimNbr") != null)
					query_string = query_string + " CLAIM_NBR=\'"
							+ testdata.get("claimNbr").toString().toUpperCase(Locale.ROOT) + "\' ";

				verifyFormattedDataFromDB(
						"select claim_nbr,state_id,subscriber_id,line_nbr,APC_CODE\r\n"
								+ "from fusi_mstr.FEPCS_CLAIM_APC_OVERRIDE_CD_VW\r\n"
								+ "WHERE " + query_string + " order by line_nbr asc",
						key, actual_data, api);
			}
		} else if (api.contains("NiteCrewLetter")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

				String[] count = resp.getBody().asString().split("nightCrewletterkey");
				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("NIGHTCREWLETTERKEY",
							resp.getBody().jsonPath().get("content[" + i + "].nightCrewletterkey"));
					String temp = "";
					temp = resp.getBody().jsonPath().get("content[" + i + "].dateCreated").toString();
					if (temp.length() > 0) {
						temp = temp.substring(0, temp.indexOf("."));
					}
					actual_data.put("DATECREATED", temp);
					actual_data.put("STATECODE", resp.getBody().jsonPath().get("content[" + i + "].stateCode"));
					actual_data.put("CLAIMNBR", resp.getBody().jsonPath().get("content[" + i + "].claimNbr"));
					actual_data.put("MEMBERNBR", resp.getBody().jsonPath().get("content[" + i + "].memberNbr"));
					actual_data.put("LETTERFILE", resp.getBody().jsonPath().get("content[" + i + "].letterFile"));
					actual_data.put("LETTERID", resp.getBody().jsonPath().get("content[" + i + "].letterId"));
					actual_data.put("SEQNBR", resp.getBody().jsonPath().get("content[" + i + "].seqNbr"));
					actual_data.put("NAME", resp.getBody().jsonPath().get("content[" + i + "].name"));
					actual_data.put("ADDR1", resp.getBody().jsonPath().get("content[" + i + "].addr1"));
					actual_data.put("CITY", resp.getBody().jsonPath().get("content[" + i + "].city"));
					actual_data.put("STATE", resp.getBody().jsonPath().get("content[" + i + "].state"));
					actual_data.put("ZIP", resp.getBody().jsonPath().get("content[" + i + "].zip"));
					actual_data.put("DATEOFSERVICE", resp.getBody().jsonPath().get("content[" + i + "].dateofService"));
					actual_data.put("PATIENTNAME", resp.getBody().jsonPath().get("content[" + i + "].patientName"));
					actual_data.put("DMEEQUIPMENT", resp.getBody().jsonPath().get("content[" + i + "].dmEquipment"));
					actual_data.put("DMERENTALDATE", resp.getBody().jsonPath().get("content[" + i + "].dmerentalDate"));
					actual_data.put("CREATEDBY", resp.getBody().jsonPath().get("content[" + i + "].createdBy"));
					actual_data.put("PRINTCLAIM", resp.getBody().jsonPath().get("content[" + i + "].printClaim"));
					actual_data.put("DATEPRINTED", resp.getBody().jsonPath().get("content[" + i + "].datePrinted"));
					actual_data.put("ANNOTATIONPOSTED",
							resp.getBody().jsonPath().get("content[" + i + "].annotationPosted"));
					actual_data.put("IMAGECREATED", resp.getBody().jsonPath().get("content[" + i + "].imageCreated"));
					actual_data.put("SENTTO", resp.getBody().jsonPath().get("content[" + i + "].sentTo"));
					actual_data.put("HIPAA_AUDITED", resp.getBody().jsonPath().get("content[" + i + "].hipaaAudited"));
					actual_data.put("AUDITEDBY", resp.getBody().jsonPath().get("content[" + i + "].auditedBy"));
					actual_data.put("AUDITEDDATE", resp.getBody().jsonPath().get("content[" + i + "].auditedDate"));
					actual_data.put("CLAIMAMOUNT", resp.getBody().jsonPath().get("content[" + i + "].claimAmount"));
					actual_data.put("PATIENTDOB", resp.getBody().jsonPath().get("content[" + i + "].patientDob"));
					actual_data.put("PROVIDERNAME", resp.getBody().jsonPath().get("content[" + i + "].providerName"));
					actual_data.put("RECEIPTDATE", resp.getBody().jsonPath().get("content[" + i + "].receiptDate"));
					actual_data.put("PATIENTACCT", resp.getBody().jsonPath().get("content[" + i + "].patientAcct"));
					actual_data.put("ADDR2", resp.getBody().jsonPath().get("content[" + i + "].addr2"));
					actual_data.put("LETTERCOMMENTS",
							resp.getBody().jsonPath().get("content[" + i + "].letterComments"));
					actual_data.put("PARENTLETTERKEY",
							resp.getBody().jsonPath().get("content[" + i + "].parentLetterkey"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";

					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"select NIGHTCREWLETTERKEY,TO_CHAR(DATECREATED , 'YYYY-MM-DD\"T\"HH24:MI:SS') as DATECREATED,STATECODE,CLAIMNBR,MEMBERNBR,LETTERFILE,LETTERID,SEQNBR,NAME,ADDR1,CITY,\r\n"
									+ "STATE,ZIP,TO_CHAR(DATEOFSERVICE , 'YYYY-MM-DD') as DATEOFSERVICE,PATIENTNAME,DMEEQUIPMENT,TO_CHAR(DMERENTALDATE , 'YYYY-MM-DD') as DMERENTALDATE,\r\n"
									+ "CREATEDBY,PRINTCLAIM,TO_CHAR(DATEPRINTED , 'YYYY-MM-DD') as DATEPRINTED,ANNOTATIONPOSTED,TO_CHAR(IMAGECREATED , 'YYYY-MM-DD') as IMAGECREATED,\r\n"
									+ "SENTTO,HIPAA_AUDITED,AUDITEDBY,TO_CHAR(AUDITEDDATE , 'YYYY-MM-DD') as AUDITEDDATE,CLAIMAMOUNT,TO_CHAR(PATIENTDOB , 'YYYY-MM-DD') as PATIENTDOB,\r\n"
									+ "PROVIDERNAME,TO_CHAR(RECEIPTDATE , 'YYYY-MM-DD') as RECEIPTDATE,PATIENTACCT,ADDR2,LETTERCOMMENTS,PARENTLETTERKEY from LGCY_MSTR.clm005_night_crew_letters \r\n"
									+ "Where CLAIMNBR='" + testdata.get("claimNbr").toString().toUpperCase(Locale.ROOT)
									+ "' order by nightcrewletterkey asc fetch first " + j + " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {
				String query_string = "";
				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);

				verifyFormattedDataFromDB(
						"select NIGHTCREWLETTERKEY,TO_CHAR(DATECREATED , 'YYYY-MM-DD\\\"T\\\"HH24:MI:SS') as DATECREATED,STATECODE,CLAIMNBR,MEMBERNBR,LETTERFILE,LETTERID,SEQNBR,NAME,ADDR1,CITY,\r\n"
								+ "STATE,ZIP,TO_CHAR(DATEOFSERVICE , 'YYYY-MM-DD') as DATEOFSERVICE,PATIENTNAME,DMEEQUIPMENT,TO_CHAR(DMERENTALDATE , 'YYYY-MM-DD') as DMERENTALDATE,\r\n"
								+ "CREATEDBY,PRINTCLAIM,TO_CHAR(DATEPRINTED , 'YYYY-MM-DD') as DATEPRINTED,ANNOTATIONPOSTED,TO_CHAR(IMAGECREATED , 'YYYY-MM-DD') as IMAGECREATED,\r\n"
								+ "SENTTO,HIPAA_AUDITED,AUDITEDBY,TO_CHAR(AUDITEDDATE , 'YYYY-MM-DD') as AUDITEDDATE,CLAIMAMOUNT,TO_CHAR(PATIENTDOB , 'YYYY-MM-DD') as PATIENTDOB,\r\n"
								+ "PROVIDERNAME,TO_CHAR(RECEIPTDATE , 'YYYY-MM-DD') as RECEIPTDATE,PATIENTACCT,ADDR2,LETTERCOMMENTS,PARENTLETTERKEY from LGCY_MSTR.clm005_night_crew_letters \r\n"
								+ "Where CLAIMNBR='" + testdata.get("claimNbr").toString().toUpperCase(Locale.ROOT)
								+ "' order by nightcrewletterkey asc",
						key, actual_data, api);
			}
		} else if (api.contains("ClaimOverRide")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
				String[] count = resp.getBody().asString().split("lineNbr");
				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("DENIAL_CODE", resp.getBody().jsonPath().get("content[" + i + "].overrideCode"));
					actual_data.put("line_nbr", resp.getBody().jsonPath().get("content[" + i + "].lineNbr"));
					actual_data.put("adj_seq", resp.getBody().jsonPath().get("content[" + i + "].adjSeq"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";
					if (testdata.get("adjSeq") != null && testdata.get("adjSeq").toString().length() > 0)
						query_string = query_string + " adj_seq=\'" + testdata.get("adjSeq") + "\' and";
					if (testdata.get("stateCode") != null)
						query_string = query_string + " state_id=\'"
								+ testdata.get("stateCode").toString().toUpperCase() + "\' and";
					if (testdata.get("dispositionCode") != null
							&& testdata.get("dispositionCode").toString().length() > 0)
						query_string = query_string + " disposition=\'" + testdata.get("dispositionCode") + "\' and";
					if (testdata.get("subscriberId") != null)
						query_string = query_string + " subscriber_id=\'"
								+ testdata.get("subscriberId").toString().toUpperCase() + "\' and";
					if (testdata.get("claimNbr") != null)
						query_string = query_string + " CLAIM_NBR=\'"
								+ testdata.get("claimNbr").toString().toUpperCase() + "\' ";

					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"select adj_seq,claim_nbr,disposition, denial_code, state_id,subscriber_id,line_nbr FROM fusi_mstr.FEPCS_CLAIM_APC_OVERRIDE_CD_VW\r\n"+ "WHERE " + query_string + " fetch first " + j + " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {
				String query_string = "";
				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);
				if (testdata.get("adjSeq") != null)
					query_string = query_string + " adj_seq=\'" + testdata.get("adjSeq") + "\' and";
				if (testdata.get("stateCode") != null)
					query_string = query_string + " state_id=\'" + testdata.get("stateCode").toString().toUpperCase()
							+ "\' and";
				if (testdata.get("dispositionCode") != null)
					query_string = query_string + " disposition=\'" + testdata.get("dispositionCode") + "\' and";
				if (testdata.get("subscriberId") != null)
					query_string = query_string + " subscriber_id=\'"
							+ testdata.get("subscriberId").toString().toUpperCase() + "\' and";
				if (testdata.get("claimNbr") != null)
					query_string = query_string + " CLAIM_NBR=\'" + testdata.get("claimNbr").toString().toUpperCase()
							+ "\' ";

				verifyFormattedDataFromDB(
						"select adj_seq,claim_nbr,disposition, denial_code, state_id,subscriber_id,line_nbr FROM fusi_mstr.FEPCS_CLAIM_APC_OVERRIDE_CD_VW\r\n"
								+ "WHERE " + query_string + " ",
						key, actual_data, api);
			}
		} else if (api.contains("ClaimXten Details")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

			} catch (Exception e) {
				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);

			}
			String[] count = resp.getBody().asString().split("providerId");

			for (int i = 0; i < count.length - 1; i++) {

				actual_data.put("PATIENT_ACCOUNT_NUMBER",
						resp.getBody().jsonPath().get("content[" + i + "].patientAccountnumber"));
				actual_data.put("CLAIM_SOURCE", resp.getBody().jsonPath().get("content[" + i + "].claimSource"));
				actual_data.put("ATTACHMENT_INDICATOR",
						resp.getBody().jsonPath().get("content[" + i + "].attachmentIndicator"));
				actual_data.put("DISPOSITION", resp.getBody().jsonPath().get("content[" + i + "].dispositionCode"));
				actual_data.put("STMT_FROM_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].statementFromDate"));
				actual_data.put("STMT_TO_DATE", resp.getBody().jsonPath().get("content[" + i + "].statementToDate"));
				actual_data.put("PROCESS_DATE", resp.getBody().jsonPath().get("content[" + i + "].processDate"));
				actual_data.put("RECEIPT_DATE", resp.getBody().jsonPath().get("content[" + i + "].receiveDate"));
				actual_data.put("PATIENT_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientFirstName"));
				actual_data.put("PATIENT_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].patientLastName"));
				actual_data.put("PATIENT_DOB", resp.getBody().jsonPath().get("content[" + i + "].patientDob"));
				actual_data.put("GENDER", resp.getBody().jsonPath().get("content[" + i + "].patientGender"));
				actual_data.put("PROVIDER_ID", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
				actual_data.put("BILL_TYPE", resp.getBody().jsonPath().get("content[" + i + "].typeOfBill"));
				actual_data.put("PATIENT_ADMIT_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].patientAdmitDate"));
				actual_data.put("ICD_INDICATOR", resp.getBody().jsonPath().get("content[" + i + "].icdIndicator"));
				actual_data.put("ADMISSION_HOUR", resp.getBody().jsonPath().get("content[" + i + "].admissionHour"));
				actual_data.put("CLAIM_STATUS", resp.getBody().jsonPath().get("content[" + i + "].claimStatus"));
				actual_data.put("LOC_CODE", resp.getBody().jsonPath().get("content[" + i + "].locationCodes"));
				actual_data.put("TOTAL_CHARGE_AMT",
						resp.getBody().jsonPath().get("content[" + i + "].totalChargeAmount"));
				actual_data.put("PLAN_TYPE", resp.getBody().jsonPath().get("content[" + i + "].planType"));
				actual_data.put("CLAIM_NBR", resp.getBody().jsonPath().get("content[" + i + "].claimNumber"));
				actual_data.put("COB_TYPE", resp.getBody().jsonPath().get("content[" + i + "].cobTypeCode"));
				actual_data.put("PPS_CODE", resp.getBody().jsonPath().get("content[" + i + "].ppsCode"));
				actual_data.put("PPS_TYPE", resp.getBody().jsonPath().get("content[" + i + "].ppsCodeType"));
				actual_data.put("BILLING_PROV_NPI_ID",
						resp.getBody().jsonPath().get("content[" + i + "].billingProviderNPI"));
				actual_data.put("REFERRING_PHYS_ID",
						resp.getBody().jsonPath().get("content[" + i + "].referringProvider"));
				actual_data.put("BILLING_PROVIDER_ID",
						resp.getBody().jsonPath().get("content[" + i + "].billingProviderId"));
				actual_data.put("BILLING_PROV_TAX_ID",
						resp.getBody().jsonPath().get("content[" + i + "].billingProviderTaxID"));
				actual_data.put("BILLING_PROV_STATE",
						resp.getBody().jsonPath().get("content[" + i + "].billingProviderState"));
				actual_data.put("TAX_ID", resp.getBody().jsonPath().get("content[" + i + "].providerTaxId"));
				actual_data.put("NPI_ID", resp.getBody().jsonPath().get("content[" + i + "].providerNpi"));
				actual_data.put("PROVIDER_STATE_ID", resp.getBody().jsonPath().get("content[" + i + "].providerState"));
				actual_data.put("MEMBER_ID", resp.getBody().jsonPath().get("content[" + i + "].memberID"));
				actual_data.put("MEMBER_PRODUCT",
						resp.getBody().jsonPath().get("content[" + i + "].memberPolicyNumber"));
				actual_data.put("PROVIDER_CONTROL_NUMBER",
						resp.getBody().jsonPath().get("content[" + i + "].providerControl"));
				actual_data.put("SPS_FLAG", resp.getBody().jsonPath().get("content[" + i + "].spsFlag"));
				actual_data.put("PROV_NETWORK", resp.getBody().jsonPath().get("content[" + i + "].providerNetwork"));
				actual_data.put("ADMISSION_DIAG",
						resp.getBody().jsonPath().get("content[" + i + "].admittingDiagnosisCode"));
				actual_data.put("ADMISSION_POA",
						resp.getBody().jsonPath().get("content[" + i + "].admittingDiagnosisSecondaryCode"));
				actual_data.put("PRINCIPAL_DIAG_CODE",
						resp.getBody().jsonPath().get("content[" + i + "].principalDiagnosisSecondaryCode"));
				actual_data.put("PRINCIPAL_CAUSE_POA",
						resp.getBody().jsonPath().get("content[" + i + "].principalDiagnosisPOA"));
				
				
				actual_data.put("LINE_NBR",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].lineNumber"));
				String hc = null;

				if (resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureCode") != null) {
					hc = resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureCode").toString();
					hc = hc.replaceAll("\\[", "").replaceAll("\\]", "");
					hc = hc.replace(" ", "");
				}
				actual_data.put("HCPC_CODE", hc);
				actual_data.put("PROCEDURE_BEGIN_DATE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureBeginDate"));
				actual_data.put("PROCEDURE_END_DATE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureEndDate"));
				actual_data.put("PLACE_OF_SERVICE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].placeOfService"));
				actual_data.put("SERVICE_UNIT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].serviceUnits"));
				actual_data.put("LINE_CHARGE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].lineCharge"));
				actual_data.put("TOOTH_NUMBER",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].toothNumber"));
				actual_data.put("TOOTH_SURFACE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].toothSurface"));
				actual_data.put("MEDICARE_PRIMARY_INDICATOR",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].medicarePrimaryIndicator"));
				actual_data.put("OTHER_INSURANCE_ALLOWED_AMT", resp.getBody().jsonPath()
						.get("content[0].claimLineInfo[" + i + "].otherInsuranceAllowedAmount"));
				actual_data.put("OTHER_INSURANCE_PAID_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].otherInsurancePaidAmount"));
				actual_data.put("MEDICARE_ASSIGNMENT_INDICATOR", resp.getBody().jsonPath()
						.get("content[0].claimLineInfo[" + i + "].medicareAssignmentIndicator"));
				actual_data.put("MEDICARE_ALLOWED_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].medicareAllowedAmount"));
				actual_data.put("MEDICARE_PAID_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].medicarePaidAmount"));
				actual_data.put("DONOR_RCPT_IND",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].donorRecipientIndicator"));
				actual_data.put("MEDICARE_DEDUCTABLE_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].medicareDeductibleAmount"));
				actual_data.put("OTHER_INSURANCE_DEDUCTABLE_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].otherInsuranceDeductible"));
				actual_data.put("ATTACHMENT_INDICATOR",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].attachmentIndicator"));
				actual_data.put("DIAG_POINTER",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].diagnosisPointer"));
				String ic = null;
				if (resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].diagnosisCodes") != null) {
					ic = resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].diagnosisCodes").toString();
					ic = ic.replaceAll("\\[", "").replaceAll("\\]", "");
					ic = ic.replace(" ", "");
				}
				actual_data.put("ICD_CODE", ic);
				String rc = null;
				if (resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].revenueCode") != null) {
					rc = resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].revenueCode").toString();
					rc = rc.replaceAll("\\[", "").replaceAll("\\]", "");
					rc = rc.replace(" ", "");
				}
				actual_data.put("REVENUE_CODE", rc);
				actual_data.put("NDC_CODE", resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].ndc"));
				String dc = null;
				if (resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].denialCodes") != null) {
					dc = resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].denialCodes").toString();
					dc = dc.replaceAll("\\[", "").replaceAll("\\]", "");
					dc = dc.replace(" ", "");
				}
//				actual_data.put("DENIAL_CODE", dc);
				actual_data.put("CXT_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].cxtAdjustmentCode"));
				String pm = null;
				if (resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureModifiers") != null) {
					pm = resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].procedureModifiers")
							.toString();
					pm = pm.replaceAll("\\[", "").replaceAll("\\]", "");
					pm = pm.replace(" ", "");
				}
				actual_data.put("MODIFIER", pm);
				actual_data.put("AMB_TRANSPORT_DIST",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].ambTransportDist"));
				actual_data.put("TYPE_OF_SERVICE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].typeOfService"));
				actual_data.put("PRIOR_AUTH_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].priorAuthCode"));
				actual_data.put("PROF_PROV_NETWORK",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].providerNetwork"));
				Set s1 = actual_data.keySet();
				key.add("claim_key");
				key.addAll(s1);
			}
			String query_string = "";
			if (testdata.get("contractID") != null && testdata.get("contractID").toString().isEmpty()!=true)
				query_string = query_string + "i_subscriber_id  => '"
						+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("patientFirstName") != null && testdata.get("patientFirstName").toString().isEmpty()!=true)
				query_string = query_string + " ,i_patient_first_name =>\'"
						+ testdata.get("patientFirstName").toString().toUpperCase(Locale.ROOT) + "\'";
			if (testdata.get("patientDob") != null && testdata.get("patientDob").toString().isEmpty()!=true) {
				String patientDob = (String) testdata.get("patientDob");

				query_string = query_string + ",i_patient_dob  => \'" + patientDob+"\'";
			}
			String fromDate = null;
			String toDate = null;
			if (testdata.get("serviceFromDate") != null && testdata.get("serviceFromDate").toString().isEmpty()!=true) {
				String serviceFromDate = (String) testdata.get("serviceFromDate");
				query_string = query_string + ",i_stmt_from_date=>'" + testdata.get("serviceFromDate") + "'";

			}
			if (testdata.get("serviceToDate") != null && testdata.get("serviceFromDate").toString().isEmpty()!=true) {
				String serviceToDate = (String) testdata.get("serviceToDate");
				query_string = query_string + ",i_stmt_to_date =>'" + testdata.get("serviceToDate")+"\'";
			} 
				
			if(testdata.get("serviceToDate")==null) {
				query_string = query_string + ",i_stmt_to_date => NULL";
			}
			
			if (testdata.get("planType") != null && testdata.get("planType").toString().isEmpty()!=true)
				query_string = query_string + ",i_plan_type => '"
						+ testdata.get("planType").toString().toUpperCase(Locale.ROOT) + "\'";
			else
				query_string = query_string + ",i_plan_type => NULL";
			if (testdata.get("claimStatus") != null && testdata.get("claimStatus").toString().isEmpty()!=true)
				query_string = query_string + ",i_claim_status_list => '"
						+ testdata.get("claimStatus").toString().toUpperCase(Locale.ROOT) + "\'";
			query_string = query_string + ",i_cxt_code_excl_list=>NULL";
			if (query_string.startsWith(" and"))
				query_string = query_string.substring(4);
			query_string = query_string+",i_row_start=>1" + ", i_row_end=> 19";
			verifyFormattedDataFromDB(
					"Select * \r\n"
					+ "    FROM   TABLE\r\n"
					+ "          (FUSI_MSTR.PKG_CLAIMSXTEN_API.FUNC_CLAIMSXTEN_HDR_API\r\n"
					+ "           ("+query_string+")) ",
					key, actual_data, api);

		} else if (api.contains("ClaimAjustment API")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

			} catch (Exception e) {
				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);

			}
			String[] count = resp.getBody().asString().split("billType");

			for (int i = 0; i < count.length - 1; i++) {

				actual_data.put("CLAIM_NBR", resp.getBody().jsonPath().get("content[" + i + "].claimNumber"));
				actual_data.put("HOSP_ADMIT_DATE", resp.getBody().jsonPath().get("content[" + i + "].admissionDate"));
				actual_data.put("ADMIT_SRC_20CODE",
						resp.getBody().jsonPath().get("content[" + i + "].admissionSourceCode"));
				actual_data.put("ADMIT_TYPE_19CODE",
						resp.getBody().jsonPath().get("content[" + i + "].admissionTypeCode"));
				actual_data.put("ATTACH_IND", resp.getBody().jsonPath().get("content[" + i + "].attachmentIndicator"));
				actual_data.put("ACCIDENT_STATE",
						resp.getBody().jsonPath().get("content[" + i + "].autoAccidentStateCode"));
				actual_data.put("BILL_TYPE", resp.getBody().jsonPath().get("content[" + i + "].billType"));
				actual_data.put("SOURCE_FORM", resp.getBody().jsonPath().get("content[" + i + "].claimForm"));
				actual_data.put("CLAIM_TYPE", resp.getBody().jsonPath().get("content[" + i + "].claimFormType"));
				actual_data.put("DENIAL_CODE", resp.getBody().jsonPath().get("content[" + i + "].denyCode"));
				actual_data.put("ICD_IND", resp.getBody().jsonPath().get("content[" + i + "].diagnosisType"));
				actual_data.put("ICD_IND", resp.getBody().jsonPath().get("content[" + i + "].icdType"));
				actual_data.put("DOC_CTRL_NBR",
						resp.getBody().jsonPath().get("content[" + i + "].documentControlIdentifier"));
				actual_data.put("ACCIDENT_AUTO", resp.getBody().jsonPath().get("content[" + i + "].isAutoAccident"));
				actual_data.put("ACCIDENT_JOB", resp.getBody().jsonPath().get("content[" + i + "].isEmployment"));
				actual_data.put("ACCIDENT_OTHER", resp.getBody().jsonPath().get("content[" + i + "].isOtherAccident"));
				actual_data.put("MCHK_FLAG", resp.getBody().jsonPath().get("content[" + i + "].manualCheck"));
				actual_data.put("PAT_ACCT_NUM",
						resp.getBody().jsonPath().get("content[" + i + "].medicalRecordNumber"));
				actual_data.put("STATUS_CODE", resp.getBody().jsonPath().get("content[" + i + "].patientStatusCode"));
				actual_data.put("PAY_DIRECTION", resp.getBody().jsonPath().get("content[" + i + "].paymentDirection"));

				actual_data.put("PAY_SUB_FLAG", resp.getBody().jsonPath().get("content[" + i + "].paySubIndicator"));
//				actual_data.put("SIGNATURE_FLAG", resp.getBody().jsonPath().get("content[" + i + "].providerOrSupplierSignatureIndicator"));
				actual_data.put("RECEIPT_DATE", resp.getBody().jsonPath().get("content[" + i + "].receivedDate"));
				actual_data.put("STMT_FROM_DATE", resp.getBody().jsonPath().get("content[" + i + "].serviceFromDate"));
				actual_data.put("STMT_TO_DATE", resp.getBody().jsonPath().get("content[" + i + "].serviceToDate"));
				actual_data.put("SPEC_PAYEE_FLAG",
						resp.getBody().jsonPath().get("content[" + i + "].specialPayeeIndicator"));
				actual_data.put("TOTAL_CHARGE_AMT",
						resp.getBody().jsonPath().get("content[" + i + "].totalClaimChargeAmount"));
				actual_data.put("AMT_PAID", resp.getBody().jsonPath().get("content[" + i + "].totalClaimPaidAmount"));

				actual_data.put("TOOTH_STATUS_LIST", resp.getBody().jsonPath().get("content[" + i + "].toothNumber"));
				actual_data.put("LOC_CODE", resp.getBody().jsonPath().get("content[" + i + "].locationCode"));
				actual_data.put("PREAUTH_ID",
						resp.getBody().jsonPath().get("content[" + i + "].priorAuthorizationNumber"));
				actual_data.put("ADJ_TYPE", resp.getBody().jsonPath().get("content[" + i + "].adjustmentType"));
				Set s1 = actual_data.keySet();
				key.add("claim_key");
				key.addAll(s1);
			}

			String query_string = "";

			if (testdata.get("claimNumber") != null)
				query_string = query_string + " and CLAIM_NBR = '"
						+ testdata.get("claimNumber").toString().toUpperCase(Locale.ROOT) + "\'";

			if (query_string.startsWith(" and"))
				query_string = query_string.substring(4);
			verifyFormattedDataFromDB(
					"SELECT claim_key,CLAIM_NBR,TO_CHAR(HOSP_ADMIT_DATE , 'YYYY-MM-DD') as HOSP_ADMIT_DATE,ADMIT_SRC_20CODE,ADMIT_TYPE_19CODE,TO_CHAR(STMT_FROM_DATE , 'YYYY-MM-DD') as STMT_FROM_DATE,TO_CHAR(STMT_TO_DATE , 'YYYY-MM-DD') as STMT_TO_DATE,\r\n"
							+ "TO_CHAR(RECEIPT_DATE , 'YYYY-MM-DD') as RECEIPT_DATE,ATTACH_IND,ACCIDENT_STATE,\r\n"
							+ "BILL_TYPE,SOURCE_FORM,CLAIM_TYPE,DENIAL_CODE,ICD_IND,DOC_CTRL_NBR,ACCIDENT_AUTO,ACCIDENT_JOB,ACCIDENT_OTHER,MCHK_FLAG,PAT_ACCT_NUM,STATUS_CODE,PAY_DIRECTION,PAY_SUB_FLAG,\r\n"
							+ "SPEC_PAYEE_FLAG,TOTAL_CHARGE_AMT,AMT_PAID,TOOTH_STATUS_LIST,LOC_CODE,PREAUTH_ID,ADJ_TYPE from FUSI_MSTR.FEPCS_CLAIM_ADJSTMNT_VW \r\n"
							+ "WHERE  " + query_string + "ORDER BY CLAIM_NBR ASC",
					key, actual_data, api);

			count = resp.getBody().asString().split("lineHcpcCode");
			actual_data = new HashMap<String, String>();
			key = new ArrayList<String>();
			Set s1 = actual_data.keySet();
			// String claim_key = actual_data.get("claim_key");

for (int i = 0; i < count.length - 1; i++) {

				
				actual_data.put("LINE_NBR",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].lineNumber"));
				actual_data.put("APC_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].claimApcOceEdit"));
				actual_data.put("CHARGE_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].chargeAmount"));
				actual_data.put("HCPC_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].hcpcCode"));
//				actual_data.put("SVC_UNITS_CODE",
//						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].professionalServiceUnitCode"));
				actual_data.put("SVC_ADJ_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].cxtAdjustmentCode"));
				actual_data.put("DRG_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].drgCode"));
				actual_data.put("CPT_QUAL",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].lineHcpcCode"));
				actual_data.put("DONOR_RCPT_IND",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].donorRecipient"));
				actual_data.put("ERROR_RSN", resp.getBody().jsonPath()
						.get("content[0].claimLineInfo[" + i + "].errorCode"));
				actual_data.put("ITEM_CONTROL",
						resp.getBody().jsonPath().get("content[0].claimLineInfo[" + i + "].lineItemControlNumber"));
				actual_data.put("MAN_PRICE_AMT", resp.getBody().jsonPath()
						.get("content[0].claimLineInfo[" + i + "].manualPriceDollarAmount"));
				actual_data.put("NDC_CODE",
						resp.getBody().jsonPath().get("content[0].claimLineInfo["+i+"].ndc.normalizedNDCPackageCode"));
				actual_data.put("NDC_QUAL",
						resp.getBody().jsonPath().get("content[0].claimLineInfo["+i+"].ndc.unit"));
				actual_data.put("COVRD_AMT",
						resp.getBody().jsonPath().get("content[0].claimLineInfo["+i+"].paymentLineLevel.coveredCharge"));
				actual_data.put("ACCUM_IND",
						resp.getBody().jsonPath().get("content[0].claimLineInfo["+i+"].paymentLineLevel.accumulatorIndicator"));
//				
				s1 = actual_data.keySet();
				key.addAll(s1);
				String claim_key_query = "SELECT CLAIM_KEY FROM FUSI_MSTR.FEPCS_CLAIM_ADJSTMNT_VW where CLAIM_NBR= '"
						+ testdata.get("claimNumber").toString().toUpperCase(Locale.ROOT) + "\'";
				
				ClaimKey.add("CLAIM_KEY");
				String claim_key = fetchClaimKey(claim_key_query, ClaimKey, api);
				String query_string1="";
//				
				query_string1 = query_string1 + claim_key.toUpperCase(Locale.ROOT);
				int j = i + 1;
				
					verifyFormattedDataFromDB(
							"SELECT LINE_NBR,APC_CODE,CHARGE_AMT,HCPC_CODE, \r\n"
									+ "SVC_UNITS_CODE,SVC_ADJ_CODE,DRG_CODE,CPT_QUAL,DONOR_RCPT_IND,ERROR_RSN,ITEM_CONTROL,MAN_PRICE_AMT,\r\n"
									+ "NDC_CODE,NDC_QUAL,COVRD_AMT,ACCUM_IND,AMT_PAID FROM FUSI_MSTR.FEPCS_CLAIM_LINE_ADJSTMNT_VW WHERE claim_key = \'"
											+ query_string1 + "\' ORDER BY LINE_NBR ASC fetch first "
											+ j + " rows only",
							key, actual_data, api);

			}
		} else if (api.contains("Cross Reference"))

		{
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

				int npi_count = resp.getBody().asString().split("details").length;
				--npi_count;

				String[] count = resp.getBody().asString().split("xRefKey");

				int total_count = count.length - 1;
				int query_count = 0, j = 0;

				for (int a = 0; a < npi_count; a++) {

					int max = resp.getBody().jsonPath().get("content.details[" + a + "]").toString()
							.split("xRefKey").length;
					--max;

					for (int i = 0; i < max; i++) {
						++query_count;

						actual_data.put("STATE_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].state[" + i + "]"));
						actual_data.put("NPI_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].npiID[" + i + "]"));
						actual_data.put("PROVIDER_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].legacyID[" + i + "]"));
						actual_data.put("TAX_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].taxID[" + i + "]"));
						actual_data.put("SEQ_NBR",
								resp.getBody().jsonPath().get("content.details[" + a + "].seqNo[" + i + "]"));
						actual_data.put("NPI_TYPE",
								resp.getBody().jsonPath().get("content.details[" + a + "].npiType[" + i + "]"));
						actual_data.put("CLAIM_TYPE",
								resp.getBody().jsonPath().get("content.details[" + a + "].claimType[" + i + "]"));
						actual_data.put("FIRST_NAME",
								resp.getBody().jsonPath().get("content.details[" + a + "].firstName[" + i + "]"));
						actual_data.put("LAST_NAME",
								resp.getBody().jsonPath().get("content.details[" + a + "].lastName[" + i + "]"));
						actual_data.put("PROVIDER_NAME",
								resp.getBody().jsonPath().get("content.details[" + a + "].providerName[" + i + "]"));
						actual_data.put("TAXONOMY_CODE",
								resp.getBody().jsonPath().get("content.details[" + a + "].taxonomy[" + i + "]"));
						actual_data.put("PLACE_OF_TREATMENT",
								resp.getBody().jsonPath().get("content.details[" + a + "].pot[" + i + "]"));
						actual_data.put("PLACE_OF_TREATMENT_NOT",
								resp.getBody().jsonPath().get("content.details[" + a + "].potNot[" + i + "]"));
						actual_data.put("MODIFIER_CODE",
								resp.getBody().jsonPath().get("content.details[" + a + "].mod[" + i + "]"));
						actual_data.put("MODIFIER_CODE_NOT",
								resp.getBody().jsonPath().get("content.details[" + a + "].modNot[" + i + "]"));
						actual_data.put("TYPE_OF_BILL",
								resp.getBody().jsonPath().get("content.details[" + a + "].tob[" + i + "]"));
						actual_data.put("SUBFLAG",
								resp.getBody().jsonPath().get("content.details[" + a + "].allowIdSub[" + i + "]"));
						actual_data.put("ADDRESS_LINE_1",
								resp.getBody().jsonPath().get("content.details[" + a + "].addressLine1[" + i + "]"));
						actual_data.put("ADDRESS_LINE_2",
								resp.getBody().jsonPath().get("content.details[" + a + "].addressLine2[" + i + "]"));
						actual_data.put("ADDRESS_LINE_3",
								resp.getBody().jsonPath().get("content.details[" + a + "].addressLine3[" + i + "]"));
						actual_data.put("CITY",
								resp.getBody().jsonPath().get("content.details[" + a + "].city[" + i + "]"));
						actual_data.put("ZIP_CODE",
								resp.getBody().jsonPath().get("content.details[" + a + "].zipCode[" + i + "]"));
						actual_data.put("EFFECTIVE_DATE",
								resp.getBody().jsonPath().get("content.details[" + a + "].effectiveDate[" + i + "]"));
						actual_data.put("CANCEL_DATE",
								resp.getBody().jsonPath().get("content.details[" + a + "].cancelDate[" + i + "]"));
						actual_data.put("STATUS_CODE",
								resp.getBody().jsonPath().get("content.details[" + a + "].status[" + i + "]"));
						actual_data.put("SYSTEM_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].system[" + i + "]"));
						actual_data.put("NOTES",
								resp.getBody().jsonPath().get("content.details[" + a + "].notes[" + i + "]"));
						actual_data.put("SYSTEM_CREATED_BY",
								resp.getBody().jsonPath().get("content.details[" + a + "].createdById[" + i + "]"));
						actual_data.put("SYSTEM_UPDATED_BY",
								resp.getBody().jsonPath().get("content.details[" + a + "].updatedById[" + i + "]"));
						String temp = "";
						temp = resp.getBody().jsonPath().get("content.details[" + a + "].createdDateTime[" + i + "]")
								.toString();
						if (temp.length() > 0) {
							temp = temp.substring(0, temp.indexOf("."));
						}
						actual_data.put("SYSTEM_CREATED_DATE", temp);
						temp = resp.getBody().jsonPath().get("content.details[" + a + "].updatedDateTime[" + i + "]")
								.toString();
						if (temp.length() > 0) {
							temp = temp.substring(0, temp.indexOf("."));
						}
						actual_data.put("SYSTEM_UPDATED_DATE", temp);

						actual_data.put("PROV_NPI_XREF_KEY",
								resp.getBody().jsonPath().get("content.details[" + a + "].xRefKey[" + i + "]"));
						actual_data.put("PROVIDER_ID",
								resp.getBody().jsonPath().get("content.details[" + a + "].providerId[" + i + "]"));
						actual_data.put("SPS_FLAG",
								resp.getBody().jsonPath().get("content.details[" + a + "].spsFlag[" + i + "]"));

						Set s1 = actual_data.keySet();
						key.addAll(s1);

						String query_string = "";

						if (testdata.get("legacyID") != null && testdata.get("legacyID").toString().isEmpty()!=true)
							query_string = query_string + " and PROVIDER_ID = '"
									+ testdata.get("legacyID").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("providerId") != null && testdata.get("providerId").toString().isEmpty()!=true)
							query_string = query_string + " and PROVIDER_ID = '"
									+ testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("taxID") != null && testdata.get("taxID").toString().isEmpty()!=true)
							query_string = query_string + " and TAX_ID = '" + testdata.get("taxID") + "\'";
						if (testdata.get("status") != null && testdata.get("status").toString().isEmpty()!=true)
							query_string = query_string + " and STATUS_CODE = '"
									+ testdata.get("status").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("npiType") != null && testdata.get("npiType").toString().isEmpty()!=true)
							query_string = query_string + " and NPI_TYPE = '"
									+ testdata.get("npiType").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("firstName") != null && testdata.get("firstName").toString().isEmpty()!=true)
							query_string = query_string + " and FIRST_NAME = '"
									+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("lastName") != null && testdata.get("lastName").toString().isEmpty()!=true)
							query_string = query_string + " and LAST_NAME = '"
									+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("claimType") != null && testdata.get("claimType").toString().isEmpty()!=true)
							query_string = query_string + " and CLAIM_TYPE = '"
									+ testdata.get("claimType").toString().toUpperCase(Locale.ROOT) + "\'";
						if (testdata.get("effectiveDate") != null && testdata.get("effectiveDate").toString().isEmpty()!=true)
							query_string = query_string + " and EFFECTIVE_DATE = TO_DATE (\'"
									+ testdata.get("effectiveDate") + "\',\'YYYY/MM/DD\')";
						if (testdata.get("cancelDate") != null && testdata.get("cancelDate").toString().isEmpty()!=true)
							query_string = query_string + " and CANCEL_DATE = TO_DATE (\'" + testdata.get("cancelDate")
									+ "\',\'YYYY/MM/DD\')";
//			if (testdata.get("npiID") != null)
//				query_string = query_string + " and NPI_ID = '" + testdata.get("npiID") + "\'";
						if (testdata.get("npiIDs") != null) {
							String npi = testdata.get("npiIDs").toString();

							npi = npi.replaceAll(",", "\',\'");
							query_string = query_string + " and NPI_ID in (\'" + npi + "\')";
						}

						verifyFormattedDataFromDB(
								"select PROVIDER_ID,PROV_NPI_XREF_KEY,SPS_FLAG,PROVIDER_NAME,TAX_ID,NPI_ID,NPI_TYPE,CLAIM_TYPE,STATE_ID,SEQ_NBR,TAXONOMY_CODE,TYPE_OF_BILL,ADDRESS_LINE_1,ADDRESS_LINE_2,ADDRESS_LINE_3,CITY,CLAIM_TYPE,\r\n"
										+ "ZIP_CODE,TO_CHAR(EFFECTIVE_DATE, 'YYYY-MM-DD') as EFFECTIVE_DATE,TO_CHAR(CANCEL_DATE, 'YYYY-MM-DD') as CANCEL_DATE,\r\n"
										+ "PLACE_OF_TREATMENT,PLACE_OF_TREATMENT_NOT,MODIFIER_CODE,MODIFIER_CODE_NOT,LAST_NAME,FIRST_NAME,STATUS_CODE,SUBFLAG,NOTES,SYSTEM_ID,SYSTEM_CREATED_BY,\r\n"
										+ "SYSTEM_UPDATED_BY,TO_CHAR(SYSTEM_UPDATED_DATE , 'YYYY-MM-DD\"T\"HH24:MI:SS') as SYSTEM_UPDATED_DATE FROM FUSI_MSTR_API.FEPCS_PROV_NPI_XREF_VW where state_id =\'"
										+ testdata.get("state").toString().toUpperCase(Locale.ROOT) + "\'"
										+ query_string + "ORDER BY STATUS_CODE,PROV_NPI_XREF_KEY ASC FETCH FIRST "
										+ query_count + " ROWS ONLY",
								key, actual_data, api);

					}
				}

			} catch (Exception e) {

				resp_body = resp.getBody().jsonPath().get("message").toString();
				actual_data.put("message", resp_body);
				Set s1 = actual_data.keySet();
				key.addAll(s1);
				String query_string = "";

				if (testdata.get("legacyID") != null)
					query_string = query_string + " and PROVIDER_ID = '"
							+ testdata.get("legacyID").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("providerId") != null)
					query_string = query_string + " and PROVIDER_ID = '"
							+ testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("taxID") != null)
					query_string = query_string + " and TAX_ID = '" + testdata.get("taxID") + "\'";
				if (testdata.get("status") != null)
					query_string = query_string + " and STATUS_CODE = '"
							+ testdata.get("status").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("npiType") != null)
					query_string = query_string + " and NPI_TYPE = '"
							+ testdata.get("npiType").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("firstName") != null)
					query_string = query_string + " and FIRST_NAME = '"
							+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("lastName") != null)
					query_string = query_string + " and LAST_NAME = '"
							+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("claimType") != null)
					query_string = query_string + " and CLAIM_TYPE = '"
							+ testdata.get("claimType").toString().toUpperCase(Locale.ROOT) + "\'";
				if (testdata.get("effectiveDate") != null)
					query_string = query_string + " and EFFECTIVE_DATE = TO_DATE (\'" + testdata.get("effectiveDate")
							+ "\',\'YYYY/MM/DD\')";
				if (testdata.get("cancelDate") != null)
					query_string = query_string + " and CANCEL_DATE = TO_DATE (\'" + testdata.get("cancelDate")
							+ "\',\'YYYY/MM/DD\')";
//				if (testdata.get("npiID") != null)
//					query_string = query_string + " and NPI_ID = '" + testdata.get("npiID") + "\'";
				if (testdata.get("npiIDs") != null) {
					String npi = testdata.get("npiIDs").toString();

					npi = npi.replaceAll(",", "\',\'");
					query_string = query_string + " and NPI_ID in (\'" + npi + "\')";
				}

				verifyFormattedDataFromDB(
						"select PROVIDER_ID,PROV_NPI_XREF_KEY,SPS_FLAG,PROVIDER_NAME,TAX_ID,NPI_ID,NPI_TYPE,CLAIM_TYPE,STATE_ID,SEQ_NBR,TAXONOMY_CODE,TYPE_OF_BILL,ADDRESS_LINE_1,ADDRESS_LINE_2,ADDRESS_LINE_3,CITY,CLAIM_TYPE,\r\n"
								+ "ZIP_CODE,TO_CHAR(EFFECTIVE_DATE, 'YYYY-MM-DD') as EFFECTIVE_DATE,TO_CHAR(CANCEL_DATE, 'YYYY-MM-DD') as CANCEL_DATE,\r\n"
								+ "PLACE_OF_TREATMENT,PLACE_OF_TREATMENT_NOT,MODIFIER_CODE,MODIFIER_CODE_NOT,LAST_NAME,FIRST_NAME,STATUS_CODE,SUBFLAG,NOTES,SYSTEM_ID,SYSTEM_CREATED_BY,\r\n"
								+ "TO_CHAR(SYSTEM_CREATED_DATE , 'YYYY-MM-DD\"T\"HH24:MI:SS') as SYSTEM_CREATED_DATE,SYSTEM_UPDATED_BY,TO_CHAR(SYSTEM_UPDATED_DATE , 'YYYY-MM-DD\"T\"HH24:MI:SS') as SYSTEM_UPDATED_DATE FROM FUSI_MSTR_API.FEPCS_PROV_NPI_XREF_VW where state_id =\'"
								+ testdata.get("state").toString().toUpperCase(Locale.ROOT) + "\'" + query_string
								+ "ORDER BY STATUS_CODE,PROV_NPI_XREF_KEY ASC FETCH FIRST 1 ROWS ONLY",
						key, actual_data, api);
			}
		} else if (api.contains("MemberDetail")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

				String[] count = resp.getBody().asString().split("contractID");
				for (int i = 0; i < count.length - 1; i++) {
					actual_data.put("SUBSCRIBER_ID", resp.getBody().jsonPath().get("content[" + i + "].contractID"));
					actual_data.put("MEMBER_ID", resp.getBody().jsonPath().get("content[" + i + "].memberID"));
					actual_data.put("primaryIndicator",
							resp.getBody().jsonPath().get("content[" + i + "].primaryIndicator"));
					actual_data.put("FIRST_NAME", resp.getBody().jsonPath().get("content[" + i + "].firstName"));
					actual_data.put("MIDDLE_NAME", resp.getBody().jsonPath().get("content[" + i + "].middleName"));
					actual_data.put("LAST_NAME", resp.getBody().jsonPath().get("content[" + i + "].lastName"));
					actual_data.put("SSN", resp.getBody().jsonPath().get("content[" + i + "].ssn"));
					actual_data.put("GENDER", resp.getBody().jsonPath().get("content[" + i + "].gender"));
					actual_data.put("DOB", resp.getBody().jsonPath().get("content[" + i + "].dob"));
					actual_data.put("CVRG_START_RSN_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].effectiveCode"));
					actual_data.put("CVRG_START_DATE",
							resp.getBody().jsonPath().get("content[" + i + "].planEffectiveDate"));
					actual_data.put("CVRG_END_DATE",
							resp.getBody().jsonPath().get("content[" + i + "].planTerminationDate"));
					actual_data.put("MEMBER_STATUS", resp.getBody().jsonPath().get("content[" + i + "].status"));
					actual_data.put("option_ind", resp.getBody().jsonPath().get("content[" + i + "].enrollmentOption"));
					actual_data.put("contract_type", resp.getBody().jsonPath().get("content[" + i + "].contractType"));
					actual_data.put("PLAN_CODE", resp.getBody().jsonPath()
							.get("content[" + i + "].planInfo[" + i + "].planCode").toString());
					actual_data.put("PLAN_CODE_DESC", resp.getBody().jsonPath()
							.get("content[" + i + "].planInfo[" + i + "].planCodeDescription"));
					actual_data.put("ADDR_LINE1",
							resp.getBody().jsonPath().get("content[" + i + "].street1"));
					actual_data.put("ADDR_LINE2",
							resp.getBody().jsonPath().get("content[" + i + "].street2"));
					actual_data.put("CITY",
							resp.getBody().jsonPath().get("content[" + i + "].city"));
					actual_data.put("STATE_ID",
							resp.getBody().jsonPath().get("content[" + i + "].state"));
					actual_data.put("ZIP_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].zip"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);
//				System.out.println("------------------   key "+key.toString());

					String query_string = "";
					if ((testdata.get("ssn").toString()).length() > 0)
						query_string = " and ssn = 'XXX-XX-" + testdata.get("ssn") + "\'";
					if (testdata.get("city") != null)
						query_string = query_string + " and city like \'%"
								+ testdata.get("city").toString().toUpperCase(Locale.ROOT) + "%\'";
					if (testdata.get("dob") != null) {
						String dob = (String) testdata.get("dob");
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						Date dob_formatted = null;
						String ans = "";

						try {
							dob_formatted = sdf.parse(dob);
							sdf.applyPattern("dd-MMM-yy");
							ans = sdf.format(dob_formatted);

						} catch (ParseException e) {
							// TODO Auto-generated catch block
//						e.printStackTrace();
							System.out.println("DOB");
						}
						query_string = query_string + " and DOB like \'%" + ans.toUpperCase(Locale.ROOT) + "%\'";
					}
					if (testdata.get("firstName") != null && testdata.get("firstName").toString().isEmpty()!=true)
						query_string = query_string + " and first_name like \'%"
								+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "%\'";
					if (testdata.get("middleName") != null && testdata.get("middleName").toString().isEmpty()!=true)
						query_string = query_string + " and middle_name like \'%"
								+ testdata.get("middleName").toString().toUpperCase(Locale.ROOT) + "%\'";
					if (testdata.get("zip") != null && testdata.get("zip").toString().isEmpty()!=true)
						query_string = query_string + " and zip_code like \'%" + testdata.get("zip") + "%\'";
					if (testdata.get("lastName") != null && testdata.get("lastName").toString().isEmpty()!=true)
						query_string = query_string + " and last_name like \'%"
								+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "%\'";
					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"SELECT ssn, TO_CHAR(cvrg_start_date, 'YYYY-MM-DD') as cvrg_start_date, TO_CHAR(cvrg_end_date, 'YYYY-MM-DD') as cvrg_end_date,case \r\n"
									+ "when option_ind ='H' then option_ind||' – High Option'\r\n"
									+ "when option_ind ='S' then option_ind||' – Standard Option'\r\n"
									+ "when option_ind ='B' then option_ind||' – Basic Option'\r\n"
									+ "when option_ind ='C' then option_ind||' - CSMR'\r\n"
									+ "when option_ind ='V' then option_ind||' – Blue Focus'\r\n"
									+ "END as option_ind,\r\n" + "case \r\n"
									+ "when contract_type ='1' then contract_type||' – Single'\r\n"
									+ "when contract_type ='2' then contract_type||' – Two Party'\r\n"
									+ "when contract_type ='3' then contract_type||' – Family'\r\n"
									+ "END as contract_type, \r\n"
									+ "state_id, member_status,ADDRESS_TYPE, plan_code, PLAN_CODE_DESC, ADDR_LINE1, ADDR_LINE2, GENDER, SUBSCRIBER_ID, MEMBER_ID, case when DEP_NUM = 01 then 'Y' else 'N' end as primaryIndicator, CVRG_START_RSN_CODE, city, zip_code, \r\n"
									+ "TO_CHAR(dob, 'YYYY-MM-DD') as dob, FIRST_NAME, LAST_NAME, MIDDLE_NAME FROM FUSI_MSTR.FEPCS_MEMBER_DTL_API_VW  WHERE state_id =\'"
									+ testdata.get("state").toString().toUpperCase(Locale.ROOT) + "\'" + query_string
									+ " fetch first " + j + " rows only",
							key, actual_data, api);
				}
			}

			catch (Exception e) {
				String query_string = "";

				resp_body = resp.getBody().toString();
				actual_data.put("details", resp.getBody().jsonPath().get("details"));
				if ((testdata.get("ssn").toString()).length() > 0)
					query_string = " and ssn = 'XXX-XX-" + testdata.get("ssn") + "\'";
				if (testdata.get("city") != null)
					query_string = query_string + " and city like \'%"
							+ testdata.get("city").toString().toUpperCase(Locale.ROOT) + "%\'";
				if (testdata.get("dob") != null) {
					String dob = (String) testdata.get("dob");
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
					Date dob_formatted = null;
					String ans = "";
					try {
						dob_formatted = sdf.parse(dob);
						sdf.applyPattern("dd-MMM-yy");
						ans = sdf.format(dob_formatted);

					} catch (ParseException e1) {
						// TODO Auto-generated catch block
//						e1.printStackTrace();
						System.out.println("Error for DOB");
					}
					query_string = query_string + " and DOB like \'%" + ans.toUpperCase(Locale.ROOT) + "%\'";
				}
				if (testdata.get("firstName") != null && testdata.get("firstName").toString().isEmpty()!=true)
					query_string = query_string + " and first_name like \'%"
							+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "%\'";
				if (testdata.get("middleName") != null && testdata.get("middleName").toString().isEmpty()!=true)
					query_string = query_string + " and middle_name like \'%"
							+ testdata.get("middleName").toString().toUpperCase(Locale.ROOT) + "%\'";
				if (testdata.get("zip") != null && testdata.get("zip").toString().isEmpty()!=true)
					query_string = query_string + " and zip_code like \'%" + testdata.get("zip") + "%\'";
				if (testdata.get("lastName") != null && testdata.get("lastName").toString().isEmpty()!=true)
					query_string = query_string + " and last_name like \'%"
							+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "%\'";
				verifyFormattedDataFromDB(
						"SELECT ssn, TO_CHAR(cvrg_start_date, 'YYYY-MM-DD') as cvrg_start_date, TO_CHAR(cvrg_end_date, 'YYYY-MM-DD') as cvrg_end_date,case \r\n"
								+ "when option_ind ='H' then option_ind||' – High Option'\r\n"
								+ "when option_ind ='S' then option_ind||' – Standard Option'\r\n"
								+ "when option_ind ='B' then option_ind||' – Basic Option'\r\n"
								+ "when option_ind ='C' then option_ind||' - CSMR'\r\n"
								+ "when option_ind ='V' then option_ind||' – Blue Focus'\r\n" + "END as option_ind,\r\n"
								+ "case \r\n" + "when contract_type ='1' then contract_type||' – Single'\r\n"
								+ "when contract_type ='2' then contract_type||' – Two Party'\r\n"
								+ "when contract_type ='3' then contract_type||' – Family'\r\n"
								+ "END as contract_type, \r\n"
								+ "state_id, member_status,ADDRESS_TYPE, plan_code, PLAN_CODE_DESC, ADDR_LINE1, ADDR_LINE2, GENDER, SUBSCRIBER_ID, MEMBER_ID, case when DEP_NUM = 01 then 'Y' else 'N' end as primaryIndicator, CVRG_START_RSN_CODE, city, zip_code, \r\n"
								+ "TO_CHAR(dob, 'YYYY-MM-DD') as dob, FIRST_NAME, LAST_NAME, MIDDLE_NAME FROM FUSI_MSTR.FEPCS_MEMBER_DTL_API_VW  WHERE state_id =\'"
								+ testdata.get("state").toString().toUpperCase(Locale.ROOT) + "\'" + query_string
								+ " fetch first 1 rows only",
						key, actual_data, api);
			}
		} else if (api.contains("Provider Summary")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
//				System.out.println(" RESP : " + resp_body);

				String[] count = resp.getBody().asString().split("providerName");

				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("provider_name", resp.getBody().jsonPath().get("content[" + i + "].providerName"));
					actual_data.put("provider_id", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
					actual_data.put("npi", resp.getBody().jsonPath().get("content[" + i + "].npi").toString());
					actual_data.put("physical_addr1",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress1"));
					actual_data.put("physical_addr2",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress2"));
					actual_data.put("physical_addr3",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress3"));
					actual_data.put("physical_city", resp.getBody().jsonPath().get("content[" + i + "].physicalCity"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";
					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"SELECT distinct provider_name,provider_id,npi,physical_addr1,physical_addr2,physical_addr3,physical_city "
									+ "from fusi_mstr.FEPCS_PROV_ORG_SUMM_SRVC_VW where GROUP_NUMBER = '"
									+ testdata.get("providerId") + "' order by provider_id asc" + query_string
									+ " fetch first " + j + " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {

				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);
				verifyFormattedDataFromDB(
						"SELECT distinct provider_name,provider_id,npi,physical_addr1,physical_addr2,physical_addr3,physical_city "
								+ "from fusi_mstr.FEPCS_PROV_ORG_SUMM_SRVC_VW where GROUP_NUMBER = '"
								+ testdata.get("providerId") + "' order by provider_id asc",
						key, actual_data, api);
			}
		} else if (api.contains("Provider Data")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content[0]").toString();

			} catch (Exception e) {
				resp_body = resp.getBody().toString();
				actual_data.put("details", resp.getBody().jsonPath().get("details"));
			}
			String[] count = resp.getBody().asString().split("orgName");

			for (int i = 0; i < count.length - 1; i++) {

				actual_data.put("STATUS", resp.getBody().jsonPath().get("content[" + i + "].status"));
				actual_data.put("MEDICARE_NUMBER", resp.getBody().jsonPath().get("content[" + i + "].medicareNumber"));
				actual_data.put("PHYSICAL_CONTACT_PHONE_NUMBER",
						resp.getBody().jsonPath().get("content[" + i + "].phoneNumber"));
				actual_data.put("FIRST_NAME", resp.getBody().jsonPath().get("content[" + i + "].firstName"));
				actual_data.put("LAST_NAME", resp.getBody().jsonPath().get("content[" + i + "].lastName"));
				actual_data.put("GROUP_NAME", resp.getBody().jsonPath().get("content[" + i + "].orgName"));
				actual_data.put("PLAN_ID", resp.getBody().jsonPath().get("content[" + i + "].planId"));
				actual_data.put("STATE_ID", resp.getBody().jsonPath().get("content[" + i + "].stateCode"));
				actual_data.put("PROVIDER_ID", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
				actual_data.put("TAX_ID", resp.getBody().jsonPath().get("content[" + i + "].taxId"));
				actual_data.put("GROUP_IND", resp.getBody().jsonPath().get("content[" + i + "].orgInd"));
				actual_data.put("FINANCIAL_CITY",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.city"));
				actual_data.put("FINANCIAL_ADDR1",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress1"));
				actual_data.put("FINANCIAL_ADDR2",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress2"));
				actual_data.put("FINANCIAL_ADDR3",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress3"));
				actual_data.put("FINANCIAL_STATE",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.state"));
				actual_data.put("FINANCIAL_ZIP_CODE",
						resp.getBody().jsonPath().get("content[" + i + "].financialAddress.zip"));
				actual_data.put("BILLING_ADDR1",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress1"));
				actual_data.put("BILLING_ADDR2",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress2"));
				actual_data.put("BILLING_ADDR3",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress3"));
				actual_data.put("BILLING_CITY",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.city"));
				actual_data.put("BILLING_STATE",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.state"));
				actual_data.put("BILLING_ZIP_CODE",
						resp.getBody().jsonPath().get("content[" + i + "].billingAddress.zip"));
				actual_data.put("PHYSICAL_ADDR1",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress1"));
				actual_data.put("PHYSICAL_ADDR2",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress2"));
				actual_data.put("PHYSICAL_ADDR3",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress3"));
				actual_data.put("PHYSICAL_CITY",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.city"));
				actual_data.put("PHYSICAL_STATE",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.state"));
				actual_data.put("PHYSICAL_ZIP_CODE",
						resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.zip"));
				actual_data.put("NPI",
						resp.getBody().jsonPath().get("content[" + i + "].providerdetails.npiId").toString());
				actual_data.put("PROVIDER_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].providerdetails.providerName"));
				actual_data.put("PROVIDER_NAME_ALT",
						resp.getBody().jsonPath().get("content[" + i + "].providerdetails.providerNameAlt"));
				actual_data.put("PAY_TO", resp.getBody().jsonPath().get("content[" + i + "].payTo"));
				actual_data.put("MULTI_LOC", resp.getBody().jsonPath().get("content[" + i + "].multiLoc"));
				actual_data.put("MEDIGAP", resp.getBody().jsonPath().get("content[" + i + "].mediGap"));
				actual_data.put("FEP_IND", resp.getBody().jsonPath().get("content[" + i + "].fepInd"));
				actual_data.put("DBAR_IND", resp.getBody().jsonPath().get("content[" + i + "].dbarInd"));
				actual_data.put("DBAR_EFF_DATE", resp.getBody().jsonPath().get("content[" + i + "].dbarEffDate"));
				actual_data.put("DBAR_CANCEL_DATE", resp.getBody().jsonPath().get("content[" + i + "].dbarCancelDate"));
				if (resp.getBody().jsonPath().get("content[" + i + "].ambProvider") != null)
					actual_data.put("AMB_PROVIDER",
							resp.getBody().jsonPath().get("content[" + i + "].ambProvider").toString());
				else
					actual_data.put("AMB_PROVIDER", resp.getBody().jsonPath().get("content[" + i + "].ambProvider"));
				actual_data.put("ADJUST", resp.getBody().jsonPath().get("content[" + i + "].adjust"));
				actual_data.put("PYMT_IND", resp.getBody().jsonPath().get("content[" + i + "].pymtInd"));
				actual_data.put("PYMT_DATE", resp.getBody().jsonPath().get("content[" + i + "].pymtDate"));
				actual_data.put("STATUS_DATE", resp.getBody().jsonPath().get("content[" + i + "].statusDate"));
				actual_data.put("CURR_ECON_CODE", resp.getBody().jsonPath().get("content[" + i + "].currEconCode"));
				actual_data.put("CURR_ECON_DATE", resp.getBody().jsonPath().get("content[" + i + "].currEconDate"));
				actual_data.put("CONTROL_CODE", resp.getBody().jsonPath().get("content[" + i + "].controlCode"));
				actual_data.put("BUNDLING_CODE", resp.getBody().jsonPath().get("content[" + i + "].bundlingCode"));
				actual_data.put("BUNDLING_EFF_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].bundlingEffDate"));
				actual_data.put("BUNDLING_END_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].bundlingEndDate"));
				actual_data.put("GNYHA_FLAG", resp.getBody().jsonPath().get("content[" + i + "].gnyhaFlag"));
				actual_data.put("GNYHA_EFF_DATE", resp.getBody().jsonPath().get("content[" + i + "].gnyhaEffDate"));
				actual_data.put("GNYHA_END_DATE", resp.getBody().jsonPath().get("content[" + i + "].gnyhaEndDate"));
				actual_data.put("EMAIL", resp.getBody().jsonPath().get("content[" + i + "].email"));
				actual_data.put("ASH_FLAG", resp.getBody().jsonPath().get("content[" + i + "].ash"));
				actual_data.put("CORNELL_FLAG", resp.getBody().jsonPath().get("content[" + i + "].cornell"));
				actual_data.put("PLAN_TYPE", resp.getBody().jsonPath().get("content[" + i + "].planType"));
//				actual_data.put("AGREE_EFF_DATE",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].effectiveDate"));
//				actual_data.put("AGREE_TERM_DATE",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].termDate"));
//				actual_data.put("AGREE_IND",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].networkStatus"));
//				actual_data.put("REASON_CODE",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].reasonCode"));
//				actual_data.put("AGREE_IND_VALUES",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].agreeIndValues"));
//				actual_data.put("AGREE_IND_DESCRIPTION",
//						resp.getBody().jsonPath().get("content[" + i + "].provideragreements[0].agreeIndDesc"));
//				actual_data.put("SPECIALITY",
//						resp.getBody().jsonPath().get("content[" + i + "].specialities[0].providerSpeciality"));
//				actual_data.put("SPECIALITY_CODE",
//						resp.getBody().jsonPath().get("content[" + i + "].specialities[0].providerSpecialityCode"));
//				actual_data.put("CPMF_CODE",
//						resp.getBody().jsonPath().get("content[" + i + "].specialities[0].cpmfCode"));
//				actual_data.put("TMLY_FLG_DAYS", resp.getBody().jsonPath()
//						.get("content[" + i + "].timelyFiling[0].timelyfilingDays").toString());
//				actual_data.put("TMLY_FLG_EFF_DT",
//						resp.getBody().jsonPath().get("content[" + i + "].timelyFiling[0].timelyfilingEffectiveDate"));
//				actual_data.put("EXCEPTION",
//						resp.getBody().jsonPath().get("content[" + i + "].timelyFiling[0].timelyfilingException"));
//				actual_data.put("TMLY_FLG_END_DATE", resp.getBody().jsonPath()
//						.get("content[" + i + "].timelyFiling[0].timelyfilingEndDate".toString()));
				actual_data.put("SSN", resp.getBody().jsonPath().get("content[" + i + "].ssn"));
				actual_data.put("TAXONOMY_CODE", resp.getBody().jsonPath().get("content[" + i + "].taxonomy"));
				actual_data.put("VALUE_BASED_PROV_FLAG",
						resp.getBody().jsonPath().get("content[" + i + "].valueBasedIndicator"));
				actual_data.put("PAT", resp.getBody().jsonPath().get("content[" + i + "].pat"));
				actual_data.put("PST", resp.getBody().jsonPath().get("content[" + i + "].pst"));
				actual_data.put("county", resp.getBody().jsonPath().get("content[" + i + "].county"));
				actual_data.put("EFT_ELEC_FUND", resp.getBody().jsonPath().get("content[" + i + "].elecFund"));
				actual_data.put("EFT_EFF_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].elecFundEffectiveDate"));
				actual_data.put("EFT_CANCEL_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].elecFundCancelDate"));
//				actual_data.put("", resp.getBody().jsonPath().get("content[" + i + "].checkName"));
				actual_data.put("MEDICAID_PROV_FLAG", resp.getBody().jsonPath().get("content[" + i + "].medicaid"));
//				actual_data.put("", resp.getBody().jsonPath().get("content[" + i + "].medicaidMessage"));
				actual_data.put("NWRK", resp.getBody().jsonPath().get("content[" + i + "].network"));
				actual_data.put("CONTRACT_ID", resp.getBody().jsonPath().get("content[" + i + "].contract"));
//				actual_data.put("EFF_DATE", resp.getBody().jsonPath().get("content[" + i + "].effDate"));
				actual_data.put("DIR", resp.getBody().jsonPath().get("content[" + i + "].providerFlag"));
				actual_data.put("GROUP_PROV_NUMBER",
						resp.getBody().jsonPath().get("content[" + i + "].orgProviderNumber"));
				actual_data.put("PGM_DAYS", resp.getBody().jsonPath().get("content[" + i + "].days"));
				actual_data.put("BLUE_DISTINCT_PROV_FLAG",
						resp.getBody().jsonPath().get("content[" + i + "].blueDistinction"));
				actual_data.put("NON_ACCREDITED_PROV_FLAG",
						resp.getBody().jsonPath().get("content[" + i + "].nonAccredited"));
				actual_data.put("CRITICAL_ACCESS_PROV_FLAG",
						resp.getBody().jsonPath().get("content[" + i + "].criticalAccess"));
				actual_data.put("SUTTER_PROV_FLAG", resp.getBody().jsonPath().get("content[" + i + "].sutter"));
				actual_data.put("PAYEE_ID", resp.getBody().jsonPath().get("content[" + i + "].payeeId"));
				actual_data.put("SPS_PROV_TYPE_CODE",
						resp.getBody().jsonPath().get("content[" + i + "].spsProviderType"));
				actual_data.put("ORG_MSTR_PROV_ID",
						resp.getBody().jsonPath().get("content[" + i + "].orgMasterProviderId"));
				actual_data.put("ORG_POA_KEY", resp.getBody().jsonPath().get("content[" + i + "].orgPoaKey"));
				actual_data.put("IP_MSTR_PROV_ID", resp.getBody().jsonPath().get("content[" + i + "].ipMasterProvId"));
				actual_data.put("IP_RLTD_PADRS_KEY",
						resp.getBody().jsonPath().get("content[" + i + "].ipRelatedPadrsKey"));
				actual_data.put("LEGACY_PROV_ID", resp.getBody().jsonPath().get("content[" + i + "].legacyProviderId"));
				actual_data.put("LEGACY_TAXID", resp.getBody().jsonPath().get("content[" + i + "].legacyTaxId"));
//				actual_data.put("BILLING_NPI", resp.getBody().jsonPath().get("content[" + i + "].billingNpi"));
				actual_data.put("PROV_TYPE", resp.getBody().jsonPath().get("content[" + i + "].provType"));
				actual_data.put("NPI", resp.getBody().jsonPath().get("content[" + i + "].renderingNpi"));
				actual_data.put("CONTRACT_EFF_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].contractEffectivedate"));
				actual_data.put("CONTRACT_END_DATE",
						resp.getBody().jsonPath().get("content[" + i + "].contractCanceldate"));
				actual_data.put("SPS_FLAG", resp.getBody().jsonPath().get("content[" + i + "].spsFlag"));
				actual_data.put("BILLING_PHONE_NBR",
						resp.getBody().jsonPath().get("content[" + i + "].billingContact.phone"));
				actual_data.put("BILLING_EXT", resp.getBody().jsonPath().get("content[" + i + "].billingContact.ext"));
				actual_data.put("BILLING_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].billingContact.firstName"));
				actual_data.put("BILLING_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].billingContact.lastName"));
				actual_data.put("DIRECTORY_PHONE_NBR",
						resp.getBody().jsonPath().get("content[" + i + "].directoryContact.phone"));
				actual_data.put("DIRECTORY_EXT",
						resp.getBody().jsonPath().get("content[" + i + "].directoryContact.ext"));
				actual_data.put("DIRECTORY_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].directoryContact.firstName"));
				actual_data.put("DIRECTORY_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].directoryContact.lastName"));
				actual_data.put("FINANCIAL_PHONE_NBR",
						resp.getBody().jsonPath().get("content[" + i + "].financialContact.phone"));
				actual_data.put("FINANCIAL_EXT",
						resp.getBody().jsonPath().get("content[" + i + "].financialContact.ext"));
				actual_data.put("FINANCIAL_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].financialContact.firstName"));
				actual_data.put("FINANCIAL_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].financialContact.lastName"));
				actual_data.put("FRONT_OFFC_PHONE_NBR",
						resp.getBody().jsonPath().get("content[" + i + "].frontOfficeContact.phone"));
				actual_data.put("FRONT_OFFC_EXT",
						resp.getBody().jsonPath().get("content[" + i + "].frontOfficeContact.ext"));
				actual_data.put("FRONT_OFFC_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].frontOfficeContact.firstName"));
				actual_data.put("FRONT_OFFC_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].frontOfficeContact.lastName"));
				actual_data.put("FAX_PHONE_NBR", resp.getBody().jsonPath().get("content[" + i + "].faxContact.phone"));
//				actual_data.put("BILLING_FIRST_NAME", resp.getBody().jsonPath().get("content[" + i + "].directoryContact.ext"));
				actual_data.put("FAX_FIRST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].faxContact.firstName"));
				actual_data.put("FAX_LAST_NAME",
						resp.getBody().jsonPath().get("content[" + i + "].faxContact.lastName"));
				actual_data.put("BILL_ORG_IND",
						resp.getBody().jsonPath().get("content[" + i + "].billOrgInd"));

				Set s1 = actual_data.keySet();
				key.addAll(s1);

			}

			String query_string = "";
			if (testdata.get("providerType") != null && testdata.get("providerType").toString().isEmpty() != true)
				query_string = query_string + " PROVIDER_TYPE=\'" + testdata.get("providerType") + "\' and";
			if (testdata.get("status") != null && testdata.get("status").toString().isEmpty() != true)
				query_string = query_string + " status=\'" + testdata.get("status").toString().toUpperCase(Locale.ROOT)
						+ "\' and";
			if (testdata.get("npi") != null && testdata.get("npi").toString().isEmpty() != true)
				query_string = query_string + " npi=\'" + testdata.get("npi") + "\' and";
			if (testdata.get("taxId") != null && testdata.get("taxId").toString().isEmpty() != true)
				query_string = query_string + " tax_id=\'" + testdata.get("taxId") + "\' and";
			if (testdata.get("planType") != null && testdata.get("planType").toString().isEmpty() != true)
				query_string = query_string + " plan_type=\'"
						+ testdata.get("planType").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("billingNpi") != null && testdata.get("billingNpi").toString().isEmpty() != true)
				query_string = query_string + " billing_npi=\'" + testdata.get("billingNpi") + "\' and";
			if (testdata.get("firstName") != null && testdata.get("firstName").toString().isEmpty() != true)
				query_string = query_string + " FIRST_NAME=\'"
						+ testdata.get("firstName").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("lastName") != null && testdata.get("lastName").toString().isEmpty() != true)
				query_string = query_string + " PROVIDER_NAME=\'"
						+ testdata.get("lastName").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("stateCode") != null && testdata.get("stateCode").toString().isEmpty() != true)
				query_string = query_string + " state_id=\'"
						+ testdata.get("stateCode").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("orgName") != null && testdata.get("orgName").toString().isEmpty() != true)
				query_string = query_string + " GROUP_NAME=\'"
						+ testdata.get("orgName").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("zip") != null && testdata.get("zip").toString().isEmpty() != true)
				query_string = query_string + " financial_zip_code=\'" + testdata.get("zip") + "\' and";
			if (testdata.get("specialityCode") != null && testdata.get("specialityCode").toString().isEmpty() != true)
				query_string = query_string + " SPECIALITY_CODE=\'"
						+ testdata.get("specialityCode").toString().toUpperCase(Locale.ROOT) + "\' and";
			if (testdata.get("providerEffectiveDate") != null
					&& testdata.get("providerEffectiveDate").toString().isEmpty() != true) {
				String providerEffectiveDate = (String) testdata.get("providerEffectiveDate");
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Date providerEffectiveDate_formatted = null;
				String ans = "";
				try {
					providerEffectiveDate_formatted = sdf.parse(providerEffectiveDate);
					sdf.applyPattern("dd-MMM-yy");
					ans = sdf.format(providerEffectiveDate_formatted);

				} catch (ParseException e) {
					// TODO Auto-generated catch block
//					e.printStackTrace();
					System.out.println("Error for providerEffectiveDate");
				}
				query_string = query_string + " AGREE_EFF_DATE=\'" + ans + "\' and";
			}
			if (testdata.get("providerTermDate") != null) {
				String providerTermDate = (String) testdata.get("providerTermDate");
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Date providerTermDate_formatted = null;
				String ans = "";
				try {
					providerTermDate_formatted = sdf.parse(providerTermDate);
					sdf.applyPattern("dd-MMM-yy");
					ans = sdf.format(providerTermDate_formatted);

				} catch (ParseException e) {
					// TODO Auto-generated catch block
//					e.printStackTrace();
					System.out.println("Error for providerTermDate");
				}
				query_string = query_string + " AGREE_TERM_DATE=\'" + ans + "\' and";
			}
			if (testdata.get("city") != null && testdata.get("city").toString().isEmpty() != true)
				query_string = query_string + " physical_city=\'" + testdata.get("city") + "\' and";
			if (testdata.get("address1") != null && testdata.get("address1").toString().isEmpty() != true)
				query_string = query_string + " physical_addr1=\'" + testdata.get("address1") + "\' and";
			if (testdata.get("providerId") != null && testdata.get("providerId").toString().isEmpty() != true)
				query_string = query_string + " provider_id=\'"
						+ testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "\' and";

			verifyFormattedDataFromDB(
					"SELECT BILL_ORG_IND,PROVIDER_KEY, STATE_KEY, PLAN_KEY, GROUP_KEY, BILL_TO_GROUP, PROVIDER_ID, NPI_ID, TAX_ID, PROV_TYPE, STATUS_KEY, FEP_PROV_IND, AMB_PROVIDER, FEP_NEW_PROV_IND, LOB_CLASS_CODE, POINT_OF_CARE, MEDICARE_FLAG, IPDR_PROV_PAY_CODE, CURR_ECON_CODE, CURR_ECON_DATE, PRIOR_ECON_CODE, PRIOR_ECON_DATE, SPL_CATEGORY, CONTROL_CODE, MEDICARE_ID, PAY_PROVIDER, MULTI_LOC, AGREE_XTND, REIMB_XTND, PROVIDER_NAME, PROVIDER_NAME_ALT, AGREEMENT_INFO, DBAR_IND, PROV_XREF_ID, LEGACY_PROV_IND, COUNTY_CODE, TAXONOMY_CODE, ELIGIBILITY_CODE, EFT_PROV_IND, PROV_ADJ_CODE, CREATED_BY, CREATED_DATE, UPDATED_BY, UPDATED_DATE, TAX_ID_CHR, MEDICAID_PROV_FLAG, NON_ACCREDITED_PROV_FLAG, VALUE_BASED_PROV_FLAG, SUTTER_PROV_FLAG, CRITICAL_ACCESS_PROV_FLAG, BLUE_DISTINCT_PROV_FLAG, RESERVED_INDICATORS_FLAG, PAYEE_ID, SPS_PROV_TYPE_CODE, ORG_MSTR_PROV_ID, ORG_POA_KEY, IP_MSTR_PROV_ID, IP_RLTD_PADRS_KEY, LEGACY_PROV_ID, LEGACY_TAXID, CLAIM_FORM_CODE_KEY, PROV_CATEGORY_CODE_KEY, PROV_CLASS_CODE_KEY, PROV_ID_TYPE, PROV_FLAG_KEY, BILLING_NPI, CHECK_NAME, BILL_ORG_IND, BILLING_ADDR1, BILLING_ADDR2, BILLING_ADDR3, BILLING_CITY, BILLING_ZIP, BILLING_STATE_ID, BILLING_COUNTRY, FIN_ADDR1, FIN_ADDR2, FIN_ADDR3, FIN_CITY, FIN_ZIP, FIN_STATE_ID, FIN_COUNTRY, PHY_ADDR1, PHY_ADDR2, PHY_ADDR3, PHY_CITY, PHY_ZIP, PHY_STATE_ID, PHY_COUNTRY, PHY_COUNTY_NAME, P_FIRST_NAME, P_LAST_NAME, P_MIDDLE_NAME, P_PHONE_NUMBER, P_EXT, P_SSN, P_EMAIL_ID, P_SOURCE_TYPE_KEY, P_CONTACT_TYPE, P_TABLE_KEY, P_LKP_CODE, P_LKP_TYPE, P_CHECK_NAME, I_FIRST_NAME, I_LAST_NAME, I_MIDDLE_NAME, I_PHONE_NUMBER, I_EXT, I_SSN, I_EMAIL_ID, I_SOURCE_TYPE_KEY, I_CONTACT_TYPE, I_TABLE_KEY, I_LKP_CODE, I_LKP_TYPE, I_CHECK_NAME, B_FIRST_NAME, B_LAST_NAME, B_MIDDLE_NAME, B_PHONE_NUMBER, B_EXT, B_SSN, B_EMAIL_ID, B_SOURCE_TYPE_KEY, B_CONTACT_TYPE, B_TABLE_KEY, B_LKP_CODE, B_LKP_TYPE, B_CHECK_NAME, F_FIRST_NAME, F_LAST_NAME, F_MIDDLE_NAME, F_PHONE_NUMBER, F_EXT, F_SSN, F_EMAIL_ID, F_SOURCE_TYPE_KEY, F_CONTACT_TYPE, F_TABLE_KEY, F_LKP_CODE, F_LKP_TYPE, F_CHECK_NAME, X_FIRST_NAME, X_LAST_NAME, X_MIDDLE_NAME, X_PHONE_NUMBER, X_EXT, X_SSN, X_EMAIL_ID, X_SOURCE_TYPE_KEY, X_CONTACT_TYPE, X_TABLE_KEY, X_LKP_CODE, X_LKP_TYPE, X_CHECK_NAME, D_FIRST_NAME, D_LAST_NAME, D_MIDDLE_NAME, D_PHONE_NUMBER, D_EXT, D_SSN, D_EMAIL_ID, D_SOURCE_TYPE_KEY, D_CONTACT_TYPE, D_TABLE_KEY, D_LKP_CODE, D_LKP_TYPE, D_CHECK_NAME, PLAN_ID, PLAN_TYPE, STATE_ID, STATE_ID_BY_KEY, STATUS, PROVIDER_TYPE, GROUP_NUMBER, GROUP_NAME, GROUP_ID, GROUP_IND, GNYHA_FLAG, ASH_FLAG, CORNELL_FLAG, BUNDLING_CODE, PGM_TYPE_CODE, SUB_PGM_TYPE_CODE, PGM_DAYS, PAT, PST, FEP_IND, GROUP_PROV_NUMBER, ADJUST, MEDICARE_NUMBER, MEDIGAP, PAY_TO, SPS_FLAG, EFT_ELEC_FUND, DIR, PRVCLSCD, NPI, FIRST_NAME, LAST_NAME, PHYSICAL_CONTACT_PHONE_NUMBER, EMAIL, SSN, DIRECTORY_PHONE_NBR, DIRECTORY_FIRST_NAME, DIRECTORY_LAST_NAME, BILLING_PHONE_NBR, BILLING_FIRST_NAME, BILLING_LAST_NAME, FINANCIAL_PHONE_NBR, FINANCIAL_FIRST_NAME, FINANCIAL_LAST_NAME, FRONT_OFFC_PHONE_NBR, FRONT_OFFC_FIRST_NAME, FRONT_OFFC_LAST_NAME, FAX_PHONE_NBR, FAX_FIRST_NAME, FAX_LAST_NAME, PHYSICAL_ADDR1, PHYSICAL_ADDR2, PHYSICAL_ADDR3, PHYSICAL_CITY, PHYSICAL_ZIP_CODE, PHYSICAL_STATE, PHYSICAL_COUNTRY, FINANCIAL_ADDR1, FINANCIAL_ADDR2, FINANCIAL_ADDR3, FINANCIAL_CITY, FINANCIAL_ZIP_CODE, FINANCIAL_STATE, COUNTY, FLG \r\n"
					+ "FROM fusi_mstr.FEPCS_PROV_DATA_FUSION_PRIM_MV  where "
							+ query_string + " status <> 'RETIRED' order by provider_id asc",
					key, actual_data, api);
		} else if (api.contains("Provider Remittance")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();

				String[] count = resp.getBody().asString().split("orgName");

				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("GROUP_NAME", resp.getBody().jsonPath().get("content[" + i + "].orgName"));
					actual_data.put("GROUP_ID", resp.getBody().jsonPath().get("content[" + i + "].orgId"));
					actual_data.put("GROUP_NUMBER", resp.getBody().jsonPath().get("content[" + i + "].orgNumber"));
					actual_data.put("TAX_ID", resp.getBody().jsonPath().get("content[" + i + "].taxId"));
					actual_data.put("FINANCIAL_CITY",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.city"));
					actual_data.put("FINANCIAL_ADDR1",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress1"));
					actual_data.put("FINANCIAL_ADDR2",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress2"));
					actual_data.put("FINANCIAL_ADDR3",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.financialAddress3"));
					actual_data.put("FINANCIAL_STATE",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.state"));
					actual_data.put("FINANCIAL_ZIP_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].financialAddress.zip"));
					actual_data.put("BILLING_ADDR1",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress1"));
					actual_data.put("BILLING_ADDR2",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress2"));
					actual_data.put("BILLING_ADDR3",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.billingAddress3"));
					actual_data.put("BILLING_CITY",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.city"));
					actual_data.put("BILLING_STATE",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.state"));
					actual_data.put("BILLING_ZIP_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].billingAddress.zip"));
					actual_data.put("PHYSICAL_ADDR1",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress1"));
					actual_data.put("PHYSICAL_ADDR2",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress2"));
					actual_data.put("PHYSICAL_ADDR3",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.physicalAddress3"));
					actual_data.put("PHYSICAL_CITY",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.city"));
					actual_data.put("PHYSICAL_STATE",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.state"));
					actual_data.put("PHYSICAL_ZIP_CODE",
							resp.getBody().jsonPath().get("content[" + i + "].physicalAddress.zip"));
					actual_data.put("NPI", resp.getBody().jsonPath().get("content[" + i + "].npiId").toString());
					actual_data.put("PROVIDER_NAME", resp.getBody().jsonPath().get("content[" + i + "].providerName"));
					actual_data.put("PAYEE_ID", resp.getBody().jsonPath().get("content[" + i + "].payeeId"));
					actual_data.put("LEGACY_PROV_ID",
							resp.getBody().jsonPath().get("content[" + i + "].legacyProviderId"));
					actual_data.put("LEGACY_TAXID", resp.getBody().jsonPath().get("content[" + i + "].legacyTaxId"));
					actual_data.put("PROVIDER_ID", resp.getBody().jsonPath().get("content[" + i + "].providerId"));
					actual_data.put("CHECK_NAME", resp.getBody().jsonPath().get("content[" + i + "].checkName"));
					actual_data.put("LEGACY_PROV_IND",
							resp.getBody().jsonPath().get("content[" + i + "].legacyProvInd"));
					actual_data.put("state_id", resp.getBody().jsonPath().get("content[" + i + "].stateCode"));
					actual_data.put("PLAN_ID", resp.getBody().jsonPath().get("content[" + i + "].planId"));
					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";
					if (testdata.get("providerId") != null)
						query_string = query_string + " provider_id=\'"
								+ testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "\' and";
					if (testdata.get("stateCode") != null)
						query_string = query_string + " state_id=\'"
								+ testdata.get("stateCode").toString().toUpperCase(Locale.ROOT) + "\' and";
					if (testdata.get("planId") != null)
						query_string = query_string + " plan_id=\'"
								+ testdata.get("planId").toString().toUpperCase(Locale.ROOT) + "\' ";
					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"select PROVIDER_ID,LEGACY_PROV_IND,state_id,PLAN_ID,billing_addr1,billing_addr2, billing_addr3,billing_city, billing_state,billing_zip_code, financial_city,\r\n"
									+ "financial_addr1,financial_addr2,financial_addr3, financial_state,financial_zip_code,legacy_prov_id,LEGACY_TAXID,npi,group_id,group_name,\r\n"
									+ "group_number,payee_id,physical_city,physical_addr1,physical_addr2, physical_addr3,physical_state,physical_zip_code,provider_name,CHECK_NAME,tax_id from FUSI_MSTR.FEPCS_PROV_REMITTANCE_VW\r\n"
									+ "WHERE " + query_string + " fetch first " + j + " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {
				String query_string = "";
				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);

				if (testdata.get("providerId") != null)
					query_string = query_string + " provider_id=\'"
							+ testdata.get("providerId").toString().toUpperCase(Locale.ROOT) + "\' and";
				if (testdata.get("stateCode") != null)
					query_string = query_string + " state_id=\'"
							+ testdata.get("stateCode").toString().toUpperCase(Locale.ROOT) + "\' and";
				if (testdata.get("performingProviderID") != null)
					query_string = query_string + " tax_id=\'" + testdata.get("performingProviderID") + "\' and";
				if (testdata.get("planId") != null)
					query_string = query_string + " plan_id=\'"
							+ testdata.get("planId").toString().toUpperCase(Locale.ROOT) + "\' ";

				verifyFormattedDataFromDB(
						"select PROVIDER_ID,LEGACY_PROV_IND,state_id,PLAN_ID,billing_addr1,billing_addr2, billing_addr3,billing_city, billing_state,billing_zip_code, financial_city,\r\n"
								+ "financial_addr1,financial_addr2,financial_addr3, financial_state,financial_zip_code,legacy_prov_id,legacy_taxid,npi,group_id,group_name,\r\n"
								+ "group_number,payee_id,physical_city,physical_addr1,physical_addr2, physical_addr3,physical_state,physical_zip_code,provider_name,CHECK_NAME,tax_id from FUSI_MSTR.FEPCS_PROV_REMITTANCE_VW\r\n"
								+ "WHERE " + query_string + " ",
						key, actual_data, api);
			}

		} else if (api.contains("Provider Legacy")) {
			String resp_body = "";
			try {

				resp_body = resp.getBody().jsonPath().get("content").toString();
				String[] count = resp.getBody().asString().split("spsProviderId");

				for (int i = 0; i < count.length - 1; i++) {

					actual_data.put("provider_id", resp.getBody().jsonPath().get("content[" + i + "].spsProviderId"));
					actual_data.put("legacy_taxid", resp.getBody().jsonPath().get("content[" + i + "].legacyTaxId"));
					actual_data.put("npi", resp.getBody().jsonPath().get("content[" + i + "].npi").toString());
					actual_data.put("billing_npi", resp.getBody().jsonPath().get("content[" + i + "].billingNpi"));
					actual_data.put("taxonomy_code", resp.getBody().jsonPath().get("content[" + i + "].taxonomy"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query_string = "";
					if (testdata.get("planType") != null)
						query_string = query_string + " plan_type=\'"
								+ testdata.get("planType").toString().toUpperCase() + "\' and";
					if (testdata.get("npi") != null)
						query_string = query_string + " npi=\'" + testdata.get("npi") + "\' and";
					if (testdata.get("billingNpi") != null)
						query_string = query_string + " billing_npi=\'" + testdata.get("billingNpi") + "\' and";
					if (testdata.get("taxonomy") != null)
						query_string = query_string + " taxonomy_code=\'"
								+ testdata.get("taxonomy").toString().toUpperCase() + "\' and";
					if (testdata.get("stateCode") != null)
						query_string = query_string + " state_id=\'"
								+ testdata.get("stateCode").toString().toUpperCase() + "\' and";
					if (testdata.get("legacyTaxId") != null)
						query_string = query_string + " legacy_taxid=\'"
								+ testdata.get("legacyTaxId").toString().toUpperCase() + "\' and";
					if (testdata.get("legacyProviderId") != null)
						query_string = query_string + " legacy_prov_id=\'"
								+ testdata.get("legacyProviderId").toString().toUpperCase() + "\' ";
					int j = i;
					++j;
					verifyFormattedDataFromDB(
							"select distinct provider_id,legacy_taxid,npi,case when billing_npi= 0 then null else billing_npi end as billing_npi,taxonomy_code from FUSI_MSTR.FEPCS_PROV_LGCY_DTLS_SRVC_VW \r\n"
									+ "WHERE " + query_string + " order by provider_id asc fetch first " + j
									+ " rows only",
							key, actual_data, api);
				}
			} catch (Exception e) {
				String query_string = "";
				resp_body = resp.getBody().jsonPath().get("details").toString();
				actual_data.put("details", resp_body);

				if (testdata.get("planType") != null)
					query_string = query_string + " plan_type=\'" + testdata.get("planType").toString().toUpperCase()
							+ "\' and";
				if (testdata.get("npi") != null)
					query_string = query_string + " npi=\'" + testdata.get("npi") + "\' and";
				if (testdata.get("billingNpi") != null)
					query_string = query_string + " billing_npi=\'" + testdata.get("billingNpi") + "\' and";
				if (testdata.get("taxonomy") != null)
					query_string = query_string + " taxonomy_code=\'"
							+ testdata.get("taxonomy").toString().toUpperCase() + "\' and";
				if (testdata.get("stateCode") != null)
					query_string = query_string + " state_id=\'" + testdata.get("stateCode").toString().toUpperCase()
							+ "\' and";
				if (testdata.get("legacyTaxId") != null)
					query_string = query_string + " legacy_taxid=\'"
							+ testdata.get("legacyTaxId").toString().toUpperCase() + "\' and";
				if (testdata.get("legacyProviderId") != null)
					query_string = query_string + " legacy_prov_id=\'"
							+ testdata.get("legacyProviderId").toString().toUpperCase() + "\' ";

				verifyFormattedDataFromDB(
						"select distinct provider_id,legacy_taxid,npi,case when billing_npi= 0 then null else billing_npi end as billing_npi,taxonomy_code from FUSI_MSTR.FEPCS_PROV_LGCY_DTLS_SRVC_VW \r\n"
								+ "WHERE " + query_string + " ",
						key, actual_data, api);
			}
		}
		else if (api.contains("Contract ID")) {
			String resp_body = "";
			int flag = 0;
			try {
				resp_body = resp.getBody().jsonPath().get("contractInfoSummary").toString();
			} catch (Exception e) {
				flag = 1;
			}
			if (flag == 0) {
				String[] count = resp.getBody().jsonPath().get("contractInfoSummary.memberEligibilities.addresses")
						.toString().split("},");

				for (int start = 0; start < count.length; start++) {
					String temp = "";

					actual_data.put("MEMBER_ID", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].memberID"));
					actual_data.put("primaryIndicator", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].primaryIndicator").toString());
					temp = resp.getBody().jsonPath().get(
							"contractInfoSummary.memberEligibilities[" + start + "].memberEnrollmentEffectiveDate");
					if (temp.length() > 0) {
						temp = temp.substring(0);
					}
					actual_data.put("CVRG_START_DATE", temp);
					actual_data.put("CVRG_START_RSN_CODE", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].effectiveCode"));
					temp = resp.getBody().jsonPath().get(
							"contractInfoSummary.memberEligibilities[" + start + "].memberEnrollmentTerminationDate")
							.toString();

					if (temp.length() > 0) {
						temp = temp.substring(0);
					}
					actual_data.put("CVRG_END_DATE", temp);
					actual_data.put("CVRG_END_RSN_CODE", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].terminationCode"));
					actual_data.put("option_ind", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].enrollmentOption"));
					actual_data.put("contract_type", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].contractType"));
					actual_data.put("FIRST_NAME", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].member.firstName"));
					actual_data.put("MIDDLE_NAME", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].member.middleName"));
					actual_data.put("LAST_NAME", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].member.lastName"));
					actual_data.put("DOB",
							resp.getBody().jsonPath()
									.get("contractInfoSummary.memberEligibilities[" + start + "].member.dateOfBirth")
									.toString());
					actual_data.put("GENDER", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].member.gender"));
					actual_data.put("SSN", resp.getBody().jsonPath()
							.get("contractInfoSummary.memberEligibilities[" + start + "].member.ssn"));
//					actual_data.put("ADDRESS_TYPE", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].addressType"));
//					actual_data.put("ADDR_LINE1", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].street1"));
//					actual_data.put("ADDR_LINE2", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].street2"));
//					actual_data.put("ADDR_LINE3", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].street3"));
//					actual_data.put("ADDR_LINE4", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].street4"));
//					actual_data.put("CITY", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].city"));
//					actual_data.put("ADDR_STATE_ID", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].state"));
//				    actual_data.put("ZIP_CODE", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].zipCode"));
//					actual_data.put("COUNTRY", resp.getBody().jsonPath()
//							.get("contractInfoSummary.memberEligibilities[" + start + "].addresses["+start+"].countryName"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					String query = "SELECT MEMBER_KEY, SUBSCRIBER_ID, MEMBER_ID, case when DEP_NUM = 01 then 'Y' else 'N' end as primaryIndicator, DEP_NUM, TO_CHAR(CVRG_START_DATE , 'YYYY-MM-DD') as  CVRG_START_DATE, \r\n"
							+ "CVRG_START_RSN_CODE, TO_CHAR(cvrg_end_date , 'YYYY-MM-DD') as cvrg_end_date, CVRG_END_RSN_CODE, FIRST_NAME, MIDDLE_NAME, LAST_NAME,case  \r\n"
							+ "when option_ind ='H' then option_ind||' – High Option'\r\n"
							+ "when option_ind ='S' then option_ind||' – Standard Option'\r\n"
							+ "when option_ind ='B' then option_ind||' – Basic Option'\r\n"
							+ "when option_ind ='C' then option_ind||' - CSMR'\r\n"
							+ "when option_ind ='V' then option_ind||' – Blue Focus'\r\n" + "END as option_ind,\r\n"
							+ "case \r\n" + "when contract_type ='1' then contract_type||' – Single'\r\n"
							+ "when contract_type ='2' then contract_type||' – Two Party'\r\n"
							+ "when contract_type ='3' then contract_type||' – Family'\r\n"
							+ "END as contract_type, \r\n"
							+ "TO_CHAR(DOB , 'YYYY-MM-DD') as DOB,GENDER, SSN, PLAN_CODE, EMP_STATUS, OPTION_EFF_DATE, ADDRESS_TYPE, ADDR_LINE1, ADDR_LINE2, \r\n"
							+ "ADDR_LINE3, ADDR_LINE4, CITY, ADDR_STATE_ID, ZIP_CODE, COUNTRY FROM FUSI_MSTR.fepcs_membership_api_vw where subscriber_id =\'"
							+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT) + "\'";

					if (actual_data.get("MEMBER_ID") == null)
						temp = "and MEMBER_ID is null";
					else
						temp = "and MEMBER_ID =\'" + actual_data.get("MEMBER_ID") + "\'";
					query += temp;
					verifyFormattedDataFromDB(query, key, actual_data, api);
				}

				count = resp.getBody().jsonPath().get("contractInfoSummary.addresses.addressType").toString()
						.split("},");

				for (int start = 0; start < count.length; start++) {

					actual_data = new HashMap<String, String>();
					key = new ArrayList<String>();

					actual_data.put("SUBSCRIBER_ID",
							resp.getBody().jsonPath().get("contractInfoSummary.contractInfo.contractID").toString());
					String temp = "";
					temp = resp.getBody().jsonPath()
							.get("contractInfoSummary.contractInfo.enrollmentInfo.effectiveDate");
					actual_data.put("OPTION_EFF_DATE", temp);

					actual_data.put("EMP_STATUS", resp.getBody().jsonPath()
							.get("contractInfoSummary.contractInfo.enrollmentInfo.employmentStatus"));
					actual_data.put("PLAN_CODE",
							resp.getBody().jsonPath().get("contractInfoSummary.planInfo[" + start + "].planCode"));
					actual_data.put("PLAN_CODE_DESC", resp.getBody().jsonPath()
							.get("contractInfoSummary.planInfo[" + start + "].planCodeDescription"));
					actual_data.put("ADDRESS_TYPE",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].addressType"));
					actual_data.put("ADDR_LINE1",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].street1"));
					actual_data.put("ADDR_LINE2",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].street2"));
					actual_data.put("CITY",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].city"));
					actual_data.put("ADDR_STATE_ID",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].state"));
					actual_data.put("ZIP_CODE",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].zipCode"));
					actual_data.put("COUNTRY",
							resp.getBody().jsonPath().get("contractInfoSummary.addresses[" + start + "].countryName"));

					Set s1 = actual_data.keySet();
					key.addAll(s1);

					verifyFormattedDataFromDB(
							"SELECT SUBSCRIBER_ID,PLAN_CODE,PLAN_CODE_DESC,EMP_STATUS,TO_CHAR(OPTION_EFF_DATE , 'YYYY-MM-DD') as OPTION_EFF_DATE,ADDRESS_TYPE,\r\n"
									+ "ADDR_LINE1,ADDR_LINE2,CITY,ADDR_STATE_ID,ZIP_CODE,COUNTRY FROM \r\n"
									+ "FUSI_MSTR.fepcs_membership_api_vw where subscriber_id =\'"
									+ testdata.get("contractID").toString().toUpperCase(Locale.ROOT)
									+ "\' and DEP_NUM = 01",
							key, actual_data, api);

				}

			}
		}  
		else {

			if (resp.getBody().jsonPath().get("body").toString().equalsIgnoreCase("Duplicate - Already exist")
					|| resp.getBody().jsonPath().get("body").toString().equalsIgnoreCase("New - Does not exist")) {

				actual_data.put("result", "Y");
				key.add("result");

				verifyFormattedDataFromDB("SELECT FUSI_MSTR.DOC_CTRL_NBR_SEARCH(\'" + testdata.get("doc_ctrl_nbr")
						+ "\') as result FROM DUAL", key, actual_data, api);

			} else
				assert 1 == 0;
		}
	}

}
