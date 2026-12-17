# Understanding Spring Web

<div align="center">

[![Spring MVC](https://img.shields.io/badge/Spring-MVC-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-framework)
[![REST](https://img.shields.io/badge/REST-Controllers-2496ED?style=for-the-badge)](https://spring.io/guides/tutorials/rest/)

</div>

## Concepts

@RestController is a specialized version of the @Controller annotation in Spring MVC. It is used to define a controller class that handles HTTP requests and returns responses in a RESTful manner. The @RestController annotation combines the functionality of @Controller and @ResponseBody, allowing you to return data directly as JSON or XML without the need for view resolution.

- It ships with the capability of handling  Object Mapper and HttpMessageConverter to convert Java objects to JSON or XML and vice versa.