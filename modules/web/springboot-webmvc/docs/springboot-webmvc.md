# Understanding the Spring Web Functionalities

### Concepts

@RestController is a specialized version of the @Controller annotation in Spring MVC. It is used to define a controller class that handles HTTP requests and returns responses in a RESTful manner. The @RestController annotation combines the functionality of @Controller and @ResponseBody, allowing you to return data directly as JSON or XML without the need for view resolution.

- It ships with the capability of handling  Object Mapper and HttpMessageConverter to convert Java objects to JSON or XML and vice versa.