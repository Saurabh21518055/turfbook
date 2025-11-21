


package com.turfbook.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * ⚙️ Security Configuration (TESTING MODE)
 * 
 * This configuration disables all security restrictions
 * so you can test your REST APIs freely using Postman.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig  {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		// Disable CSRF for REST APIs
		.csrf(csrf -> csrf.disable())

		// Allow all requests (no authentication)
		.authorizeHttpRequests(auth -> auth
				.anyRequest().permitAll()
				)

		// Disable login forms and HTTP basic auth
		.formLogin(form -> form.disable())
		.httpBasic(basic -> basic.disable());

		return http.build();
	}
}

////--------------------------------------------------------------------------

////  production
//package com.turfbooking.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
///**
//* 🔒 Security Configuration (PRODUCTION MODE)
//* 
//* This configuration allows open registration and documentation,
//* but secures all other endpoints requiring authentication.
//*/
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//@Bean
//public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//   http
//           // Disable CSRF for APIs
//           .csrf(csrf -> csrf.disable())
//
//           // Define authorization rules
//           .authorizeHttpRequests(auth -> auth
//                   // Public endpoints
//                   .requestMatchers(
//                           "/api/users/register",
//                           "/swagger-ui/**",
//                           "/v3/api-docs/**",
//                           "/actuator/**"
//                   ).permitAll()
//
//                   // Everything else needs authentication
//                   .anyRequest().authenticated()
//           )
//
//           // Disable login form (using JWT in production)
//           .formLogin(form -> form.disable())
//           .httpBasic(basic -> basic.disable());
//
//   return http.build();
//}
//}

//--

//package com.turfbook.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//public class SecurityConfig {
//
//    private final JwtUtil jwtUtil;
//
//    // Constructor to inject JwtUtil
//    public SecurityConfig(JwtUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
//    // Define a JWT authentication filter
//    @Bean
//    public JwtAuthenticationFilter jwtAuthenticationFilter() {
//        return new JwtAuthenticationFilter(jwtUtil);  // Create and return the JWT authentication filter
//    }
//
//    // Configure Spring Security
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.csrf().disable()  // Disable CSRF protection (since you're using stateless authentication via JWT)
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/api/admin/login", "/api/admin/forget-password", "/api/admin/reset-password").permitAll()  // Allow these endpoints without authentication
//                .anyRequest().authenticated()  // Require authentication for all other requests
//            )
//            .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);  // Add JWT filter before default security filter
//
//        return http.build();
//    }
//}

//---

//package com.turfbook.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//public class SecurityConfig {
//
//    private final JwtUtil jwtUtil;
//
//    public SecurityConfig(JwtUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
//    @Bean
//    public JwtAuthenticationFilter jwtAuthenticationFilter() {
//        return new JwtAuthenticationFilter(jwtUtil);
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http.csrf().disable()
//                .authorizeHttpRequests(auth -> auth
//
//                        // 💥 Login Endpoints (OPEN)
//                        .requestMatchers(
//                        		 "/api/admin/login",
//                                 "/api/owner/login",
//                                 "/api/owner/register",
//                                 "/api/user/login",
//                                 "/api/admin/forget-password",
//                                 "/api/admin/reset-password",
//                                 "/api/admin/owners",
//                                 "/api/admin/owner/{id}"
//                        ).permitAll()
//
//                        // 💥 Admin Endpoints
//                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
//
//                        // 💥 Owner Endpoints
//                        .requestMatchers("/api/owner/**").hasRole("OWNER")
//
//                        // 💥 User Endpoints
//                        .requestMatchers("/api/user/**").hasRole("USER")
//
//                        // Everything else requires login
//                        .anyRequest().authenticated()
//                )
//
//                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
//
//        return http.build();
//    }
//}
