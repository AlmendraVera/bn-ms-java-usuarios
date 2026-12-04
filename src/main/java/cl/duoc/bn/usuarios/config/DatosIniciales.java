package cl.duoc.bn.usuarios.config;

import cl.duoc.bn.usuarios.model.Rol;
import cl.duoc.bn.usuarios.repository.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final RolRepository rolRepository;

    public DatosIniciales(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public void run(String... args) {
        crearRolSiFalta("ADMIN", "ver,crear,editar,eliminar");
        crearRolSiFalta("OPERARIO", "ver,despachar");
        crearRolSiFalta("COMERCIO", "ver,crear-orden");
    }

    private void crearRolSiFalta(String nombre, String permisos) {
        if (!rolRepository.existsByNombre(nombre)) {
            rolRepository.save(new Rol(nombre, permisos));
        }
    }
}
