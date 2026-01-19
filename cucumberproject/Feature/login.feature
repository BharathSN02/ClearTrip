Feature: Flight Search on Cleartrip

  Scenario: Search for oneway flights
    Given user navigate to Cleartrip home page
    When user enter <origin> and <destination>
    And user select a departure date
    And user click on the search button
    Then user should see available flight results
    
    
    Examples:
| origin| destination|
| Trivandrum | Bengaluru |
| Chennai | New Delhi |