class TwilioConfigurador implements Configurador {
    private String accountSid;
    private String authToken;
    private String fromNumber;

    @Override
    public void configurar(String[] parametros) {
        this.accountSid = parametros[0];
        this.authToken = parametros[1];
        this.fromNumber = parametros[2];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Twilio - SID: " + accountSid + ", Número: " + fromNumber;
    }
}
