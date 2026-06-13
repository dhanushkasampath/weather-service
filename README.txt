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