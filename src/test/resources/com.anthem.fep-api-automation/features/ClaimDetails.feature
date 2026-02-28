@ClaimDetails
Feature: Claim Details

  Scenario: 1 Claim Details with pageNumber, contractID, patientFirstName, providerId, state, taxId, serviceFromDate, serviceToDate, offset for  Test Case ID: TC-98671
    Given I read testdata for the test case "TC626"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 2 Claim Details with contractID, npi, patientFirstName, serviceFromDate, serviceToDate, state, taxId for  Test Case ID: TC-98674
    Given I read testdata for the test case "TC627"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 3 Claim Details with claimNumber, pageNumber, contractID, patientFirstName, npi, providerId, state, taxId, serviceFromDate, serviceToDate, offset for Test Case ID:  TC-98675 
    Given I read testdata for the test case "TC628"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 4 Claim Details with claimSource, contractID, patientFirstName, providerId, state, taxId, serviceFromDate, serviceToDate for Test Case ID: TC-98678 
    Given I read testdata for the test case "TC629"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 5 Claim Details with contractID, patientFirstName, npi, state, taxId, serviceFromDate, serviceToDate, offset For Test Case ID: TC-98680
    Given I read testdata for the test case "TC630"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 6 Claim Details with pageNumber, contractID, patientFirstName, npi, providerId, denialCodes, state, taxId, serviceFromDate, serviceToDate for Test Case ID: TC-98683 
    Given I read testdata for the test case "TC631"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 7 Claim Details with claimNumber, pageNumber, contractID, patientFirstName, npi, providerId, state, taxId, serviceFromDate, serviceToDate, offset for Test case ID:  TC-98686
    Given I read testdata for the test case "TC632"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 8 Claim Details with pageNumber, dispositionCode, contractID, patientFirstName, npi, state, planType, taxId, serviceFromDate, serviceToDate, offset Test Case ID: TC-98690 
    Given I read testdata for the test case "TC633"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 9 Claim Details with totalChargeAmount, contractID, patientFirstName, npi, providerId, state, taxId, serviceFromDate, serviceToDate for Test case ID:  TC-98693
    Given I read testdata for the test case "TC634"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 10 Claim Details with contractID, patientFirstName, npi, state, revenueCodes, taxId, serviceFromDate, serviceToDate Test Case ID: TC-98696
    Given I read testdata for the test case "TC635"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 11 Claim Details with Mandatoryfields,claimNmbr,ClaimSource with providerId 
    Given I read testdata for the test case "TC636"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 12 Claim Details with contractID, patientFirstName, npi, providerId, denialCodes, state, taxId, serviceFromDate, serviceToDate with Test case ID: TC-98677
    Given I read testdata for the test case "TC637"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 13 Claim Details with claimNumber, dispositionCode, contractID, patientFirstName, npi, providerId, diagnosisCodes, state, revenueCodes, planType, taxId, serviceFromDate, serviceToDate Test Case ID: TC-98673 
    Given I read testdata for the test case "TC638"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 14 Claim Details with claimNumber, claimSource, pageNumber, dispositionCode, contractID, patientFirstName, npi, providerId, state, planType, taxId, serviceFromDate, serviceToDate, offset for Test CaseID: TC-98676
    Given I read testdata for the test case "TC639"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 15 Claim Details with pageNumber, contractID, patientFirstName, providerId, procedureCodes, state, taxId, serviceFromDate, serviceToDate, offset in request body For Test case ID: TC-98679
    Given I read testdata for the test case "TC642"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 16 Claim Details claimNumber, claimSource, totalChargeAmount, dispositionCode, contractID, patientFirstName, npi, providerId, denialCodes, diagnosisCodes, procedureCodes, state, revenueCodes, planType, taxId, serviceFromDate, serviceToDate for Test case ID : TC-98684 
    Given I read testdata for the test case "TC643"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 17 Claim Details with dispositionCode, contractID, patientFirstName, providerId, diagnosisCodes, state, planType, taxId, serviceFromDate, serviceToDate For Test CaseId:  TC-98688 
    Given I read testdata for the test case "TC644"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 18 Claim Details with mandatory,procedure,revenue and npi for Test CaseID: TC-98692
    Given I read testdata for the test case "TC645"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 19 Claim Details with mandatory,claimSource,denial,procedure,amountcharge with  providerId,npi for Test Case ID: TC-98695
    Given I read testdata for the test case "TC646"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 20 Claim Details with Random Value for Test Case ID: TC-98698
    Given I read testdata for the test case "TC640"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 21 Claim Details with out Mandatory Fields for Test caseID TC-98681 
    Given I read testdata for the test case "TC641"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Details"

  Scenario: 22 Claim Details with invalid input for Mandatory Fields 
    Given I read testdata for the test case "TC647"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Details"

  Scenario: 23 Claim Details with EmptyBody Test Case ID: TC-98689
    Given I read testdata for the test case "TC648"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Details"

  Scenario: 24 Claim Details with mandatoryfields without npi,providerId for Test Case ID: TC-98691 
    Given I read testdata for the test case "TC649"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
     Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 25 Claim Details with mandatoryfields and codes as invalid request For Test case ID:  TC-98790  
    Given I read testdata for the test case "TC650"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"

  Scenario: 26 Claim Details with mandatoryfields and remaining parameters as invalid request For Test Case ID: TC-98789
    Given I read testdata for the test case "TC651"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Details"

  Scenario: 27 Claim Details with Unrecognised field for Test Case ID: TC-98694 
    Given I read testdata for the test case "TC652"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Claim Details"
  
  Scenario: 28 Claim Details for accident date for Professional claim type for Test Case ID: TC-98682 
    Given I read testdata for the test case "TC806"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"
   
   Scenario: 29 Claim Details for accident date for facility claim type for Test Case ID: TC-98687
    Given I read testdata for the test case "TC807"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Claim Details API"
