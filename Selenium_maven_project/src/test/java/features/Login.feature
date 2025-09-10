Feature: Login functionality

  Scenario Outline: User logs in with different credentials
    Given the user is on the login page
    When the user enters username "<username>" and password "<password>"
    And clicks the login button
    Then the user should be redirected to the account "<username>"

    Examples:
      | username         | password   |
      | abc@gmail.com    | 12345679   |
      | xyz@gmail.com    | pass123    |
