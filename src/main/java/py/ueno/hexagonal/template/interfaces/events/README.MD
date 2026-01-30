# interfaces.events

This layer is responsible for handling event-driven communication between the application and external systems. Events are used to process messages asynchronously, providing a decoupled mechanism for the system to react to changes or incoming data.

## Overview

The **events** interface mainly deals with receiving and handling messages from external sources like queues or message brokers and processing them using the business and domain layers. It bridges external event inputs to the internal business logic.

## Package Structure

- **adapters**: Classes that adapt incoming event data to actions in the system. These are specific handlers or consumers for event messages (e.g., SQS, Kafka).
- **configurations**: Configurations specifically related to event-driven behavior, such as listener settings or message processing policies.
- **dtos**: Data Transfer Objects (DTOs) that define the structure of messages received from or sent to event-driven external systems.
- **errors**: Error handling related to event processing, including custom exceptions for scenarios like deserialization issues.
- **mappers**: Mappers to convert event data messages into internal objects that the business or domain layers can understand.
- **events**: Centralized logic for handling event processing, such as assigning consumers to specific queues or defining common processing behaviors.