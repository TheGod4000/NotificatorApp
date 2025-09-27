class NexmoPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        switch(estilo.toLowerCase()) {
            case "urgente":
                return "¡ALERTA! " + mensaje;
            case "promocional":
                return "¡OFERTA ESPECIAL! " + mensaje;
            default:
                return mensaje;
        }
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}