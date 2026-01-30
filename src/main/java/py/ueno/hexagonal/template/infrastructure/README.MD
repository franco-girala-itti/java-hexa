# infrastructure

Place here anything related to the technology or frameworks you're using.
The folder structure is as follows:

- **inbound**: Responsible for handling incoming data into the project.
    - The **ports** placed here act as the connection points between the **adapters** and the **business** layer, defining the contracts or boundaries for interaction.

- **outbound**: Handles outgoing communications/resources from the project.
    - **data**: Organized by the data sources or means of communication.
        - **db**: Contains database-related subfolders.
            - **dtos**: Structures and defines database-specific DTOs.
            - **mappers**: Database-related mappings.
        - **ws**: Web Services integrations (empty or with files, as linked.)
            - **dtos**: Structures and defines Web Services DTOs.
        - **aws**: contains AWS-related integrations
            - **dtos**: Structures and defines AWS specific DTOs.
            - **mappers**: Database-related mappings. 

## Important Note

The **interfaces**, which handle external communication such as REST or event-driven consumers, have been moved to a separate package (`interfaces`). Although conceptually part of `infrastructure`, they have been isolated for scalability, cohesion, and clarity. For more details, refer to the corresponding `interfaces` package documentation.
