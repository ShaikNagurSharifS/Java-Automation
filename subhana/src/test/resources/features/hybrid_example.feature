Feature: Hybrid BDD Automation Example

  Scenario Outline: Login and verify UI and API
    Given I open the login page
    When I login with username "<username>" and password "<password>"
    Then I should see the dashboard
    And the API should return status 200 for user "<username>"

    Examples:
      | username | password |
      | testuser | testpass |
