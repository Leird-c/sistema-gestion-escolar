package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.dto.DashboardResumenDTO;
import pe.edu.enamba.repository.*;

@Service
public class DashboardService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private TallerRepository tallerRepository;

    @Autowired
    private IncidenciaRepository incidenciaRepository;

    public DashboardResumenDTO obtenerResumen() {
        long totalEstudiantes = estudianteRepository.count();
        long totalDocentes = usuarioRepository.findByRol("DOCENTE").size();
        long totalGrupos = grupoRepository.count();
        long totalMaterias = materiaRepository.count();
        long totalTalleres = tallerRepository.count();
        long totalIncidencias = incidenciaRepository.count();

        return new DashboardResumenDTO(
                totalEstudiantes,
                totalDocentes,
                totalGrupos,
                totalMaterias,
                totalTalleres,
                totalIncidencias
        );
    }
}