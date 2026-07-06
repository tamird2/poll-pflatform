Poll Management Application

Overview

Registered users can create polls made up of several questions, invite others to
answer them, finish a poll, and view results, also aggragated . The
project has a Spring Boot REST backend, a React (Vite) frontend, and a MariaDB
database. It runs locally for development or as Docker containers for production. (h2 for testing)

Architecture

The backend follows Spring's layered structure (controllers, services,
repositories, dtos, entities)
secured with HTTP Basic auth.

Entities:
Poll (contains list of Question)
Participation (contains list ofAnswers)
App user
each has a service and a repository

dtos for any action that can be done (creating entity, getting info...)

only 2 controllers:
App User Controller
POll Controller



Extra features:

questions of type date, uses browser build in "date view" in front end
annonymus poles 
unregister/ delete user, deletes all poles and removes invitations
