Feature: Spotify App Automation
 
  Scenario: Create playlist and add 5 Taylor Swift songs
    Given user is on Spotify home screen
    When user creates a new playlist named "Taylor Swift Automation"
    And user adds 5 Taylor Swift songs to the playlist
    Then playlist should be created successfully
   
   Scenario: Like a song from search
   	 Given user is on Spotify home screen 
   	 When user clicks on search tab
   	 And user searches for song "Kill Bill"
   	 And user selects the song from search results
   	 And user expands the song player
   	 And user adds the song to liked songs
     
   Scenario: Search for an artist 
   	 Given user is on Spotify home screen
  	 When user clicks on search tab
  	 And user searches for artist "Billie Eilish"
  	 Then artist results should be displayed
     
   Scenario: Navigate between bottom tabs
  	Given user is on Spotify home screen
  	When user clicks on search tab
  	Then Search screen should be displayed
  	When user clicks on Your Library tab
  	Then Library screen should be displayed
	
   Scenario: Play a song from search results
  	Given user is on Spotify home screen
  	When user clicks on search tab
  	And user searches for song "Prisoner"
  	And user selects the first song
  	Then song should start playing
  	 
   Scenario: Delete a song from the playlist
  	Given user is on Spotify home screen
  	And user opens the playlist "Taylor Swift Automation"
  	When user deletes a song from the playlist
  	Then the song should be deleted successfully from the playlist
  	
   Scenario: Pause and resume playback
    Given user plays a song from search
    When user pauses the song
    And user resumes the song
    Then song should continue playing


