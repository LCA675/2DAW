package com.feria.lauracalle.config;

import com.feria.lauracalle.modelo.*;
import com.feria.lauracalle.repositorio.CasetaRepositorio;
import com.feria.lauracalle.repositorio.ResenaRepositorio;
import com.feria.lauracalle.repositorio.UsuarioRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Configuration
public class CargaDatosIniciales {

    @Bean
    CommandLineRunner precargarDatos(CasetaRepositorio casetaRepositorio,
                                     UsuarioRepositorio usuarioRepositorio,
                                     ResenaRepositorio resenaRepositorio) {
        return args -> {
            if (casetaRepositorio.count() > 0) {
                return; //si ya hay datos no se carga nada
            }

            //usuarios
            List<Usuario> usuarios = usuarioRepositorio.saveAll(List.of(
                    crearUsuario("lolaflores", "Lola", "Flores Ruiz", RolUsuario.SOCIO),
                    crearUsuario("manuelsevilla", "Manuel", "García Pérez", RolUsuario.SOCIO),
                    crearUsuario("rociotriana", "Rocío", "Jiménez Díaz", RolUsuario.PERIODISTA),
                    crearUsuario("curroferia", "Curro", "Romero Vega", RolUsuario.PRESIDENTE),
                    crearUsuario("carmenalbero", "Carmen", "Sánchez Mora", RolUsuario.FERIANTE),
                    crearUsuario("pepelunares", "Pepe", "Martín López", RolUsuario.USUARIO_N)));

            //casetas con sus direcciones
            List<Caseta> casetas = casetaRepositorio.saveAll(List.of(
                    crearCaseta("La Pecera", 120, "96.00", true, "Antonio Bienvenida", 40, 42, 44),
                    crearCaseta("Los del Albero", 60, "48.50", false, "Pascual Márquez", 125),
                    crearCaseta("El Farolillo", 200, "144.00", true, "Juan Belmonte", 10, 12),
                    crearCaseta("Amigos de Triana", 45, "48.00", false, "Gitanillo de Triana", 7),
                    //caseta sin reseñas, se puede borrar sin romper la integridad referencial
                    crearCaseta("La Recién Llegada", 30, "24.00", false, "Chicuelo", 3)));

            //reseñas, solo en las 4 primeras casetas
            EstadoResena[] estados = {EstadoResena.PUBLICADA, EstadoResena.PUBLICADA,
                    EstadoResena.PENDIENTE, EstadoResena.OCULTA};
            String[] mensajes = {
                    "El mejor rebujito de todo el Real, y el servicio muy rápido.",
                    "Buen ambiente, aunque a medianoche no cabía un alfiler.",
                    "Las sevillanas en directo, una maravilla.",
                    "El pescaíto frito estaba un poco frío.",
                    "Trato muy cercano, nos sentimos como en casa.",
                    "Caseta preciosa, con farolillos y flores por todas partes.",
                    "La música estaba demasiado alta para poder hablar.",
                    "Los montaditos de pringá, espectaculares.",
                    "Precio razonable para estar en plena feria.",
                    "Nos dejaron pasar sin ser socios, muy amables.",
                    "La cola para entrar fue eterna.",
                    "Gran ambiente familiar por la tarde, ideal para niños.",
                    "El rebujito sin hielo, una pena.",
                    "Los camareros, unos artistas.",
                    "Repetiremos el año que viene sin duda.",
                    "Muy limpia y bien organizada.",
                    "Faltaban sillas a la hora de la cena.",
                    "Tortilla de patatas de las que no se olvidan.",
                    "Buen sitio para descansar entre paseo y paseo.",
                    "Bailamos hasta las tantas, inolvidable.",
                    "Algo cara, pero merece la pena.",
                    "La decoración de este año, lo más bonito del Real.",
                    "Nos atendieron tarde y mal.",
                    "Una caseta con mucho arte."
            };

            List<Resena> resenas = new ArrayList<>();
            for (int i = 0; i < mensajes.length; i++) {
                Resena r = new Resena();
                r.setMensaje(mensajes[i]);
                r.setEstrellas(1 + (i * 3) % 5);
                r.setFechaPublicacion(LocalDate.of(2026, 4, 19 + i % 7));
                r.setEstado(estados[i % estados.length]);
                r.setCaseta(casetas.get(i % 4));
                r.setUsuario(usuarios.get(i % usuarios.size()));
                resenas.add(r);
            }
            resenaRepositorio.saveAll(resenas);
        };
    }

    private Usuario crearUsuario(String nombreUsuario, String nombre, String apellidos, RolUsuario rol) {
        Usuario u = new Usuario();
        u.setNombreUsuario(nombreUsuario);
        u.setNombre(nombre);
        u.setApellidos(apellidos);
        u.setCorreo(nombreUsuario + "@correo.es");
        u.setTelefono("600000000");
        u.setFechaRegistro(LocalDate.of(2026, 3, 1));
        u.setRol(rol);
        return u;
    }

    private Caseta crearCaseta(String nombre, int numSocios, String metros, boolean publica,
                               String calle, Integer... numeros) {
        Caseta c = new Caseta();
        c.setNombre(nombre);
        c.setNumSocios(numSocios);
        c.setMetrosCuadrados(new BigDecimal(metros));
        c.setFechaAlta(LocalDate.of(2026, 1, 15));
        c.setPublica(publica);
        for (Integer numero : numeros) { //una caseta puede tener varios numeros (por ej: 40-42-44)
            Direccion d = new Direccion();
            d.setCalle(calle);
            d.setNumero(numero);
            c.anadirDireccion(d);
        }
        return c;
    }
}
