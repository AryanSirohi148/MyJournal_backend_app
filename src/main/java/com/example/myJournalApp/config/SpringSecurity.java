package com.example.myJournalApp.config;
import com.example.myJournalApp.filter.JwtFilter;
import com.example.myJournalApp.service.UserDetailsServiceImpl;
import com.example.myJournalApp.utilis.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
/*
Sure Aryan 🙂
I’ll explain the flow of this Spring Security program in very simple words, step by step — like what happens from the moment a user sends a request.

⸻

🔁 Complete Flow of Your Program

🟢 Step 1: Application starts

When your Spring Boot app starts:
	1.	Spring sees

@Configuration
@EnableWebSecurity


	2.	It understands:

“Okay, security is enabled and custom rules are written by the developer.”

So Spring Security becomes active.

⸻

🟢 Step 2: Beans are created

Spring creates these beans:

1️⃣ PasswordEncoder bean

@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}

👉 Meaning:
	•	Passwords will be stored & checked using BCrypt encryption
	•	Plain password ≠ database password

Example:

user enters: 1234
database has: $2a$10$XyZ....


⸻

2️⃣ UserDetailsServiceImpl bean

This is your custom class that:
	•	Loads user from database
	•	Returns username, password, and roles

Spring will use your logic, not default users.

⸻

🟢 Step 3: AuthenticationManager configuration

This method runs:

@Autowired
public void configureGlobal(AuthenticationManagerBuilder auth)

Spring now learns:

“When someone tries to login:
	•	Use UserDetailsServiceImpl
	•	Use BCrypt to match passwords”

So Spring internally stores:

Authentication logic =
    userDetailsService + passwordEncoder


⸻

🟢 Step 4: SecurityFilterChain is built

This is the heart of Spring Security 👇

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http)

Spring builds a security filter chain (a line of security guards).

Every request must pass through these guards.

⸻

🚦 Now REAL FLOW starts (important)

User sends a request

Example:

GET /journal/entry


⸻

🧱 Step 5: Request enters Spring Security filter chain

Before controller is called ❌
Before service is called ❌

Security checks first ✅

⸻

🟡 Step 6: Authorization rules are checked

Spring checks this part:

.authorizeHttpRequests(request -> request
    .requestMatchers("/public/**").permitAll()
    .requestMatchers("/journal/**", "/user/**").authenticated()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .anyRequest().authenticated()
)

Case 1️⃣

If URL is:

/public/home

✅ Anyone can access
No login needed

⸻

Case 2️⃣

If URL is:

/journal/write

Spring asks:

“Is this user authenticated (logged in)?”

	•	❌ No → 401 Unauthorized
	•	✅ Yes → allowed

⸻

Case 3️⃣

If URL is:

/admin/dashboard

Spring asks:

“Does this user have ROLE_ADMIN?”

	•	❌ No → 403 Forbidden
	•	✅ Yes → allowed

⸻

🟢 Step 7: Authentication (login process)

Because you used:

.httpBasic(Customizer.withDefaults())

Spring uses Basic Authentication.

Flow:
	1.	Browser sends:

Authorization: Basic base64(username:password)


	2.	Spring extracts username & password
	3.	Calls:

UserDetailsServiceImpl.loadUserByUsername()


	4.	Gets user from DB
	5.	Compares:

entered password
vs
bcrypt password from DB


	6.	If match → user authenticated ✅

⸻

🟢 Step 8: Controller is finally called

Only after:
	•	authentication success
	•	authorization success

Then Spring goes to:

@Controller / @RestController

Otherwise controller is NEVER reached.

⸻

❌ CSRF disabled

.csrf(AbstractHttpConfigurer::disable)

Meaning:
	•	Spring will NOT expect CSRF token
	•	Mostly used for:
	•	REST APIs
	•	Postman testing
	•	Mobile apps

(For frontend forms, later we enable it.)

⸻

🧠 In one line flow

Request
 ↓
Spring Security Filter
 ↓
Check URL rules
 ↓
If login required → authenticate user
 ↓
Check role
 ↓
If allowed → Controller
Else → Error (401 / 403)


⸻

🌱 Simple real-life example

Think like hostel gate security:
	•	public/ → open gate
	•	journal/ → ID card required
	•	admin/ → warden only

Gatekeeper = Spring Security
ID card = authentication
Warden badge = role

⸻

If you want next, I can explain:
	•	🔥 How UserDetailsService works internally
	•	🔥 What happens inside loadUserByUsername
	•	🔥 Why ROLE_ prefix is important
	•	🔥 Difference between authentication vs authorization

Just tell me 👍
 */  //summary
/*
Yes 👍 I’ll explain only that line, very short and very clear — JWT style.

⸻

🔹 This line

.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

✅ What it does (simple)

It tells Spring Security:
“Before checking username & password, first check the JWT token.”

⸻

🧠 In simple words

Spring Security has many filters in a chain.

Normally flow is:

Request
 → UsernamePasswordAuthenticationFilter
 → Authentication
 → Controller

But when using JWT, we want:

Request
 → JWT filter (check token)
 → UsernamePasswordAuthenticationFilter
 → Controller

So this line inserts your JWT filter before login filter.

⸻

🔐 What jwtFilter does

For every request:
	1.	Reads token from header

Authorization: Bearer eyJhbGciOi...


	2.	Validates JWT
	3.	Extracts username
	4.	Sets user in SecurityContext

So Spring thinks:

“User is already authenticated.”

Then controller is allowed.

⸻

⚡ Why “before” is important

If JWT filter runs after:

❌ Spring will reject request first
❌ Controller never reached

So JWT must run before username-password filter.

⸻

🧠 One-line exam / interview answer

addFilterBefore() adds a custom JWT filter into Spring Security filter chain so that JWT authentication happens before default username-password authentication.

⸻

If you want next, I can explain complete JWT flow in 6 steps (login → token → protected API) — very important concept.
 */   //jwtFilter before usernamePasswordAuthentication, how it work

@Configuration
@EnableWebSecurity   //It tells Spring: “Turn ON Spring Security for this application.” the dependency that we use in pom.xml also do the same, but when we use this @ we are also telling that i am also goona customise the auth according to my wish
@Profile("dev")       //its mean spring make bean of this class only if dev profile is active, so @Profile give us that flexiblity too to choose which class to use for which enviornment
public class SpringSecurity {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtFilter jwtFilter; 

    @Bean     //This method provides a way to configure how requests are secured. which request/endpoint we have to secured and secure krna bhi ha to kis traha se krna ha we wrtie that logic in that below fun
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http.authorizeHttpRequests(request -> request
                        .requestMatchers("/public/**").permitAll()
                        .requestMatchers("/journal/**", "/user/**").authenticated()
                        .requestMatchers("/admin/**").hasRole("ADMIN")   // Only users who have ADMIN role can access any URL that starts with /admin/     //hasRole() automatically includes authenticated() inside it
                        .anyRequest().authenticated())
//                .httpBasic(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable)  //by default csrf is enable, when it is enable bydefault spring security accept an token for cookie protection, since here we haven't send the token, so we disalbe it
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)   //It tells Spring Security: “Before checking username & password, first check the JWT token.”
                .build();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());   //“Spring, whenever in the future someone tries to login use THIS service and THIS password encoder.”

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean      //this AuthnticationManger bean is using while login
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }
}