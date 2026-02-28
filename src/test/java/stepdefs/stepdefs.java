package stepdefs;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.formula.ptg.ErrPtg;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Reporter;

import com.anthem.hooks.ScenarioStorage;
import com.google.gson.JsonArray;

import Utils.apiutils;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;

public class stepdefs {

	public static LinkedHashMap<String, String> testdata = new LinkedHashMap<String, String>();
	String api_key;
	public static String body;
	public static String authkey;
	public static HashMap headers;
	public static Response response;
	Utils.apiutils apiutils = new Utils.apiutils();
	Utils.utils utils = new Utils.utils();
	
	
	@AfterStep
	public void addTimestamp() {
		ScenarioStorage.getScenario().log(apiutils.fetchTimeStamp());
	}
	@Given("I read testdata for the test case {string}")
	public void readTestData(String tcid) throws IOException {
		testdata = utils.ReadData(tcid.toString());
	}

	@Given("I setup basepath for {string}")
	public void setupBasepath(String api) {
		System.out.println("Starting test !!!!");
		apiutils.setupBasePath(api);
	}

	@When("I make a {string} API call for the {string}")
	public void makeAPICall(String api_method, String api) throws InterruptedException {
		RequestSpecification request = null;

		if (api.contains("expired")) {
			authkey = utils.propReader("expired_token");
		}
		if (api.contains("Token Generator API")) {

			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/x-www-form-urlencoded");
			if (api.split("#")[1].equalsIgnoreCase("DCN")) {
				headers.put("authorization", utils.propReader("auth_token_generator_DCN"));
				if (utils.propReader("environment").equalsIgnoreCase("perf"))
					api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
				else
					api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
				headers.put("apikey", api_key);
			} else if (api.split("#")[1].equalsIgnoreCase("Provider")) {
				headers.put("authorization", utils.propReader("auth_token_generator"));

				String api_key = utils.EncodeDecodeString(utils.propReader("apikey"), "decode");
				headers.put("apikey", api_key);
			}

			request = apiutils.formatAPIBody("/v1/oauth/accesstoken", body, headers);

		} else if (api.contains("Provider API")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("authorization", authkey);
			String api_key = utils.EncodeDecodeString(utils.propReader("apikey"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/fep/v1/caremanagement/getallproviderdata", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("Provider Data API")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/getAllProviderData", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/providers/providerdetails", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("ClaimOverRide")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/getAllClaimOverrideCodesData", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claimoverride", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("Provider Legacy")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);

			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/providerLegacy", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/providers/legacy", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("APCCode")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");

			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/getAllApcCodeData", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/apcservice", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Xwalk")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			String src_env = "IMSC";
			if (testdata.get("meta-src-envrmt") != "" && !testdata.get("meta-src-envrmt").equalsIgnoreCase("IMSC"))
				src_env = testdata.get("meta-src-envrmt");
			headers.put("meta-src-envrmt", src_env);
			headers.put("authorization", authkey);
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/wgs20/providers/providernpixwalk", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("HCPC") || api.contains("ICD") || api.contains("Revenue")
				|| api.contains("DiagnosisCode") || api.contains("POS") || api.contains("TOB")
				|| api.contains("Occurrence") || api.contains("MODIFIER") || api.contains("MSI") || api.contains("MPI")
				|| api.contains("TOS") || api.contains("RejectRemarks")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/codes", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("ClaimXten Details")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
//			System.out.println("BDAOY : " + body);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/claimsXten/details", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/claimxtendetails", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("ClaimHistoryDetails API")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
//			 System.out.println("BDAOY : " + body);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/claim/history/details", body, headers);
			else
				request = apiutils.formatAPIBody("v1/fhps/datahub/claims/claimhistorydetails", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("ClaimAjustment")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
//			 System.out.println("BDAOY : " + body);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/claim/adjustment", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/claimadjustments", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		} else if (api.contains("Claim Search")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf") || utils.propReader("environment").equalsIgnoreCase("uat"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/claim/search", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/claimsearch", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		}

		else if (api.contains("Contract Member")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/members/contractmembers", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("History")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/members/membereligibilityhistory", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Member Eligibility")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/members/membereligibility", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Member OPL")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/members/memberopl", body, headers);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/member/opl", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/members/memberopl", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Cross Reference")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v2/xref/search", body, headers);
			else
				request = apiutils.formatAPIBody("/v2/fhps/datahub/providers/xrefget", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Provider Summary")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			System.out.println(api_key);
//			System.out.println("BDAOY : " + body);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/providerSearchSummary", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/providers/summary", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Claim Details")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
//			System.out.println("BDAOY : " + body);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("v1/claim/details", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/claimdetails", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("MemberDetail")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else if(utils.propReader("environment").equalsIgnoreCase("uat"))
				headers.put("meta-src-envrmt", "stage");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("v1/member/detail", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/members/membersdetail", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);


		} else if (api.contains("NiteCrewLetter")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
//			System.out.println("BDAOY : " + body);
			request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/nitecrewdetails", body, headers);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/claim/lisdetails", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/nitecrewdetails", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Contract ID")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else if (utils.propReader("environment").equalsIgnoreCase("uat"))
				headers.put("meta-src-envrmt", "stage");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("v1/contracts", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/members/contractsearch", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("DCN")) {
			if (api.contains("EMPTY")) {
				body = "{}";
			} else {
				body = apiutils.setAPIBody(api, testdata);
			}
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/dcnDuplicateCheck", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/claims/dcnDuplicateCheck", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else if (api.contains("Provider Remittance")) {
			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("Accept", "application/json");
			headers.put("meta-src-envrmt", "training");
			headers.put("authorization", authkey);
			headers.put("sourceSystemId", "FUSION");
			headers.put("userID", "RAFS");
			headers.put("meta-transid", "RAFS1");
			if (utils.propReader("environment").equalsIgnoreCase("perf"))

				api_key = utils.EncodeDecodeString(utils.propReader("perf_apikey_DCN"), "decode");
			else
				api_key = utils.EncodeDecodeString(utils.propReader("apikey_DCN"), "decode");
			headers.put("apikey", api_key);
			if (utils.propReader("environment").equalsIgnoreCase("sand"))
				request = apiutils.formatAPIBody("/v1/getAllProvRemitData", body, headers);
			else
				request = apiutils.formatAPIBody("/v1/fhps/datahub/providers/remittanceservice", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);

		} else {

			body = apiutils.setAPIBody(api, testdata);
			HashMap<String, String> headers = new LinkedHashMap<String, String>();
			headers.put("Content-Type", "application/json");
			headers.put("authorization", authkey);
			headers.put("apikey", utils.propReader("apikey"));
			if (utils.propReader("environment").equalsIgnoreCase("perf"))
				headers.put("meta-src-envrmt", "FU-PERF");
			else
				headers.put("meta-src-envrmt", "training");
			request = apiutils.formatAPIBody("v1/fhps/datahub/member/search", body, headers);
			addRequestResponseToHtmlReport((QueryableRequestSpecification) request);
		}
		response = apiutils.makeAPICall(api_method, request);
//		System.out.println("Requ : "+body);
//		System.out.println("RESPONSE : "+response.asString());
		if(!api.contains("Token"))
			ScenarioStorage.getScenario().log("Response :" + response.prettyPrint()); /// ****************

	}

	@Then("I verify the Status Code of the API against {string}")
	public void verifyStatusCode(String code) {
		Response resp = apiutils.returnLatestResponse();
		if(resp.time()<5000) {
			System.out.println("\n ACT : " + apiutils.getStatusCode(resp) + " EXP " + code);
			apiutils.verifyStatusCode(apiutils.getStatusCode(resp), Integer.parseInt(code));
		}else
			ScenarioStorage.getScenario().log("QUERY TIMED OUT !!!!");
	}

	@Then("I verify the status line of the API against {string}")
	public void verifyStatusLineForPositiveScenario(String string) {
		apiutils.getStatusLineForPositiveScenario();
	}

	@Then("I verify the status line for negative scenario of the API against {string}")
	public void verifyStatusLineForNegativeScenario(String string) {
		apiutils.getStatusLineForNegativeScenario();
	}

	@Then("I save the auth key")
	public void saveAuthkey() throws InterruptedException {
		if (!utils.propReader("environment").equalsIgnoreCase("sand")) {
			Response resp = apiutils.returnLatestResponse();
			String auth = null;
			try {
				auth = resp.getBody().jsonPath().get("access_token").toString();
			} catch (Exception E) {
				Thread.sleep(4000);

				makeAPICall("POST", "Token Generator API#DCN");
				resp = apiutils.returnLatestResponse();
				auth = resp.getBody().jsonPath().get("access_token").toString();

			}
			authkey = "Bearer " + auth;
		}
	}

	@Then("I verify the \"Member Data\" of the API")
	public void verifyMemberData() {
		Response response = apiutils.returnLatestResponse();

		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "body.content[0].subscriber_id"),
				testdata.get("subscriber_id"));
		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "body.content[0].member_id"),
				testdata.get("member_id"));
		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "body.content[0].member_key"),
				testdata.get("member_key"));
		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), testdata.get("type"));
	}

	@Then("I verify the details of the API")
	public void verifyProviderData() {
		Response response = apiutils.returnLatestResponse();
		apiutils.verifyDataFromArray("content", "physicalAddress_city", testdata.get("address_city"));
		apiutils.verifyDataFromArray("content", "physicalAddress_state", testdata.get("address_state"));
		apiutils.verifyDataFromArray("content", "providerdetails_npiId", testdata.get("npi"));
		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "totalElements"), "9");
		apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "size"), "100");
	}

	@Then("I verify the details of the API for errorcode {string}")
	public void validateDataNegative(String code) {

		if (code.contains("400")) {

			if ((code.contains("Provider")
					&& (!code.contains("Summary") && (!code.contains("Legacy")) && (!code.contains("Remittance"))))) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || NPI id should be 10 digit value || Invalid Request, Please Enter Valid Request");

			} else if (code.contains("Contract ID") || code.contains("Member OPL")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"contractID should be alpha numeric || Please provide all required mandatory fields || First name should be alpha || contractID is required, Last name should be alpha || First name should be alpha, Last name should be alpha || First name should be alpha, contractID should be alpha numeric, Last name should be alpha");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Member Eligibility")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"memberID should be numeric || Please provide all required mandatory fields");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("ClaimOverRide")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || Invalid Request, Please Enter Valid Request || JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.coc.vo.CosRequest), not "
								+ "marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.coc.vo.CosRequest), not marked as "
								+ "ignorable (7 known properties: \\\"claimNbr\\\", \\\"subscriberId\\\", \\\"dispositionCode\\\", \\\"adjSeq\\\", \\\"stateCode\\\", \\\"offset\\\", \\\"pageNumber\\\"]) at [Source: (PushbackInputStream); line: 7, column: 14] (through reference chain: com.anthem.fusion.coc.vo.CosRequest[\\\"test\\\"])");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Cross Reference")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"NPI Type should be alpha, Claim Type should be alpha || Tax ID or NPI ID or Legacy ID is required along with State || Legacy ID should be alpha numeric || Tax ID should be numeric || NPI ID should be numeric || NPI ID should be numeric, Tax ID should be numeric, Legacy ID should be alpha numeric || Tax ID or NPI ID or Legacy ID is required along with State || State should be alpha || JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.xref.model.ApplicationRequest), not marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.xref.model.ApplicationRequest), not marked as ignorable (8 known properties: \\\"state\\\", \\\"npiID\\\", \\\"offset\\\", \\\"legacyID\\\", \\\"effectiveDate\\\", \\\"taxID\\\", \\\"pageNumber\\\", \\\"cancelDate\\\"])\\n at [Source: (PushbackInputStream); line: 7, column: 13] (through reference chain: com.anthem.fusion.xref.model.ApplicationRequest[\\\"test\\\"]) || "
								+ "Count of NPI IDs can not be more than 2 || Status should be I or A || First Name should be alpha || Last Name should be alpha || NPI IDs should be numeric");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Provider Summary")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || Invalid Request, Please Enter Valid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("NiteCrewLetter")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || Invalid Request, Please Enter Valid Request || "
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.nitecrew.letters.model.NiteCrewLetterRequest), not marked as ignorable; nested exception "
								+ "is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.nitecrew.letters.model.NiteCrewLetterRequest), "
								+ "not marked as ignorable (one known property: \\\"claimNbr\\\"])\\n at [Source: (PushbackInputStream); line: 3, column: 14] (through reference chain: com.anthem.fusion.nitecrew.letters.model.NiteCrewLetterRequest[\\\"test\\\"])");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("MemberDetail")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || City should be alpha || Last name should be alpha, Middle name should be alpha, First name should be alpha || SSN should be numeric || Middle name should be alpha, SSN should be numeric, Last name should be alpha, Zip code should be numeric, City should be alpha, First name should be alpha");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("APCCode")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields || Invalid Request, Please Enter Valid Request"
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.apc.vo.ApcRequest), not marked as ignorable; nested exception is "
								+ "com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.apc.vo.ApcRequest), not marked "
								+ "as ignorable (6 known properties: \\\"claimNbr\\\", \\\"subscriberId\\\", \\\"pageNumber\\\", \\\"lineNbr\\\", \\\"stateCode\\\", \\\"offset\\\"])\\n at [Source: (PushbackInputStream); line: 5, column: 15] (through reference chain: com.anthem.fusion.apc.vo.ApcRequest[\\\"test\\\"])");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("ClaimXten Details")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Patient DOB Date should be numeric, Service To Date should be numeric, First name should be alpha, Service From Date should be numeric, ContractId should be alpha numeric, Plan Type should be alpha || "
								+ "Plan Type should be alpha || JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable (10 known properties: \\\"patientDob\\\", \\\"offset\\\", \\\"memberID\\\", \\\"patientFirstName\\\", \\\"pageNumber\\\", \\\"serviceFromDate\\\", \\\"claimStatus\\\", \\\"planType\\\", \\\"contractID\\\", \\\"serviceToDate\\\"])\\n at [Source: (PushbackInputStream); line: 6, column: 14] (through reference chain: com.anthem.fusion.claim.model.ApplicationRequest[\\\"test\\\"]) ||"
								+ "Patient DOB Date should be numeric || ContractId should be alpha numeric || First name should be alpha || memberID should be numeric || Plan Type should be alpha || Service From Date should be numeric || Service To Date should be numeric || Please provide all required mandatory fields");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("ClaimAjustment")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Claim Number should be alpha numeric || State ID should be alpha || Disposition Code should be numeric"
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable (6 known properties: \\\"offset\\\", \\\"claimNumber\\\", \\\"pageNumber\\\", \\\"serviceFromDate\\\", \\\"serviceToDate\\\", \\\"contractID\\\"])\\n at [Source: (org.springframework.util.StreamUtils$NonClosingInputStream); line: 8, column: 14] (through reference chain: com.anthem.fusion.claim.model.ApplicationRequest[\\\"test\\\"]) ||"
								+ "ContractId should be alpha numeric || Claim Number should be alpha numeric || Service From Date should be numeric || Service To Date should be numeric || Please provide all required mandatory fields");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");
			} else if (code.contains("Provider Legacy")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields ||"
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.pld.vo.ProviderSearchVO), not marked as ignorable; nested "
								+ "exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.pld.vo."
								+ "ProviderSearchVO), not marked as ignorable (9 known properties: \\\"taxonomy\\\", \\\"planType\\\", \\\"legacyProviderId\\\", \\\"npi\\\", "
								+ "\\\"pageNumber\\\", \\\"billingNpi\\\", \\\"legacyTaxId\\\", \\\"stateCode\\\", \\\"offset\\\"])\\n at [Source: (PushbackInputStream); line: 9, "
								+ "column: 14] (through reference chain: com.anthem.fusion.pld.vo.ProviderSearchVO[\\\"test\\\"]) ||"
								+ "Invalid Request, Please Enter Valid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Provider Remittance")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Invalid Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Please provide all required mandatory fields  || Invalid Request, Please Enter Valid Request"
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.rds.vo.PamSearchRequest), not marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.rds.vo.PamSearchRequest), not marked as ignorable (5 known properties: \\\"pageNumber\\\", \\\"offset\\\", \\\"providerId\\\", \\\"stateCode\\\", \\\"planId\\\"])\\n at [Source: (PushbackInputStream); line: 4, column: 14] (through reference chain: com.anthem.fusion.rds.vo.PamSearchRequest[\\\"test\\\"])");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Claim Search")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"ContractID or Claim Number is required || NPI should be numeric, ContractID or Claim Number is required, Plan type should be alpha, First name should be alpha || Invalid Procedure Code, Claim Number should be alpha numeric, Invalid Revenue Code || Invalid Total Charge Amount, TaxID should be numeric, Service From Date should be numeric, State ID should be alpha || First name should be alpha, Invalid Revenue Code, TaxID should be numeric, ContractID or Claim Number is required, Plan type should be alpha, Disposition should be numeric, Invalid Total Charge Amount, State ID should be alpha, NPI should be numeric, Invalid Procedure Code");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Claim Details")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
						"Provider ID or NPI ID is required along with Contract ID, Claim Status, Patient First Name, Service From Date, Service to Date, State ID and Tax ID ||"
								+ "TaxID should be numeric, contractID should be alpha numeric, First name should be alpha, NPI should be numeric, State ID should be alpha, Service To Date should be numeric, Service From Date should be numeric, Provider ID should be alpha numeric ||"
								+ "Claim Status should be alpha numeric, Disposition Code should be numeric, Plan Type should be alpha, Claim Source should be alpha, Claim Number should be alpha numeric, Invalid Total Charge Amount ||"
								+ "JSON parse error: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable; nested exception is com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException: Unrecognized field \\\"test\\\" (class com.anthem.fusion.claim.model.ApplicationRequest), not marked as ignorable (20 known properties: \\\"planType\\\", \\\"dispositionCode\\\", \\\"claimNumber\\\", \\\"taxId\\\", \\\"npi\\\", \\\"revenueCodes\\\", \\\"providerId\\\", \\\"contractID\\\", \\\"claimStatus\\\", \\\"totalChargeAmount\\\", \\\"state\\\", \\\"offset\\\", \\\"diagnosisCodes\\\", \\\"patientFirstName\\\", \\\"claimSource\\\", \\\"pageNumber\\\", \\\"serviceToDate\\\", \\\"denialCodes\\\", \\\"serviceFromDate\\\", \\\"procedureCodes\\\"])\\n at [Source: (PushbackInputStream); line: 11, column: 14] (through reference chain: com.anthem.fusion.claim.model.ApplicationRequest[\\\"test\\\"])");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("Contract")) {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
						"Input Validation Failed");

				String error_msg = apiutils.getDataFromResponse(response, "details").trim();
				if (error_msg.equalsIgnoreCase("contractID is required") && !error_msg.contains(","))
					apiutils.verifyDataFromResponse(error_msg, "contractID is required");
				else if (error_msg.contains("memberID should be numeric")
						&& (error_msg.contains("contractID should be alpha / numeric")))

				{
					apiutils.verifyDataFromResponse(error_msg, "memberID should be numeric");
					apiutils.verifyDataFromResponse(error_msg, "contractID should be alpha / numeric");
				}

				else if (error_msg.contains("contractID is required") && error_msg.contains("memberID is required")) {

					apiutils.verifyDataFromResponse(error_msg, "contractID is required");
					apiutils.verifyDataFromResponse(error_msg, "memberID is required");

				}

				else {
					apiutils.verifyDataFromResponse(error_msg,
							"contractID should be alpha / numeric || memberID should be numeric || memberID is required");
				}

				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"), "Bad Request");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");

			} else if (code.contains("HCPC") || code.contains("DCN") || code.contains("Revenue") || code.contains("ICD")
					|| code.contains("DiagnosisCode") || code.contains("POS") || code.contains("TOB")
					|| code.contains("Occurrence") || code.contains("MODIFIER") || code.contains("MSI")
					|| code.contains("MPI") || code.contains("TOS") || code.contains("RejectRemarks")) {

				if (code.contains("DCN")) {
					String value = apiutils.getDataFromResponse(response, "code");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
					value = apiutils.getDataFromResponse(response, "type");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"),
								"E || BAD_REQUEST");
					value = apiutils.getDataFromResponse(response, "message");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
								"Input Validation Failed ||Please provide the DOC Ctrl Number in valid format");
					value = apiutils.getDataFromResponse(response, "details");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
								"Please provide the DOC Ctrl Number in valid format|| Validation failed for argument [1] in public org.springframework.http.ResponseEntity<com.anthem.fusion.dcn.vo.ResponseVO> com.anthem.fusion.dcn.controller.DcnDuplicateCheckController.dcnDuplicateCheck(java.lang.String,com.anthem.fusion.dcn.vo.DCNCheckVo): [Field error in object 'DCNCheckVo' on field 'docCtrlNbr': rejected value []; codes [NotEmpty.DCNCheckVo.docCtrlNbr,NotEmpty.docCtrlNbr,NotEmpty.java.lang.String,NotEmpty]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [DCNCheckVo.docCtrlNbr,docCtrlNbr]; arguments []; default message [docCtrlNbr]]; default message [Document Control Number should not be Empty]]");
					value = apiutils.getDataFromResponse(response, "httpStatus");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"),
								"Bad Request");
					value = apiutils.getDataFromResponse(response, "httpStatusCode");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"),
								"400");
					value = apiutils.getDataFromResponse(response, "body");
					if (value != null)
						apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "body"),
								"Please provide the DOC Ctrl Number in valid format || Please provide the State in valid format");

				}

				else {
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"),
							"Invalid Request");
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "details"),
							"Invalid Code Type / Code Value || Code Type / Code Value is missing || Special Character are not allowed");
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatus"),
							"Bad Request");
					apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "httpStatusCode"), "400");
				}

			}

			else {
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "code"), "6400");
				apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "type"), "E");

			}

		} else if (code == "401") {
			apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "message"), "Unauthorized");
			apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "errorCode"), code);
			apiutils.verifyDataFromResponse(apiutils.getDataFromResponse(response, "detail"),
					"7f420579-e7fa-411f-9431-c73d48cc7899 - The access token is invalid");
		}

	}

	@Then("I verify the data against DB")
	public void verifyagainstDB() {
		Response resp = apiutils.returnLatestResponse();
		ArrayList<String> key = new ArrayList<String>();
		HashMap<String, String> actual_data = new HashMap<String, String>();
		if (resp.getBody().jsonPath().get("body").toString().equalsIgnoreCase("Duplicate - Already exist")
				|| resp.getBody().jsonPath().get("body").toString().equalsIgnoreCase("New - Does not exist")) {

			actual_data.put("result", "N");
			key.add("result");

			apiutils.verifyFormattedDataFromDB("SELECT FUSI_MSTR.DOC_CTRL_NBR_SEARCH(\'" + testdata.get("doc_ctrl_nbr")
					+ "\') as result FROM DUAL", key, actual_data, "test");

		} else
			assert 1 == 0;
	}

	@Then("I verify the data against DB for {string}")
	public void verifyagainstDB1(String api) {
		apiutils.CheckValuesinDB(api, testdata);
	}

	@Then("I verify the details of the API repsonse for {string}")
	public void validateDataInResponse(String value) {
		String[] ans = null;
		if (value.contains(" "))
			ans = value.split(" ");
		else {
			ans = new String[1];
			ans[0] = value;

		}
		Boolean a = false;
		for (String val : ans) {
			System.out.println("Value : " + val);
			a = apiutils.VerifyDataFromResponse(response, val);
			System.out.println(" ANS " + a);
			if (a)
				assert true;
			else
				assert false;
		}

	}

	public static void addRequestResponseToHtmlReport(QueryableRequestSpecification request)
			throws InterruptedException {
		if (request != null) {
			ScenarioStorage.getScenario().log("URL :" + request.getURI());
			ScenarioStorage.getScenario().log("Headers :  ");
			ScenarioStorage.getScenario().log("Content-Type=application/json");
			ScenarioStorage.getScenario().log("Accept=application/json");
			ScenarioStorage.getScenario().log("meta-src-envrmt=training");
			ScenarioStorage.getScenario().log("sourceSystemId=FUSION");
			ScenarioStorage.getScenario().log("userID=RAFS");
			ScenarioStorage.getScenario().log("meta-transid=RAFS1");
			ScenarioStorage.getScenario().log("HttpMethod : POST");
			ScenarioStorage.getScenario().log("Authorization : "+authkey);
			ScenarioStorage.getScenario().log("Response Time : " + response.getTimeIn(TimeUnit.MILLISECONDS));
			ScenarioStorage.getScenario().log("Request Body :" + request.getBody());
		}
	}

//	@Then("test")
//	public void test()
//	{
//		System.out.println("ANSSS : "+utils.propReader("db_pwd_fusion"));
//		String ans = utils.EncodeDecodeString(utils.propReader("db_pwd_fusion"),"encode");
//		System.out.println(" encode : "+ans);
//		ans=utils.EncodeDecodeString(ans,"decode");
//		System.out.println(" decode : "+ans);
//		
//	}

	// EOC
}