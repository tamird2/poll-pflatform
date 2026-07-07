Overview:
This application allows registered users to create polls with multiple questions, invite others to participate, 
and view both individual and aggregated results.


Architecture:
The backend follows a standard Spring layered structure (Controllers, Services, Repositories, DTOs, and Entities).


Main Components:

Entities: Poll (contains Questions), Participation (contains Answers), and AppUser.

Structure: Each entity has its own service and repository. DTOs are used for all actions, such as creating entities or fetching data.

Controllers: The application uses two main controllers: AppUserController and PollController.


Extra Features:

Date Questions: question of type date (uses browsers build in "date view").

Anonymous Polls: Option to create polls without tracking identities.

Account Management: Users can unregister their own accounts (directly from nav menu).


AI mention:
used AI as a technical consultant to help me learn, When I got stuck or had trouble debugging,
I used it to explain concepts and identify my own logic errors, and it helped in some of the bootstrap syntax/logic.