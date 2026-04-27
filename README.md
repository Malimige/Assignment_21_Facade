# API Facade Assignment

## Description

This project demonstrates the Facade design pattern by simplifying API access.

The system contains separate classes for:
- Sending HTTP GET requests
- Receiving JSON responses
- Parsing JSON data

The `ApiFacade` class hides these details and provides one simple method:

```java
getAttributeValueFromJson(String urlString, String attributeName)