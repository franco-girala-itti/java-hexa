# application

Here lives the orchestration between layers, in a 3 layers architecture, the `usescases` living here would be the Services.
This layer can not communicate with the `infrastructure` layer, but it can communicate with the `domain` layer.     
The objects living here are plain old Java objects (POJOs).


The way `infrastructure` layer communicates with this layer is through the `ports` interfaces.