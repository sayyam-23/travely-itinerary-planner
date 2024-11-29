# TRAVELY

## APPLICATION FEATURES 
**What will the application do ?**
 The application will allow users to search for travel destinations and receive a curated set of local attractions, restaurants, and hidden gems. Users can create *personalized travel itineraries* by selecting from the available options and saving their favorite spots.

**Who will use it ?**
- Travel enthusiasts 
- Tourists 
- Vloggers and influencers

**Why is this project interest to you?**
 I have always been a fanatic for travelling but I have always experienced  trouble when it comes to making an itinerary , and my parents have paid a lot of expenses just to get a perfect itinerary . So this idea spoke out to me which could help the users to get a pinterest worthy itinerary . 


  ## User Stories
 - As a user, I want to be able to search for a location and view a list of popular local attractions, restaurants, and hidden gems.
 - As a user, I want to be able to  add selected attractions and restaurants to my travel itinerary.
 - As a user, I want to be able to view my complete itinerary with details like visit times and personal notes.
 - As a user, I want to be able to share my travel wishlist with friends or family, so we can plan trips together based on mutual interests.
 - As a user, I want to be able to receive real-time recommendations while traveling based on my current location.
 - As a user, I want to be able to give a rating for the tourist attractions and other places I visit.
 - As a user , I want to able to clear my list all at once.
 - As a user , I want to be able to   save and load the itenerary . 
 - As a user, I want to have the option to load a previously saved travel itinerary from a file, so that I can continue managing my itinerary from where I left off.

Phase 4: Task 2

Sample Logged Events:
- Added TravelItem: Taj Mahal
- Removed TravelItem: Eiffel Tower
- Cleared Itinerary

Phase 4: Task 3

- If given more time, I would refactor the `Itinerary` class to implement  the Observer design pattern.
- This would decouple the logging logic from the core functionality by allowing `EventLog` to observe `Itinerary`
and automatically log changes.
