@ClaimSearch
Feature: Claim search Details

  Scenario: 1 Claim Search with ClaimNumber and DispositionCode for TC-98845
    Given I read testdata for the test case "TC347"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 2 Claim Search with ClaimNumber and Npi for TC-98846 
    Given I read testdata for the test case "TC348"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 3 Claim Search with ClaimNumber and PlanType for TC-98847
    Given I read testdata for the test case "TC350"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 4 Claim Search with ContractID,Service from and ToDate and ProviderId for TC-98848 
    Given I read testdata for the test case "TC351"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 5 Claim Search with ClaimNumber and ServiceFromDate for TC-98849
    Given I read testdata for the test case "TC352"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 6 Claim Search ClaimNumber and Totalcharge for TC-98850 
    Given I read testdata for the test case "TC341"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"


  Scenario: 7 Claim Search ClaimNumber,ContractID,npi,PatientName and Plantype for TC-98851
    Given I read testdata for the test case "TC355"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"

  Scenario: 8 Claim Search with Empty Body for TC-98837
    Given I read testdata for the test case "TC359"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 9 Claim Search with only ProviderID for TC-98852 
    Given I read testdata for the test case "TC360"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 10 Claim Search with State,Tax,ServiceDate and TotalAmount input as Invalid TC-98860 
    Given I read testdata for the test case "TC362"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 11 Claim Search with NPI,Patientname and Plan input as Invalid for Test Case ID: TC-98855 
    Given I read testdata for the test case "TC363"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 12 Claim Search with ClaimNumber,Procedure and Revenue input as Invalid for TC-98856 
    Given I read testdata for the test case "TC364"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 13 Claim Search with all parameters input as Invalid TC-98857 
    Given I read testdata for the test case "TC365"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"

  Scenario: 14 Claim Search with ClamNBR and ServiceToDate TC-98858 
    Given I read testdata for the test case "TC568"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Search"
    
    Scenario: 15 Claim Search with ClaimNumber, patientFirstName and DispositionCode  TC-98859 
    Given I read testdata for the test case "TC570"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Search API"
