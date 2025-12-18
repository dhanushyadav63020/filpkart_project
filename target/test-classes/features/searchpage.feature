Feature:To validate the Filpkart application 
Background:
Given Launch the filpkart application
When close the popup
Then It should navigate to the home page

Scenario: To validate the search functionality
Given User enter the text in the search feild
When Clicks the search button
Then It should navigate to the search result page and displayed the relevent detailes
And Select minimum and maximum Amount
And Select the brand
And Select the ram
And Select the battery capacity
Then It should display the relavant result
