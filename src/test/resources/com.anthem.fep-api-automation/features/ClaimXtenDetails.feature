@ClaimXtenDetails
Feature: ClaimXten Details

  Scenario: 1 ClaimXten Details with claimStatus, patientDob, pageNumber, contractID, memberID, patientFirstName, planType, serviceFromDate, serviceToDate, offset For TC-99000 
    Given I read testdata for the test case "TC708"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 2 ClaimXten Details with claimStatus, patientDob, pageNumber, contractID, patientFirstName, serviceFromDate, offset for TC-99002 
    Given I read testdata for the test case "TC709"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 3 ClaimXten Details claimStatus, patientDob, contractID, memberID, patientFirstName, planType, serviceFromDate, offset for TC-99003 
    Given I read testdata for the test case "TC710"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 4 ClaimXten Details with claimStatus, patientDob, contractID, patientFirstName, planType, serviceFromDate for TC-99005
    Given I read testdata for the test case "TC711"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 5 ClaimXten Details with claimStatus, patientDob, contractID, patientFirstName, serviceFromDate, serviceToDate TC-99008 
    Given I read testdata for the test case "TC773"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 6 ClaimXten Details with claimStatus, patientDob, pageNumber, contractID, memberID, patientFirstName, planType, serviceFromDate, serviceToDate, offset TC-99071
    Given I read testdata for the test case "TC712"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 7 ClaimXten Details with Mandatory fields TC-99072 
    Given I read testdata for the test case "TC713"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 8 ClaimXten Details with MemberID  TC-99073 
    Given I read testdata for the test case "TC714"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 9 ClaimXten Details with PlanType for TC-99000
    Given I read testdata for the test case "TC715"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 10 ClaimXten Details with ServiceToDate for TC-99008
    Given I read testdata for the test case "TC774"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 11 ClaimXten Details with RandomValue  TC-99073 
    Given I read testdata for the test case "TC716"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimXten Details API"

  Scenario: 12 ClaimXten Details with Empty Body  TC-99075 
    Given I read testdata for the test case "TC717"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 13 ClaimXten Details with Mandatory fields as Invalid Request TC-99076
    Given I read testdata for the test case "TC718"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 14 ClaimXten Details with Optional as invalid Request  TC-99079
    Given I read testdata for the test case "TC719"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 15 ClaimXten Details with Unrecognized Field  TC-99077
    Given I read testdata for the test case "TC720"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 16 ClaimXten Details with DOB as Invalid  TC-99257
    Given I read testdata for the test case "TC721"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 17 ClaimXten Details with ContractID as Invalid TC-99258 
    Given I read testdata for the test case "TC722"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 18 ClaimXten Details with Firstname as Invalid  TC-99259 
    Given I read testdata for the test case "TC723"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 19 ClaimXten Details with ServicefromDate as invalid TC-99261 
    Given I read testdata for the test case "TC726"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 20 ClaimXten Details with ServiceToDate as invalid TC-99262
    Given I read testdata for the test case "TC727"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"

  Scenario: 21 ClaimXten Details without Mandatory Fields TC-99078
    Given I read testdata for the test case "TC728"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimXten Details"
