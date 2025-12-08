class Medico {
    private int idMed;
    private String nombreMed;
    private String apellidoMed;
    private int aniosExperiencia;
    
    public Medico(int idMed, String nombreMed, String apellidoMed, int aniosExperiencia) {
        this.idMed = idMed;
        this.nombreMed = nombreMed;
        this.apellidoMed = apellidoMed;
        this.aniosExperiencia = aniosExperiencia;
    }

    public int getIdMed() { return idMed; }
    public String getNombreMed() { return nombreMed; }
    public String getApellidoMed() { return apellidoMed; }
    public int getAniosExperiencia() { return aniosExperiencia; }
    
    public void setIdMed(int idMed) { this.idMed = idMed; }
    public void setNombreMed(String nombreMed) { this.nombreMed = nombreMed; }
    public void setApellidoMed(String apellidoMed) { this.apellidoMed = apellidoMed; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public String toCSV() {
        return idMed + "," + nombreMed + "," + apellidoMed + "," + aniosExperiencia;
    }
    public static Medico fromCSV(String csvLine) {
        String[] datos = csvLine.split(",");
        return new Medico(
            Integer.parseInt(datos[0]),
            datos[1],
            datos[2],
            Integer.parseInt(datos[3])
        );
    }
}