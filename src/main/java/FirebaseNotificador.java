class FirebaseNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando Push Notification al dispositivo: " + destinatario);
        System.out.println("Contenido: " + mensaje);
        System.out.println("Push enviado exitosamente via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexión FCM...");
        return Math.random() > 0.1;
    }
}