Feature:

  @SmokeTest
  Scenario:

    Given I set variable
      | var.username | testuser |
      | var.password | ${funct.randomNum(5)} |

    Given I print variable
      | Printing ==> ${var.username} |
      | pass ==> ${var.password} |

    Given I validate and save variable
      | validate | ${var.username} | testuser |
      | save     | var.requestId   | 12345    |