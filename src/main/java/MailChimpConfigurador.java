class MailChimpConfigurador implements Configurador {
    private String serverPrefix;
    private String apiKey;

    @Override
    public void configurar(String[] parametros) {
        this.serverPrefix = parametros[0];
        this.apiKey = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - Server: " + serverPrefix + ", API Key: " + apiKey;
    }
}