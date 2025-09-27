class FirebaseConfigurador implements Configurador {
    private String projectId;
    private String serverKey;

    @Override
    public void configurar(String[] parametros) {
        this.projectId = parametros[0];
        this.serverKey = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - Project: " + projectId + ", Server Key: " + serverKey;
    }
}
