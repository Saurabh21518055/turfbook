//// Defines the package this class belongs to
//package com.turfbook.config;
//
//// Import necessary Spring Framework annotations and classes
//import org.springframework.context.annotation.Bean;                     // Marks a method as a Spring-managed bean
//import org.springframework.context.annotation.Configuration;            // Indicates this class contains Spring configuration
//import org.springframework.web.servlet.config.annotation.CorsRegistry;  // Used to register and configure CORS mappings
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer; // Allows custom web configuration by implementing its methods
//
//// Marks this class as a Spring configuration class
//@Configuration
//public class WebConfig {
//
//    // Defines a Spring Bean that customizes web MVC configuration
//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//        // Returns an anonymous class implementing WebMvcConfigurer
//        return new WebMvcConfigurer() {
//
//            // Overrides the method to add CORS (Cross-Origin Resource Sharing) mappings
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//
//                // Allow cross-origin requests for all endpoints in the application
//                registry.addMapping("/**")
//
//                        // ✅ Allowed frontend origins (different ports for local dev environments)
//                        .allowedOrigins(
//                                "http://localhost:5173",      // Vite default port
//                                "http://127.0.0.1:5173",      // Alternate localhost
//                                "http://localhost:5500",      // Live Server port
//                                "http://127.0.0.1:5500",      // Alternate live server
//                                "http://localhost:3000",      // React development port
//                                "http://127.0.0.1:3000"       // Alternate React localhost
//                        )
//
//                        // ✅ Specifies which HTTP methods are allowed from these origins
//                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
//
//                        // ✅ Allows all custom headers (e.g., Authorization, Content-Type)
//                        .allowedHeaders("*")
//
//                        // ✅ Allows cookies, JWTs, or session credentials to be sent in cross-origin requests
//                        .allowCredentials(true)
//
//                        // ✅ Sets how long the CORS configuration is cached by browsers (in seconds)
//                        .maxAge(3600); // 1 hour
//            }
//        };
//    }
//}

package com.turfbook.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins(
                                "http://localhost:5173",
                                "http://127.0.0.1:5173"
                        )
                        .allowedMethods("*")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
//	@Bean
//    public WebMvcConfigurer corsConfigurer() {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/**")
//                        .allowedOrigins(
//                                "http://localhost:5173",  // Frontend React app (ensure this matches your port)
//                                "http://127.0.0.1:5173"  // Another common address for localhost development
//                        )
//                        .allowedMethods("GET", "POST", "PUT", "DELETE")  // Restrict allowed methods (GET, POST, etc.)
//                        .allowedHeaders("Content-Type", "Authorization", "X-Requested-With")  // Allow specific headers
//                        .allowCredentials(true);  // Allow cookies and credentials to be sent with the request
//            }
//        };
    }
//}


//@Configuration
//public class WebConfig {
//
//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/**")
//                        .allowedOrigins(
//                                "http://localhost:5173",
//                                "http://100.95.91.55:5173"  // Frontend laptop
//                        )
//                        .allowedMethods("*")
//                        .allowedHeaders("*")
//                        .allowCredentials(true);
//            }
//        };
//    }
//}
//@Configuration
//public class WebConfig {
//
//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/**").allowedOrigins(
//                		  "http://localhost:5173",
//                		  "http://127.0.0.1:5173",
//                		  "http://172.26.139.94:5173",
//                		  "http://100.102.93.81:5173" // add more as needed
//                		)
////                        .allowedOrigins(
////                                "http://localhost:5173",
////                                "http://127.0.0.1:5173",
////                                "http://172.26.139.94:5173" // 👈 add your frontend laptop's IP here
////                        )
//                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
//                        .allowedHeaders("*")
//                        .allowCredentials(true)
//                        .maxAge(3600);
//            }
//        };
//    }
//}

