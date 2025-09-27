class SistemaNotificaciones {
    private NotificacionFactory factory;
    private NotificacionFactory backupFactory;
    private Notificador notificador;
    private Configurador configurador;
    private Plantilla plantilla;

    public SistemaNotificaciones(NotificacionFactory factory) {
        this.factory = factory;
    }

    public SistemaNotificaciones(NotificacionFactory factory, NotificacionFactory backupFactory) {
        this.factory = factory;
        this.backupFactory = backupFactory;
    }

    public void inicializar() {
        this.notificador = factory.crearNotificador();
        this.configurador = factory.crearConfigurador();
        this.plantilla = factory.crearPlantilla();
    }

    public void configurarSistema(String[] parametros) {
        configurador.configurar(parametros);
        System.out.println("Configuración: " + configurador.obtenerConfiguracion());
    }

    public void enviarNotificacion(String destinatario, String mensaje) {
        if (notificador.verificarConexion()) {
            String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeFormateado);
        } else {
            System.out.println("Error: Proveedor principal no disponible");
            if (backupFactory != null) {
                System.out.println("Cambiando a proveedor alternativo...");
                usarProveedorAlternativo(destinatario, mensaje);
            } else {
                System.out.println("No hay proveedor alternativo configurado");
            }
        }
    }

    private void usarProveedorAlternativo(String destinatario, String mensaje) {
        Notificador backupNotificador = backupFactory.crearNotificador();
        Plantilla backupPlantilla = backupFactory.crearPlantilla();

        // Mantener el mismo estilo
        backupPlantilla.setEstilo("urgente");

        if (backupNotificador.verificarConexion()) {
            String mensajeFormateado = backupPlantilla.aplicarPlantilla(mensaje);
            backupNotificador.enviar(destinatario, mensajeFormateado);
        } else {
            System.out.println("Error: Proveedor alternativo tampoco disponible");
        }
    }

    public void probarPlantilla(String mensaje) {
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }
}