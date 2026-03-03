package com.api.videojuegos.config;

import com.api.videojuegos.entity.Desarrolladora;
import com.api.videojuegos.entity.Genero;
import com.api.videojuegos.entity.Videojuego;
import com.api.videojuegos.repository.DesarrolladoraRepository;
import com.api.videojuegos.repository.VideojuegoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(DesarrolladoraRepository desRepo, VideojuegoRepository vjRepo) {
        return args -> {
            // Crear desarrolladoras de ejemplo
            Desarrolladora ea = new Desarrolladora();
            ea.setNombre("Electronic Arts");
            ea.setSitioWeb("https://www.ea.com");
            desRepo.save(ea);

            Desarrolladora nintendo = new Desarrolladora();
            nintendo.setNombre("Nintendo");
            nintendo.setSitioWeb("https://www.nintendo.com");
            desRepo.save(nintendo);

            Desarrolladora cdProjekt = new Desarrolladora();
            cdProjekt.setNombre("CD Projekt Red");
            cdProjekt.setSitioWeb("https://www.cdprojektred.com");
            desRepo.save(cdProjekt);

            // Crear videojuegos de ejemplo
            Videojuego fifa = new Videojuego();
            fifa.setTitulo("FIFA 24");
            fifa.setPrecio(59.99);
            fifa.setCodigoRegistro("EA-FIFA-2024");
            fifa.setGenero(Genero.DEPORTES);
            fifa.setDesarrolladora(ea);
            vjRepo.save(fifa);

            Videojuego zelda = new Videojuego();
            zelda.setTitulo("The Legend of Zelda: Tears of the Kingdom");
            zelda.setPrecio(69.99);
            zelda.setCodigoRegistro("NIN-ZELDA-TOTK");
            zelda.setGenero(Genero.ACCION);
            zelda.setDesarrolladora(nintendo);
            vjRepo.save(zelda);

            Videojuego witcher = new Videojuego();
            witcher.setTitulo("The Witcher 3: Wild Hunt");
            witcher.setPrecio(39.99);
            witcher.setCodigoRegistro("CDP-WITCHER3");
            witcher.setGenero(Genero.RPG);
            witcher.setDesarrolladora(cdProjekt);
            vjRepo.save(witcher);

            Videojuego mario = new Videojuego();
            mario.setTitulo("Super Mario Odyssey");
            mario.setPrecio(49.99);
            mario.setCodigoRegistro("NIN-MARIO-ODS");
            mario.setGenero(Genero.ACCION);
            mario.setDesarrolladora(nintendo);
            vjRepo.save(mario);

            Videojuego starcraft = new Videojuego();
            starcraft.setTitulo("StarCraft II");
            starcraft.setPrecio(19.99);
            starcraft.setCodigoRegistro("BLZ-SC2-2024");
            starcraft.setGenero(Genero.ESTRATEGIA);
            starcraft.setDesarrolladora(ea);
            vjRepo.save(starcraft);

            System.out.println("✅ Datos de ejemplo cargados exitosamente.");
            System.out.println("📡 API lista en: http://localhost:8080/api/videojuegos");
            System.out.println("🗄️  H2 Console: http://localhost:8080/h2-console");
        };
    }
}
