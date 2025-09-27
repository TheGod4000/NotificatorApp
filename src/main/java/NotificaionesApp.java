public class NotificaionesApp {
        public static void main(String[] args) {
            System.out.println("=== SISTEMA DE NOTIFICACIONES MULTIPLATAFORMA ===\n");

            // Prueba 1: Email con SendGrid
            probarPlataforma("email", "sendgrid", "mailchimp",
                    new String[]{"SG-123456", "miempresa.com"},
                    "cliente@email.com", "Su orden #1234 está lista");

            // Prueba 2: SMS con Twilio
            probarPlataforma("sms", "twilio", "nexmo",
                    new String[]{"AC123456", "auth_token_123", "+1234567890"},
                    "+1987654321", "Código de verificación: 456789");

            // Prueba 3: Push con Firebase
            probarPlataforma("push", "firebase", "onesignal",
                    new String[]{"mi-proyecto-123", "AAAA123456"},
                    "device_token_abc123", "Nueva actualización disponible");
        }

        private static void probarPlataforma(String plataforma, String proveedorPrincipal,
                                             String proveedorBackup, String[] config, String destinatario, String mensaje) {

            System.out.println("=== PROBANDO: " + plataforma.toUpperCase() + " ===");

            NotificacionFactory factory = obtenerFactory(plataforma, proveedorPrincipal);
            NotificacionFactory backupFactory = obtenerFactory(plataforma, proveedorBackup);

            SistemaNotificaciones sistema = new SistemaNotificaciones(factory, backupFactory);
            sistema.inicializar();

            // Configurar sistema
            sistema.configurarSistema(config);

            System.out.println("\n--- Probando Plantilla ---");
            sistema.probarPlantilla("Mensaje de prueba");

            System.out.println("\n--- Enviando Notificación ---");
            sistema.enviarNotificacion(destinatario, mensaje);

            System.out.println("\n" + "=".repeat(50) + "\n");
        }

        private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
            String key = plataforma + "-" + proveedor;
            switch (key) {
                // Email
                case "email-sendgrid":
                    return new SendGridFactory();
                case "email-mailchimp":
                    return new MailChimpFactory();
                // SMS
                case "sms-twilio":
                    return new TwilioFactory();
                case "sms-nexmo":
                    return new NexmoFactory();
                // Push
                case "push-firebase":
                    return new FirebaseFactory();
                case "push-onesignal":
                    return new OneSignalFactory();
                default:
                    throw new IllegalArgumentException("Combinación no soportada: " + key);
            }
        }
    }

