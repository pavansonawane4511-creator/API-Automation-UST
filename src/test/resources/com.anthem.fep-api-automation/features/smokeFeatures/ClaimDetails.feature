@ClaimDetails
Feature: Claim Details

  Scenario: 1 Claim Details with pageNumber, contractID, patientFirstName, providerId, state, taxId, serviceFromDate, serviceToDate, offset for  Test Case ID: TC-98671
    Given I read testdata for the test case "TC626"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
   

  Scenario: 2 Claim Details with contractID, npi, patientFirstName, serviceFromDate, serviceToDate, state, taxId for  Test Case ID: TC-98674
    Given I read testdata for the test case "TC627"
    Given I setup basepath for "Claim Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Details API"
    Then I verify the Status Code of the API against "200"
   