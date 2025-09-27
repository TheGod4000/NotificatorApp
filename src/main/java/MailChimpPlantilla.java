class MailChimpPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        switch(estilo.toLowerCase()) {
            case "urgente":
                return "*** URGENTE *** " + mensaje;
            case "promocional":
                return "PROMOCIÓN ESPECIAL: " + mensaje;
            default:
                return "Estimado cliente: " + mensaje;
        }
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
