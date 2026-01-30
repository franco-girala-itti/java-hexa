# interfaces

This layer contains the different interfaces available to interact with the system, such as **REST** and **EVENTS**, organized into independent packages. This structure is designed with the scalability of the project in mind, both in its current state (a single project) and with an eye on its potential evolution into a multimodule project.

## Why were the interfaces removed from `infrastructure`?

In a traditional hexagonal architecture, the interfaces would be integrated into the `infrastructure` package. However, we decided to separate them into their own package (`interfaces`) for the following reasons:

### 1. **Scalability**
The current project is monomodule, but as it grows, it could evolve into a **multimodule** structure, where each module has its own `pom.xml` file and a certain degree of independence.  
This segregation of interfaces into packages like `interfaces.rest` and `interfaces.events` allows multiple instances of the same project to be configured and started separately, each tailored to its specific interface.

For example:

- One service instance could expose only REST functionality.
- Another instance could process events from a message broker (e.g., SQS, Kafka, etc.).

This results in more **lightweight** service instances that are decoupled and designed to serve only their purpose.

### 2. **Cohesion and clarity**
In the current monomodule setup, separating the interfaces into `interfaces.rest` and `interfaces.events` improves the cohesion of each package.

- Each package is specific to its purpose and interface, making the system easier to understand.
- Locating resources related to each interface is straightforward, which enhances productivity and makes navigating the code cleaner and faster.

### 3. **Future-proof design**
Although this structure deviates from the classic three-layer approach of hexagonal architecture (`domain`, `business`, `infrastructure`), its priority is to **favor scalability and maintainability** of the project.  
The flexibility provided by this structure makes it easier to accommodate technological and architectural changes in the future without compromising the overall design.

## Summary

The segregation of `interfaces.rest` and `interfaces.events` serves two main purposes:

1. **Scalability**: It supports potential multimodule growth, enabling distributed architectures where service instances can specialize.
2. **Cohesion and understanding**: In the current monomodule setup, this structure improves organization, increases cohesion, and simplifies code exploration.

This approach leads to a more scalable and maintainable architecture, capable of adapting to both current needs and future requirements.