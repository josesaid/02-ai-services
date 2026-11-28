# 02 - AI Services

Declare a Java interface, and LangChain4J generates the implementation that calls Claude.

## What it demonstrates

- `@SystemMessage` sets the model's behavior.
- `@UserMessage` marks the parameter that carries the question.
- `AiServices.create(Interface.class, model)` builds the proxy.
- Try changing the text of `@SystemMessage` and running again to see how the answers change.

This is the pattern used by most of the other LangChain4J examples.

## Requirements

- JDK 21
- Maven 3.9 or later
- An Anthropic API key

## Run

```bash
export ANTHROPIC_API_KEY=your-key-here
mvn -q compile exec:java
```

## Author

Jose Said Olano Garcia
