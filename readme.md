# Project Documentation
This project encompasses a spring boot project which has implemented full spring security, including JWT based authentication.

* The original package name 'com.security.security-project' is invalid and this project uses 'com.security.security_project' instead.

# Initialization

### Installation of Spring Security Dependencies
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)


### Default Sping security behaviour
The default spring security behavior is form based authentication using the default security filter chain from the SpringbootWebConfiguration

* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)


### Customization of the security configuration (Custom security filter chain)

* A custom package known as config is created and a SecurityConfiguration file is created too with our own SecurityFilterChain bean.
* The security configuration of custom files mimics the original Filter chain but is more flexible and customizable.

    #### Form Based vs Basic Authentication
* Basic Authentication does not include the default login and logout form from spring security
* Basic Authentication uses cookies for session management and it uses Authorization headers
* Basic Authentication uses alert pop-ups for signing in to the browser
* Form-based also uses JSESSIONID cookies to identify user session
  * Form-based passes on a payload which includes a username and a password

      #### Making basic Authentication Stateless
    * Make the API Stateless by adding a line of code
        ```java
        http.sessionManagement(session -> 
          session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    * Working with Postman
      - In postman, change Authentication type to Basic Auth - provide the username and password

### In-Memory Authentication with Spring Security

* This allows for multiple user authentication
  - InMemoryUserDetailsManager is an implementation of UserDetailsService
  
  ````java
    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails user = User.withUsername("user")
                .password("{noop}password")
                .roles("USER")
                .build();
         UserDetails admin = User.withUsername("admin")
                .password("{noop}password")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user, admin);
    }
  
### Role-Based Authorization with Spring Security
* Enable @EnableMethodSecurity in your SecurityConfiguration File and use @PreAuthorize("hasRole('USER')") in the controller that has the  endpoint being restricted

### Database Authentication using Spring Security
* Configure the datasource i.e H2, MySQL, Postgres and also configure Spring Data JPA
* Autowire the Datasource bean in your SecurityConfiguration file
  * In your UserDetailsService use the JdbcUserDetailsManager and pass in the datasource
    ````Java
      @Bean
      public UserDetailsService userDetailsService(){
          UserDetails user = User.withUsername("user")
                  .password("{noop}password")
                  .roles("USER")
                  .build();
           UserDetails admin = User.withUsername("admin")
                  .password("{noop}password")
                  .roles("ADMIN")
                  .build();
            JdbcUserDetailsManager userDetailsManager = new JdbcUserDetailsManager(datasource);
            userDetailsManager.createUser(user);
            userDetailsManager.createUser(admin);
            return userDetailsManager;
      }

### Hashing
* Hashing is a one-way cryptographic process that transforms input data (such as a password or message) into a fixed-length string of characters, which appears random. It is irreversible—meaning the original input cannot be reconstructed from the hash value. Hashing is commonly used in authentication systems to securely store passwords, detect data tampering, and ensure data integrity. Common hashing algorithms include SHA-256, bcrypt, and Argon2.
* Algorithms used - bycrpt
* Salting - helps increase security—adds an additional layer of security by adding a string
  
  #### Password Encoding and Hashing — Password Security
* Using passwordEncoder - in this case Bycrpt

## JWT
Without JWT:
* No advance features like expiration time
* can be decoded easily
* no token system (instead of giving username and password all the time)

#### Json Web Token
* Open, industry standard

#### Implementation of JWT in the project
* Files needed 
    * JwtUtils - utility methods(helper methods) for generating, parsing and validating JWTs, include generating token from username, validating jwt and extracting the username from the token.
    * AuthTokenFilter - filters incoming requests to verify valid JWT token in the header, setting the authentication context if the token is valid, it also extracts JWT from request headers, validates it, and configures the Spring Security context with user details if the token is valid
    * AuthEntryPointJwt - provides custom handling fro unauthorized requests, typically when authentication is required but not supplies or valid, when an unauthorized request is detected it logs the error and returns a JSON response with an error message, status code and path attempted
    * SecurityConfig - (already present at this point) - configures the filters and rules for the application, sets up security filter chain, permitting or denying access based on paths and roles, configures session management to stateless, which is crucial for JWT usage.
* Setting up the project 
    * [Get the dependencies from this github repository ](https://github.com/jwtk/jjwt)

#### Sign-in flow with jwt and spring security
* (User) User tries to login -> (server)
  * (Server) Token generation -> (user)
  * (Server) Token is issued to user -> (user)
* (User) Token is sent in API requests -> server
  * (Server) - Token is validated
  * (Server) Request authorized if valid, else error -> user

* Classes needed
  * LoginRequest
  * LoginResponse