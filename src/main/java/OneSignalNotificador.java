class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando Push Notification al usuario: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexión API...");
        return Math.random() > 0.1;
    }
}
