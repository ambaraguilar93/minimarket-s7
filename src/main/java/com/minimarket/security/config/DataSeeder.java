package com.minimarket.security.config;

import com.minimarket.entity.Categoria;
import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.CategoriaRepository;
import com.minimarket.repository.RolRepository;
import com.minimarket.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

/**
 * Genera datos de prueba (usuarios y categoría) para poder validar y probar
 * los endpoints documentados con OpenAPI en un entorno
 * local, sin depender de inserts manuales por H2 console.
 *
 * @Profile("dev") asegura que este seeder SOLO se ejecute cuando la app corre
 * con el perfil "dev" activo (el que se usa por defecto en desarrollo local).
 */
@Configuration
@Profile("dev")
public class DataSeeder {

        @Bean
        CommandLineRunner seedDatabase(UsuarioRepository usuarioRepository,
                        RolRepository rolRepository,
                        CategoriaRepository categoriaRepository,
                        PasswordEncoder passwordEncoder) {
                return args -> {
                        Rol rolAdministrador = new Rol();
                        rolAdministrador.setNombre("ADMINISTRADOR");
                        rolAdministrador = rolRepository.save(rolAdministrador);

                        Rol rolCajero = new Rol();
                        rolCajero.setNombre("CAJERO");
                        rolCajero = rolRepository.save(rolCajero);

                        Rol rolCliente = new Rol();
                        rolCliente.setNombre("CLIENTE");
                        rolCliente = rolRepository.save(rolCliente);

                        Usuario admin = new Usuario();
                        admin.setUsername("admin");
                        admin.setPassword(passwordEncoder.encode("test1234"));
                        admin.setRoles(Set.of(rolAdministrador));
                        admin = usuarioRepository.save(admin);

                        Usuario cliente1 = new Usuario();
                        cliente1.setUsername("cliente1");
                        cliente1.setPassword(passwordEncoder.encode("test1234"));
                        cliente1.setRoles(Set.of(rolCliente));
                        cliente1 = usuarioRepository.save(cliente1);

                        Categoria categoria = new Categoria();
                        categoria.setNombre("Lácteos");
                        categoria = categoriaRepository.save(categoria);

                };
        }
}