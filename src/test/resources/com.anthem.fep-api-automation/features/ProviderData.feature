@ProviderData
Feature: Provider Data

  Scenario: 1 Provider Data API for StateID, PlanType and ProviderID Qtest CaseID: TC-99193 
    Given I read testdata for the test case "TC263"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 2 Provider Data API for StateID and ProviderID Qtest CaseID: TC-99198 
    Given I read testdata for the test case "TC264"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 3 Provider Data API for StateID, NPI and ProviderID Qtest CaseID: TC-99199 
    Given I read testdata for the test case "TC265"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 4 Provider Data API for StateID, NPI and ProviderID Qtest CaseID: TC-99199 
    Given I read testdata for the test case "TC266"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 5 Provider Data API for StateID, ProviderID, PlanType and TaxId Qtest CaseID: TC-99200 
    Given I read testdata for the test case "TC267"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 6 Provider Data API for StateID and TaxId Qtest CaseID: TC-99201
    Given I read testdata for the test case "TC268"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 7 Provider Data API for StateID, ProviderID, NPI and TaxId Qtest CaseID: TC-99202
    Given I read testdata for the test case "TC269"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 8 Provider Data API for StateID,ProviderID and TaxId Qtest CaseID: TC-99203 
    Given I read testdata for the test case "TC270"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 9 Provider Data API for StateID, npi and ProviderID Qtest CaseID: TC-99199 
    Given I read testdata for the test case "TC271"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 10 Provider Data API for StateID,npi, planType and ProviderID Qtest CaseID: TC-99204
    Given I read testdata for the test case "TC272"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 11 Provider Data API for StateID,npi,TaxId and ProviderID Qtest CaseID: TC-99205 
    Given I read testdata for the test case "TC273"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 12 Provider Data API for StateID,ZIP and ProviderID Qtest CaseID: TC-99206
    Given I read testdata for the test case "TC274"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 13 Provider Data API for StateID,ZIP with last four as zero and ProviderID Qtest CaseID: TC-99206
    Given I read testdata for the test case "TC275"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 14 Provider Data API for NPI input as Zero Qtest CaseID: TC-99207 
    Given I read testdata for the test case "TC315"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

 Scenario: 15 Provider Data API for With out Mandatory Fields Qtest CaseID: TC-99208 
    Given I read testdata for the test case "TC316"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

  Scenario: 16 Provider Data API for StateID and NPI input Value as seven Qtest CaseID: TC-99220 
    Given I read testdata for the test case "TC317"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

  Scenario: 17 Provider Data API for StateID and NPI input Value more than ten Qtest CaseID: TC-99224
    Given I read testdata for the test case "TC318"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

  Scenario: 18 Provider Data API for StateID as Numeric Qtest CaseID: TC-99226 
    Given I read testdata for the test case "TC319"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

  Scenario: 19 Provider Data API with ProviderID input as invalid Qtest CaseID: TC-99227
    Given I read testdata for the test case "TC320"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Data API"

 Scenario: 20 Provider Data API with TAXID input as invalid Qtest CaseID: TC-99228
    Given I read testdata for the test case "TC321"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 21 Provider Data API with ProviderID Qtest CaseID: TC-99229
    Given I read testdata for the test case "TC551"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 22 Provider Data API with npi Qtest CaseID: TC-99230 
    Given I read testdata for the test case "TC552"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 23 Provider Data API with providerID and Firstname Qtest CaseID: TC-99231 
    Given I read testdata for the test case "TC553"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 24 Provider Data API with npi and Firstname Qtest CaseID: TC-99232 
    Given I read testdata for the test case "TC554"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 25 Provider Data API with npi, taxid and stateCode Qtest CaseID: TC-99233
    Given I read testdata for the test case "TC555"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 26 Provider Data API with npi,provider and stateCode Qtest CaseID: TC-99199 
    Given I read testdata for the test case "TC557"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 27 Provider Data API with lastName and stateCode Qtest CaseID:TC-99236 
    Given I read testdata for the test case "TC558"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 28 Provider Data API with lastName and ProviderID Qtest CaseID:TC-99237 
    Given I read testdata for the test case "TC559"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 29 Provider Data API with lastName and npi Qtest CaseID: TC-99238
    Given I read testdata for the test case "TC560"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 30 Provider Data API with orgName and State Qtest CaseID: TC-99239 
    Given I read testdata for the test case "TC561"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 31 Provider Data API with orgName and ProviderID Qtest CaseID: TC-99242
    Given I read testdata for the test case "TC562"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

 Scenario: 32 Provider Data API with orgName and npi Qtest CaseID: TC-99243 
    Given I read testdata for the test case "TC563"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 33 Provider Data API with taxid,ZIP,stateID,ProviderID and npi Qtest CaseID: TC-99245 
    Given I read testdata for the test case "TC564"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 34 Provider Data API with ZIP,stateID and lastName Qtest CaseID: TC-99246 
    Given I read testdata for the test case "TC565"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 35 Provider Data API with specialityCode,stateID and providerID Qtest CaseID:  TC-99247 
    Given I read testdata for the test case "TC566"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 36 Provider Data API with specialityCode,stateID,ZIP and taxID Qtest CaseID: TC-99248
    Given I read testdata for the test case "TC567"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 37 Provider Data API with ProviderID with Medicarenumber Qtest CaseID: TC-99251
    Given I read testdata for the test case "TC682"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 38 Provider Data API with ProviderID with ProviderEff and Termdate Qtest CaseID: TC-99252
    Given I read testdata for the test case "TC683"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"

  Scenario: 39 Provider Data API with ProviderID,npi,status,billingnpi with plantype Qtest CaseID: TC-99253 
    Given I read testdata for the test case "TC684"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Data API"