
package com.tcc.back_end.Config;

import com.tcc.back_end.Service.TeamUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final TeamUserDetailsService teamUserDetailsService;

    public SecurityConfig(TeamUserDetailsService teamUserDetailsService) {
        this.teamUserDetailsService = teamUserDetailsService;
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(teamUserDetailsService);

        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // ROTAS PÚBLICAS
                        .requestMatchers("/error").permitAll()
                        .requestMatchers(HttpMethod.POST,
                                "/edu/login", "/edu/cadteam").permitAll()

                        // CONFIGURAÇÕES DA ESCOLA
                        .requestMatchers(HttpMethod.GET, "/edu/config/regras")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers("/edu/config/**")
                        .hasRole("ADMINISTRADOR")

                        // ALUNOS
                        .requestMatchers(HttpMethod.GET,
                                "/edu/listaln", "/edu/encaln/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/edu/cadsaln")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.PUT, "/edu/updatealn/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.DELETE, "/edu/deletealn/**")
                        .hasRole("ADMINISTRADOR")

                        // SALAS
                        .requestMatchers(HttpMethod.GET,
                                "/edu/listsala", "/edu/encsala/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/edu/cadsala")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.PUT, "/edu/update/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.DELETE, "/edu/delete/**")
                        .hasRole("ADMINISTRADOR")

                        // TURMAS
                        .requestMatchers(HttpMethod.GET,
                                "/edu/listturma", "/edu/encturma/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/edu/cadturma")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.PUT, "/edu/updateturma/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")
                        .requestMatchers(HttpMethod.DELETE, "/edu/deleteturma/**")
                        .hasRole("ADMINISTRADOR")

                        // PRESENÇAS E RFID
                        .requestMatchers(HttpMethod.GET,
                                "/edu/listpres", "/edu/ind/**",
                                "/edu/verificar/**", "/edu/hr/**",
                                "/edu/enc/**", "/edu/reg/**",
                                "/edu/rfid/estado")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")

                        .requestMatchers(HttpMethod.POST,
                                "/edu/rfid", "/edu/manual")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")

                        .requestMatchers(HttpMethod.PUT, "/edu/rfid/estado")
                        .hasRole("ADMINISTRADOR")

                        .requestMatchers(HttpMethod.POST, "/edu/faltas/automaticas")
                        .hasRole("ADMINISTRADOR")

                        // NOTIFICAÇÕES
                        .requestMatchers(HttpMethod.GET, "/edu/notificacoes/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")

                        .requestMatchers(HttpMethod.PUT, "/edu/notificacoes/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")

                        .requestMatchers(HttpMethod.POST,
                                "/edu/notificacoes/atualizar",
                                "/edu/notificacoes/teste/**")
                        .hasRole("ADMINISTRADOR")

                        .requestMatchers(HttpMethod.DELETE, "/edu/notificacoes/**")
                        .hasRole("ADMINISTRADOR")

                        // PERFIL
                        .requestMatchers("/edu/perfil/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")

                        // EQUIPE
                        .requestMatchers(HttpMethod.GET,
                                "/edu/listteam", "/edu/team/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR")

                        .requestMatchers("/edu/upteam/**",
                                "/edu/acesso/**", "/edu/delteam/**")
                        .hasRole("ADMINISTRADOR")

                        // ASSISTENTE IA
                        .requestMatchers("/api/ia/**")
                        .hasAnyRole("FUNCIONARIO", "ADMINISTRADOR", "PROFESSOR")

                        // DEMAIS ROTAS
                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
