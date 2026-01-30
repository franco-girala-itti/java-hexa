<h1 style="text-align: center">Ueno Hexagonal Architecture Template</h1> 

## What is Hexagonal Architecture Template?

This is a template built with Hexagonal Architecture.   
Here is defined the project scaffolding and some basic dependencies to make it easy for devs to create new projects.        
There is also a brief description of Hexagonal Architecture and **how we implement it**, but is not the intention of this Template to be a guide or post talking about that, 
if you want to know more there are videos of our Experts talking about that. 

## Motivation

Our motivation is to provide development teams with solid tools and an architecture to build **high-speed solutions** without worrying about scaffolding or tooling, starting from a baseline with some definitions about logging, exceptions handling or beans configurations. 


## Community

Made by C&C team :heart: for the community

## How to work with this repo?

This repository should help you start faster a new Java application using the Hexagonal Architecture.
You'll find a README in each folder, explaining what should be there and what not.
Also, there will be an example code showing the interaction between layers. 

---

# Project Set UP

Generate DTOs from openapi.yml and Mappers:
```shell
mvn clean
mvn compile
```
Test run
```shell
mvn clean test
```

# Local development

To start up service dependencies run:
```shell
docker-compose up
```

It will initialize the localstack services using:
```shell
./init-localstack.sh
```

Then use the project run configuration named `LOCAL` to start the APP.

You can use the API through the swagger-ui at `http://localhost:8080/swagger-ui/index.html` and send events to the Queue as shown in the `./init-localstack.sh` script. 
