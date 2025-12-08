class Consulta {
    private int ci;
    private String nombrePaciente;
    private String apellidoPaciente;
    private int idMed;
    private int dia;
    private String mes;
    private int anio;
    
    public Consulta(int ci, String nombrePaciente, String apellidoPaciente, 
                   int idMed, int dia, String mes, int anio) {
        this.ci = ci;
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.idMed = idMed;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getCi() { return ci; }
    public String getNombrePaciente() { return nombrePaciente; }
    public String getApellidoPaciente() { return apellidoPaciente; }
    public int getIdMed() { return idMed; }
    public int getDia() { return dia; }
    public String getMes() { return mes; }
    public int getAnio() { return anio; }
    
    public void setCi(int ci) { this.ci = ci; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }
    public void setApellidoPaciente(String apellidoPaciente) { this.apellidoPaciente = apellidoPaciente; }
    public void setIdMed(int idMed) { this.idMed = idMed; }
    public void setDia(int dia) { this.dia = dia; }
    public void setMes(String mes) { this.mes = mes; }
    public void setAnio(int anio) { this.anio = anio; }

    public String toCSV() {
        return ci + "," + nombrePaciente + "," + apellidoPaciente + "," + 
               idMed + "," + dia + "," + mes + "," + anio;
    }

    public static Consulta fromCSV(String csvLine) {
        String[] datos = csvLine.split(",");
        return new Consulta(
            Integer.parseInt(datos[0]),
            datos[1],
            datos[2],
            Integer.parseInt(datos[3]),
            Integer.parseInt(datos[4]),
            datos[5],
            Integer.parseInt(datos[6])
        );
    }

    public boolean esFestiva() {
        return (dia == 25 && mes.equalsIgnoreCase("Diciembre")) || 
               (dia == 1 && mes.equalsIgnoreCase("Enero"));
    }
}