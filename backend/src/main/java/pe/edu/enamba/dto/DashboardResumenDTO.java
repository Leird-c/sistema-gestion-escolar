package pe.edu.enamba.dto;

public class DashboardResumenDTO {
    private long totalEstudiantes;
    private long totalDocentes;
    private long totalGrupos;
    private long totalMaterias;
    private long totalTalleres;
    private long totalIncidencias;

    public DashboardResumenDTO() {}

    public DashboardResumenDTO(long totalEstudiantes, long totalDocentes, long totalGrupos,
                               long totalMaterias, long totalTalleres, long totalIncidencias) {
        this.totalEstudiantes = totalEstudiantes;
        this.totalDocentes = totalDocentes;
        this.totalGrupos = totalGrupos;
        this.totalMaterias = totalMaterias;
        this.totalTalleres = totalTalleres;
        this.totalIncidencias = totalIncidencias;
    }

    public long getTotalEstudiantes() { return totalEstudiantes; }
    public void setTotalEstudiantes(long totalEstudiantes) { this.totalEstudiantes = totalEstudiantes; }

    public long getTotalDocentes() { return totalDocentes; }
    public void setTotalDocentes(long totalDocentes) { this.totalDocentes = totalDocentes; }

    public long getTotalGrupos() { return totalGrupos; }
    public void setTotalGrupos(long totalGrupos) { this.totalGrupos = totalGrupos; }

    public long getTotalMaterias() { return totalMaterias; }
    public void setTotalMaterias(long totalMaterias) { this.totalMaterias = totalMaterias; }

    public long getTotalTalleres() { return totalTalleres; }
    public void setTotalTalleres(long totalTalleres) { this.totalTalleres = totalTalleres; }

    public long getTotalIncidencias() { return totalIncidencias; }
    public void setTotalIncidencias(long totalIncidencias) { this.totalIncidencias = totalIncidencias; }
}