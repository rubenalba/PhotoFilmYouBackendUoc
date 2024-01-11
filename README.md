# Release



# PhotoFilmYouBE
Photo&Film4You is an audiovisual material shop specialised in material for film shoots and film shoots and professional photo shoots. This project develops the rental service of equipment for film shoots and professional photo shoots.

### Contents
1. [Project](#1-project)
2. [Installation](#2-installation)
3. [Usage](#3-usage)
4. [Structure](#4-structure)
5. [About](#5-about)

### 1. Project 
 Project is based in three microservices that need technolgies dependencies  to run

| microservices | dependencies |
| ----------- | ----------- |
| user | postgres |
| catalog | postgres |
| notification | kafka |

### 2. Installation
 Needs has installed docker and docker-compose in the host where you can run the project
 **Docker Desktop is available on:**
  - [Linux](https://docs.docker.com/desktop/install/linux-install/)
  - [Mac](https://docs.docker.com/desktop/install/mac-install/)
  - [Windows](https://docs.docker.com/desktop/install/windows-install/)

### 3. Usage 
 **Local** 
It is necessary to run the containers with the technological stack in order to add work to the project locally.
 ```
 docker-compose -f stack.yml up -d
 ```
This command starts all containers with the technology dependencies.

If there is a need for removal of the containers
 ```
 docker-compose -f stack.yml down -v
 ```
 
 **Production Environment** 
 Open a terminal and run the next command to run all microservices with all dependencies:
 ```
 docker-compose up --build -d
 ```
This command builds the project and starts all containers.


If there is a need for removal of the containers
```
 docker-compose down -v
 ```
 
### 4. Structure
```
    /photoFilmYouBackend
        stack.yml
        docker-compose.yml
        README.md
        /catalog
            /src
            Dockerfile
            pom.xml
        /notification
            /src
            Dockerfile
            pom.xml
        /user
            /src
            Dockerfile
            pom.xml 
```
## 5. About
 The following links may help you if you are not familiar with the technologies used in the project
 - [Postgres](https://www.postgresql.org/)
 - [Kafka](https://www.confluent.io/lp/apache-kafka/)
 - [Docker](https://www.docker.com/)


## Release Note

Last Update 10/01/2024

This release notes covers the last 20 days of product updates.
The following are all the unlocked new features and product enhancements:
- **User secure registration and login process**: The user registration process has been improved to disable faulty emails, duplicated accounts etc
- **User alerts**: The alerts are enforced to only allow valid alerts (appropriate dates etc)
- **Admin empowerment**: The admin user has been given privileges to manage the platform catalog. This will enable the platform PhotoFilmAndYou to have an updated offering of products. The privileges consist of:
 - Visualization of all users and the ability to remove users (only in cases where they do not follow community rules)
 - Update and remove categories
 - Update and remove products
 - Add new items associated to products
 - Check all created alerts from all users and remove in case it applies
- **Platform securitization**: With the new admin privileges, the app has been secured. A user will not be able to access admin resources.
- **Testing automation**: The deployment process of new updates have been improved with new testing which will allow the user to receive more frequent updates with fewer bugs.
