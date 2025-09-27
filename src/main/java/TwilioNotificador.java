class TwilioNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando SMS al número: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Twilio");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexión API...");
        return Math.random() > 0.1;
    }
}