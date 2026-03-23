package com.weg.projeto_cancela.infra.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Servidor local"
                )
        },
        info = @Info(
                title = "Projeto Cancela API",
                version = "v1",
                description = "API para consultas de entradas, saidas, turnos e relatorios da cancela.",
                contact = @Contact(
                        name = "Equipe Projeto Cancela",
                        email = "equipe.projeto-cancela@weg.net"
                ),
                license = @License(name = "Proprietary")
        )
)
public class OpenApiConfig {
}
