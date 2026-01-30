
# Integration Tests

This kind of tests gives you much more confidence about your code, but they are more expensive and slower than unit tests.
- More expensive because they require a lot of resources to run, like databases, message queues, etc. And you need to configure then, so it would take you much more time to do so (more time, more money).
- Slower because starting up the framework and the resources isn't as quick as running a simple unit test.

They are also flaky tests, because they depend on external services, so you need to be careful with them.

---

Integration tests should act from the entry point of your app (a http request, a sqs event).

They should make sure external services (DB, SQS, SNS, etc.) were called correctly and test the most important use cases of your application.   
Some of us like the idea of testing a happy path and an unhappy path for each use cases, no border cases here

They should make asserts about the state of your application after the execution of a use case. And sometimes before too (just to be sure).
That means
* if a web service was called: assert the request (not the response)
* if a DB was updated: assert the state of it after the use case was executed.
* if a message was sent to a queue: assert the message is there.
* if a file was created: assert the file exists and has the expected content.

## Working with them

We've defined a set of rules to work with integration tests, so we can keep them simple and easy to maintain.
* We test each use case, but only the happy path (and if possible, the unhappy path)
* No border cases well be tested at this level.
