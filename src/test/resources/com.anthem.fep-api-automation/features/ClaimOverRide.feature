@ClaimOverRide
Feature: ClaimOverRide Details

  Scenario: 1 ClaimOverRide Details with all the parameters Test Case ID: TC-98810
    Given I read testdata for the test case "TC729"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 2 ClaimOverRide Details with Mandatory Fields Test Case ID: TC-98810
    Given I read testdata for the test case "TC730"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 3 ClaimOverRide Details with Mandatory Fields Test Case ID: TC-98810
    Given I read testdata for the test case "TC731"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 4 ClaimOverRide Details with Disposition Code TC-98810
    Given I read testdata for the test case "TC732"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 5 ClaimOverRide Details with Adjseq TC-98810
    Given I read testdata for the test case "TC733"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 6 ClaimOverRide Details with all the parameters Test Case ID: TC-98810
    Given I read testdata for the test case "TC734"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 7 ClaimOverRide Details with Mandatory Fields for Test Case ID: TC-98804
    Given I read testdata for the test case "TC735"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 8 ClaimOverRide Details with Mandatory Fields for Test Case ID: TC-98804
    Given I read testdata for the test case "TC736"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 9 ClaimOverRide Details with DispositionCode For Test Case ID: TC-98806 
    Given I read testdata for the test case "TC737"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 10 ClaimOverRide Details with adjseq for Test Case ID: TC-98808
    Given I read testdata for the test case "TC738"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 11 ClaimOverRide Details with Random Number for Test case ID:  TC-98800
    Given I read testdata for the test case "TC739"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimOverRide API"

  Scenario: 12 ClaimOverRide Details with EmptyBody for Test Case ID: TC-98796
    Given I read testdata for the test case "TC740"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 13 ClaimOverRide Details with StateCode is invalid request for Test Case ID: TC-98799 
    Given I read testdata for the test case "TC741"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 14 ClaimOverRide Details with ClaimNbr is invalid request for Test Case ID: TC-98801
    Given I read testdata for the test case "TC742"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 15 ClaimOverRide Details with Dispositioncode is invalid request for Test Case TC-98817 
    Given I read testdata for the test case "TC743"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 16 ClaimOverRide Details with Unrecogni field for Test case ID: TC-98813
    Given I read testdata for the test case "TC744"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 17 ClaimOverRide Details with SubcriberID is invalid request for Test Case ID: TC-98817
    Given I read testdata for the test case "TC745"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 18 ClaimOverRide Details without Mandatory field For Test Case ID: TC-98807 
    Given I read testdata for the test case "TC746"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"

  Scenario: 19 ClaimOverRide Details with Adjsec is invalid request for Test case ID: TC-98812
    Given I read testdata for the test case "TC747"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimOverRide"