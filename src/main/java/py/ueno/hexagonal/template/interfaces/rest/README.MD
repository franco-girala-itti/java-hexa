# interfaces.rest

This layer defines REST-specific functionalities and configurations to expose the application services to the outside world. It acts as the communication layer between external clients and the application.

Those services are exposed through endpoints declared in the **controllers**.

## Package Structure

- **mappers**: Contains classes responsible for transforming objects between the REST layer and the domain or business layers.
- **adapters**: Implements the logic to adapt REST requests to actions in the application and handle the responses.
- **interceptors**: Includes interceptors to handle additional operations or behaviors cross-cutting REST requests, such as logging, tracing, or adding metadata.
- **configurations**: Holds REST-specific configurations, such as cross-origin settings, interceptor registrations, and client-specific settings.