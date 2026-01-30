# domain

Here live all the domain entities and the business rules.
This layer can not communicate with any other, and the objects living here are plain old Java objects (POJOs).


The way `business` layer communicates with this layer is through the `usecases` interfaces.