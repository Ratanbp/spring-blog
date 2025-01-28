## All repositories
https://github.com/SaiUpadhyayula?tab=repositories


create DTO class and encapsulate the data that is coming-in from client.

## CORS
http://localhost:8080/ - Backend
http://localhost:4200/ - Front-end
Above URLs are categorized as different Origin, due to difference in Port Number.

## JWT
JWT tokens are digitally signed at the time of creation.

## JWT Flow
1. First of all, we have a client who wants to log-in into our application. when a client sends a login request, server checks the incoming credentials 
   and if the credentials are valid, it creates digitally signed JWT token and sends this token as response back to the client.
2. The client will use this JWT token for all the sub-sequent requests it is going to make the server, when the server receives the request, 
   first it checks whether there is a JWT token inside the request and validates this token.
3. If the token is valid, then it responds to the client appropriately.


1. we have a client, which makes login request to application.
2. server creates JSON web token by signing it with a key.
3. and then sends JSON web token to the client as response.
4. The client then in all the subsequent request to the Server, adds this JWT to the header and 
5. when the server receives the JWT, it validates it and if the validation is successful, it responds back to the client with a response.

- To resolve this, use Asymetric Encryption using Java Keystore (contains public key and private key) mechanism to sign our JWT.
- when we're generating the token we will use private key to sign the token,and public key is to validate the token.

keytool -genkey -alias springblog -keyalg RSA -keystore springblog.jks -keysize 2048


## JWT Sequence Diagram
![img_1.png](img_1.png)


## BCryptPasswordEncoder

1. Added the below code in SecurityConfig class.
   @Bean
   PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
   }

2. Added the below code in AuthService class.
   @Autowired
   private PasswordEncoder passwordEncoder;

   public void signup() {
      user.setPassword(encodePassword(registerRequest.getPassword()));
   }

   private String encodePassword(String password) {
        return passwordEncoder.encode(password);
   }


.signWith(Keys.secretKeyFor(SignatureAlgorithm.HS512))
Hashing Algorithm is used to sign our JSON web token. we use this algorithm to create a key. once the key is created, use digitally signed JWT.

POSTMAN - once the key is generated with http://localhost:8080/api/auth/login, we're going to use the same
key to communicate with the service from now on.



http://localhost:8080/api/auth/signup
{
"email":"testing",
"username":"testing",
"password":"testing"
}


http://localhost:8080/api/auth/login
{
"username": "testing",
"password": "testing"
}


http://localhost:8080/api/posts/
In Header section, add Authorization - Bearer generated signed key
{
"content": "This is a blog post",
"title": "This is a title"
}
