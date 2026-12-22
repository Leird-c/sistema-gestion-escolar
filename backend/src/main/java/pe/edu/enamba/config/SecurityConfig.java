package pe.edu.enamba.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import pe.edu.enamba.security.JwtAuthenticationFilter;
import pe.edu.enamba.security.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final UserDetailsServiceImpl userDetailsService;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter, UserDetailsServiceImpl userDetailsService) {
        this.jwtAuthFilter = jwtAuthFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(Customizer.withDefaults())
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                // El inicio de sesión es público; crear cuentas requiere ADMIN.
                // No se concede acceso público al resto de /api/auth/**.
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/auth/registro").hasRole("ADMIN")
                .requestMatchers("/api/auth/login").permitAll()
                .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()

                // Gestión administrativa exclusiva para ADMIN
                .requestMatchers("/api/usuarios/**").hasRole("ADMIN")
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/grupos/**", "/api/materias/**", "/api/talleres/**", "/api/docente-materias/**", "/api/horarios/**").hasRole("ADMIN")
                .requestMatchers(org.springframework.http.HttpMethod.PUT, "/api/grupos/**", "/api/materias/**", "/api/talleres/**", "/api/docente-materias/**", "/api/horarios/**").hasRole("ADMIN")
                .requestMatchers(org.springframework.http.HttpMethod.DELETE, "/api/grupos/**", "/api/materias/**", "/api/talleres/**", "/api/docente-materias/**", "/api/horarios/**", "/api/estudiantes/**").hasRole("ADMIN")

                // Operaciones académicas (ADMIN y DOCENTE)
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/calificaciones/**", "/api/asistencias/**", "/api/incidencias/**").hasAnyRole("ADMIN", "DOCENTE")
                .requestMatchers(org.springframework.http.HttpMethod.PUT, "/api/calificaciones/**", "/api/asistencias/**", "/api/incidencias/**").hasAnyRole("ADMIN", "DOCENTE")
                .requestMatchers(org.springframework.http.HttpMethod.DELETE, "/api/calificaciones/**", "/api/asistencias/**", "/api/incidencias/**").hasAnyRole("ADMIN", "DOCENTE")

                // Consultas GET y dashboard para cualquier usuario autenticado (ADMIN, DOCENTE, PADRE)
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}