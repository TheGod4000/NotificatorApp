class FirebasePlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        switch(estilo.toLowerCase()) {
            case "urgente":
                return "🚨 " + mensaje + " 🚨";
            case "promocional":
                return "💰 " + mensaje + " 💰";
            default:
                return "📱 " + mensaje;
        }
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
