package ru.eclipsenetworks.config;

import ru.eclipsenetworks.service.EmployeeDetailsService;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http, EmployeeDetailsService users) throws Exception {
        http.userDetailsService(users)
            .authorizeHttpRequests(a->a.requestMatchers("/","/home.html","/services.html","/faq.html","/contacts.html","/audits.html","/employee-login","/css/**","/js/**","/*.ttf","/error").permitAll().anyRequest().authenticated())
            .formLogin(f->f.loginPage("/employee-login").loginProcessingUrl("/login").usernameParameter("username").passwordParameter("password").defaultSuccessUrl("/dashboard",true).failureUrl("/employee-login?error=true").permitAll())
            .logout(l->l.logoutUrl("/logout").logoutSuccessUrl("/home.html?logout=true").invalidateHttpSession(true).deleteCookies("JSESSIONID"));
        return http.build();
    }
}
