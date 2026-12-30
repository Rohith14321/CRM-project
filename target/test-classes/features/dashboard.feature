Feature: To verify the functionality of dashboard


@dashboard
Scenario: To verify the functionality of dashborad module 
      #Given user launches the CRM website and login 
      Then user validates the dashboard module is redirected
      Then user validates closed one revenue
      Then user validates active pipeline values
      Then user validates win rate
      Then user validates Avg Sales Cycle 
      Then user validates Yearly Revenue Trend vs Target
      Then user validates Pipeline Value by Stage
      And user click Kanban element
      Then user validates the redirected kanban page
      Then user validates Top AI High-Intent Leads
      And user clicks View All button
      Then user validates the redirected All button page
      Then user validates Actionable Tasks Today
      And user clicks Tasks Hub
      Then user validates the redirected Tasks hub page      
      
      