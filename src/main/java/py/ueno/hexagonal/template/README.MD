ww## Content Table:

<!-- TOC -->
* [Hexagonal Architecture](#hexagonal-architecture)
* [Our implementation of it](#our-implementation-of-it)
    * [Defined layers](#defined-layers)
    * [Visibility between layers](#visibility-between-layers)
    * [Layer Explanation](#layer-explanation)
        * [domain](#domain)
        * [application](#application)
        * [infrastructure](#infrastructure)
        * [interfaces](#interfaces)
<!-- TOC -->

# Hexagonal Architecture

Hexagonal Architecture was proposed in [2005 by Alistair Cockburn](https://betterprogramming.pub/hexagonal-architecture-with-spring-boot-74e93030eba3).     
This Pattern introduces something "new", it talks about Ports & Adapters. Ports are objects (interfaces in Java) we can use to connect with one or other implementation (Adapters).
That way, you could change your OracleDB by a MongoDB by just writing a new implementation of a port.
Obviously, there are other things to consider too, like (among others) an "object mapper," which would be in charge of translating from that Document (DB object) to a Domain object.

Talking about Domain Objects, our intention is to preserve that layer, by avoiding skinny objects that only contain information and no any logic.         
We can think about the domain layer as something that could be transferable to other program, since it ~~almost~~ never changes.

Most modern applications use 3 layers: Controller, Service, DB. This is not bad per-se, but we can find several anti-patterns:
- Service has several methods and makes use of the framework,
- DB has no abstraction or isolation from the technology,
- The Controller has less or more logic than it should.
- And unfortunately, the domain logic doesn't even exist.

Testing and maintaining an app with those issues is not an easy task.
These layers usually have no restrictions. For instance, services can talk with repositories, web services, or the domain layer.

This is something that doesn't happen with Hexagonal Architecture.

# Our implementation of it

Our mission is to build scalable, maintainable, and testable applications.      
In order to accomplish that, we need to respect _at least_ SOLID principles.       
This way, if a new feature is added, we would probably add new code, without updating the existing code.      
Similarly, if a technology changes (e.g., from SQL to non-SQL DBs), we would probably add new code without updating the existing code.

### Defined layers
- infrastructure
- application
- domain
- interfaces

### Visibility between layers
- **infrastructure** can see **application** & **domain**.
- **application** can see **domain**.
- **domain** can see **domain**.
- **interfaces** can see **infrastructure**, but not **application** or **domain**.

While **domain** and **application** remain framework-agnostic layers, making them easy to test, the **infrastructure** layer interacts directly with external technologies by leveraging the framework. On the other hand, **interfaces** has been separated into a distinct layer to handle external communication, maintaining cohesion and offering flexibility.

### Layer Explanation

#### domain
- Simply domain objects, communicating with each other and executing domain logic.
- The Use Case interfaces will live here too. You could see this as a Use Case Port.

#### application
- The Use Case implementations will live here. You could see this as a Use Case Adapter.
    - These Use Cases orchestrate different ports and domain objects.
- Ports will live here as well.
    - These could be seen as the interface for a DB, but you will see that this is not entirely accurate later.

#### infrastructure
- Technology Adapters live here. For instance, a connector to an Oracle DB or a Client for a web service.
- Outbound mappers & DTOs:
    - These are objects we send to the outside of the application. We map Domain objects to Outbound objects.
- Inbound mappers & DTOs:
    - These are the objects we receive in our application. We map Request objects to Inbound objects.

#### interfaces
This layer contains all the interfaces used to interact with external clients or systems, such as **REST** and **EVENTS**, separated into independent packages. This separation, although conceptually part of `infrastructure`, is done for important reasons:

1. **Scalability**:
    - In a future **multimodule project**, interfaces can be encapsulated within their own modules, optimizing runtime and resource usage.
    - This separation allows the system to scale by enabling the creation of multiple tailored instances for each interface.
    - For instance:
        - One instance could handle only REST endpoints.
        - Another instance could specialize in processing events from a queue or message broker like SQS or Kafka.


2. **Cohesion and clarity**:
    - Even in the current monomodule state, separating the interfaces within the `interfaces` layer improves the organization of the project.
    - Each package (`interfaces.rest` and `interfaces.events`) has a clear responsibility, making it easier to understand, maintain, and navigate.

3. **Simplified maintenance**:
    - By isolating interface concerns, the rest of the system remains unaffected by changes or additions specific to REST or EVENTS functionality.

Although this separation deviates from the classic three-layer model of Hexagonal Architecture (`domain`, `application`, `infrastructure`), it prioritizes maintainability, scalability, and future adaptability.
