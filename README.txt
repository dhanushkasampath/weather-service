1) base-project
This branch has the basic project with crud operations.


Interceptors -> https://www.youtube.com/watch?v=fNMciZvDN6A
Filters -> https://www.youtube.com/watch?v=1KuyklLoU9U

2) filters
This branch has enhanced the previous base project by introducing a custom filter

3) Adding spring security

4) Basic Authentication
h2-console
http://localhost:8085/h2-console
Now we need to add the username and password to access the endpoints of our application

5) Jwt Authentication
we created a new endpoint as /authenticate which accept username and password.
Then auth token will be returned to user.
User has to use it as Bearer token and send the request to resource endpoint(/health)
Then only he will get the response.
Since we added the 'jwtAuthFilter' before 'UsernamePasswordAuthenticationFilter', now Basic authentication will not work.

6) Adding Spring Authorization
we created new enum class as Role and Permissions.
Inside Roles we binded Permissions.
Inside JwtAuthFilter we extracted the token which comes in the Header of the request. decoded it and got the username stored in it.
Then validated it with the username stored in our db. checked the expiration time of the token.
If all good get got the UserDetails object. our custom User entity extend this class.

In our User class we enhanced the getAuthorities() method to return a Set of Roles and Permissions related to that user.
(Note: we store role in db against each user. and permissions related to that role is defined in ROLE enum.)

Then in side JwtAuthFilter after validation success, we set that particular userDetails object and its
authorities to SessionContextHolder in spring. So spring gets to know about this user and its permissions.

Then at SecurityFilterChain bean, in requestMatchers where we define the pattern of our APIs, we validate the user permissions using .hasAuthority() method.
So we allow only user with that defined authorities to access this endpoint.

That is the whole story of authorization

7) Method Security
Simply method security is adding the @PreAuthorize and @PostAuthorize annotation at method level defining user
with which permissions can access this endpoint

