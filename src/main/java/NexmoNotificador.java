class NexmoNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Nexmo] Enviando SMS al número: " + destinatario);
        System.out.println("Texto: " + mensaje);
        System.out.println("SMS enviado exitosamente via Nexmo");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Nexmo] Verificando conexión API...");
        return Math.random() > 0.1;
    }
}