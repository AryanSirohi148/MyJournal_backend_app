package com.example.myJournalApp.service;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.repository.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
/*
This is a core Spring Security concept, so I’ll explain it from first principles, not just definitions.

⸻

🔐 Why do we actually need UserDetailsService?

Short answer:
👉 Spring Security needs a standard way to load user data (username, password, roles) during authentication.
UserDetailsService is that contract.

⸻

🧠 What problem does it solve?

When a user tries to log in:

Username + Password  →  Spring Security

Spring Security must answer 3 questions:
	1.	❓ Does this user exist?
	2.	❓ What is the stored (encoded) password?
	3.	❓ What roles / authorities does the user have?

But Spring Security does not know:
	•	Where your users are stored (DB? memory? LDAP? API?)
	•	How your tables look
	•	How your app models users

👉 So it asks YOU to provide this logic.

That’s exactly why UserDetailsService exists.

⸻

🔹 What is UserDetailsService?

It is an interface with one job:

UserDetails loadUserByUsername(String username)

Spring Security calls this method automatically during login.

⸻

🔁 Authentication flow (VERY IMPORTANT)

Here’s what actually happens internally:

Login request
   ↓
UsernamePasswordAuthenticationFilter
   ↓
AuthenticationManager
   ↓
DaoAuthenticationProvider
   ↓
UserDetailsService.loadUserByUsername(username)
   ↓
UserDetails (password + roles)
   ↓
PasswordEncoder.matches()
   ↓
Authenticated ✔ / Failed ❌

So without UserDetailsService:
❌ Spring Security cannot authenticate anyone

⸻

🧩 What is UserDetails?

Spring Security does NOT work with your User entity directly.

Instead, it uses UserDetails, which provides:

getUsername()
getPassword()
getAuthorities()
isAccountNonExpired()
isAccountNonLocked()
isCredentialsNonExpired()
isEnabled()

This allows advanced security control.

⸻

🏗 Why can’t Spring use my User entity directly?

Because Spring Security is framework-agnostic:
	•	It doesn’t assume JPA
	•	It doesn’t assume DB
	•	It doesn’t assume your schema

So it uses interfaces, not concrete classes.

⸻

🧪 Example: Real-world analogy

Think of Spring Security as a security guard.
	•	Guard doesn’t know where employee records are stored
	•	Guard asks HR:
👉 “Give me details for employee ID X”

UserDetailsService = HR system

⸻

✅ Typical implementation

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getAuthorities()
        );
    }
}


⸻

🔥 Why it is REQUIRED (not optional)

Without UserDetailsService	With UserDetailsService
❌ No authentication	✅ Authentication works
❌ Spring doesn’t know users	✅ You control user source
❌ No roles	✅ Role-based access
❌ No password check	✅ Secure password validation


⸻

🧠 Interview-ready explanation (use this)

“UserDetailsService is required because Spring Security needs a standard, pluggable way to load user credentials and authorities during authentication, independent of how or where users are stored.”

⸻

⚠️ Small correction in your code (important)

You wrote:

public class UserDetailsServiceImpl extends UserDetailsService {

❌ This is wrong

✅ It should be:

public class UserDetailsServiceImpl implements UserDetailsService {

Because UserDetailsService is an interface, not a class.

⸻

If you want, I can next explain:
	•	AuthenticationProvider vs UserDetailsService
	•	How JWT changes this flow
	•	How Spring Security works WITHOUT sessions
	•	How password encoding fits in

Just tell me 👍
 */
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service    //generlly for service class we use @Service annotation, it include @Component inside it and have some extra things too, also anyone if see @Service written there so he instantly know that below class is an service class2
//@Component
public class UserDetailsServiceImpl implements UserDetailsService {   //👉 Spring Security needs a standard way to load user data (username, password, roles) during authentication.

    @Autowired
    UserEntryRepository userEntryRepository;

    @Override
    public UserDetails loadUserByUsername(String username){
        Users user = userEntryRepository.findByUserName(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
         UserDetails userDetails = User.builder()
                 .username(user.getUserName())
                 .password(user.getPassword())
                 .roles(user.getRoles().toArray(new String[0]))
                 .build();

        return userDetails;
    }

}
