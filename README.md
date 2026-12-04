# ConcAuction

ConcAuction is an auction simulation program. It allows up to 4 players to simulate bidding on auction items. 

## Installation and Setup
The device or platform that you are running ConcAuction on must be able to run Java. 
After Java is set up, you can run the following command in terminal to clone this repository. 

```
git clone https://github.com/PIsForPotato/group-97-Project-3-ConcAuction
```

This should include the concauction package setup necessary to run. 

### Compiling and Running in Eclipse

#### Running the Model
To compile and run the model in the Eclipse IDE, run `BiddingManagerTest` as JUnit Test. `BiddingManager` represents the ultimate aggregation of the other model classes (`Item`, `Queue`, and `User`) and is used to represent the model as a whole by the controller and view. The test classes `ItemTest`, `QueueTest`, and `UserTest` can also be ran as JUnit Test to view smaller parts of the model. 

#### Running the View
To compile and run the view in the Eclipse IDE, run `ConcAuctionMain` as a Java Application because it contains the main method necessary to initialize the program loop. Any other IDE should similarly run `ConcAuctionMain` to start the main method loop.


### Running Tests in Eclipse
To run our JUnit tests, run any test classes as "JUnit Test." Test classes can be identified by the suffix Test in their file name (____Test.java). In this project, the following files should be ran for testing:
  - `ActionControllerTest`
  - `BiddingManagerTest`
  - `ConsoleViewTest`
  - `ItemCatalogTest`
  - `ItemTest`
  - `NavigationControllerTest`
  - `QueueTest`
  - `UserTest`

### Important note about JUnit testing
JUnit testing is done using the 'CS2-Support' package as provided by the CS 2114 class this project was built for. The project assumes that CS2-Support is both downloaded and within the project's build path. Anyone not in our university will not have access to said package. Therefore, unfortunately, our JUnit testing is not accessible to external viewers.

## Wrtieups
Can be found in ``writeups`` folders

## Attribution Table 
| Class | Contributor(s) | Contribution |
| --- | --- | --- |
| ActionController | Alex | Wrote, revised, completed |
| ActionControllerTest | Alex | Wrote, revised, completed |
| BiddingManager | Krish & Alex | Wrote, revised, completed |
| BiddingManagerTest | Krish & Alex | Wrote, revised, completed |
| ConcAuctionMain | Ben | Wrote, revised, completed |
| ConsoleView | Ben | Wrote, revised, completed |
| ConsoleViewTest | Ben | Wrote, revised, completed |
| Item | Krish | Wrote, revised, completed |
| ItemCatalog | Krish | Wrote, revised, completed |
| ItemCatalogTest | Krish | Wrote, revised, completed |
| ItemTest | Krish | Wrote, revised, completed |
| NavigationController | Alex | Wrote, revised, completed |
| NavigationControllerTest | Alex | Wrote, revised, completed |
| Observer | Alex | Wrote, revised, completed |
| Queue | Krish | Wrote, revised, completed |
| QueueTest | Krish | Wrote, revised, completed |
| User | Krish | Wrote, revised, completed |
| UserTest | Krish | Wrote, revised, completed |
| README | Alex | Wrote, revised, updated, completed |

**GenAI Note**: 
- Alex: has not used any GenAI since D4.
- Krish: has not used any GenAI since D4.
- Ben: has not used any GenAI since D4.
