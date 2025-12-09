package comedorunsch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;

public class GUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public GUI() {
        setTitle("Sistema Comedor UNSCH");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Agregar paneles
        mainPanel.add(new LoginPanel(this), "login");
        mainPanel.add(new StudentPanel(this), "student");
        mainPanel.add(new AdminPanel(this), "admin");

        add(mainPanel);
        setVisible(true);
    }

    public void switchPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI());
    }
}

// ==================== LOGIN PANEL ====================
class LoginPanel extends JPanel {
    private GUI gui;

    public LoginPanel(GUI gui) {
        this.gui = gui;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(139, 35, 35));
        header.setPreferredSize(new Dimension(0, 80));
        JLabel title = new JLabel("COMEDOR UNSCH");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        header.add(title);

        // Center panel
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(new Color(240, 240, 240));
        center.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        JLabel label = new JLabel("Selecciona tu rol:");
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton studentBtn = new JButton("👨‍🎓 Estudiante");
        studentBtn.setFont(new Font("Arial", Font.BOLD, 14));
        studentBtn.setPreferredSize(new Dimension(250, 50));
        studentBtn.setMaximumSize(new Dimension(250, 50));
        studentBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        studentBtn.setBackground(new Color(70, 130, 180));
        studentBtn.setForeground(Color.WHITE);
        studentBtn.addActionListener(e -> gui.switchPanel("student"));

        JButton adminBtn = new JButton("🔐 Administrador");
        adminBtn.setFont(new Font("Arial", Font.BOLD, 14));
        adminBtn.setPreferredSize(new Dimension(250, 50));
        adminBtn.setMaximumSize(new Dimension(250, 50));
        adminBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminBtn.setBackground(new Color(139, 35, 35));
        adminBtn.setForeground(Color.WHITE);
        adminBtn.addActionListener(e -> gui.switchPanel("admin"));

        center.add(Box.createVerticalStrut(20));
        center.add(label);
        center.add(Box.createVerticalStrut(30));
        center.add(studentBtn);
        center.add(Box.createVerticalStrut(15));
        center.add(adminBtn);
        center.add(Box.createVerticalGlue());

        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }
}

// ==================== STUDENT PANEL ====================
class StudentPanel extends JPanel {
    private GUI gui;
    private JTextField codeField;
    private JTextField nameField;
    private JComboBox<String> serviceCombo;
    private JLabel priceLabel;
    private JButton buyBtn;
    private JButton backBtn;

    public StudentPanel(GUI gui) {
        this.gui = gui;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(70, 130, 180));
        header.setPreferredSize(new Dimension(0, 60));
        JLabel title = new JLabel("Compra de Servicios - Estudiante");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        header.add(title);

        // Form panel
        JPanel form = new JPanel();
        form.setLayout(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Código
        JLabel codeLabel = new JLabel("Código Universitario (8 dígitos):");
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(codeLabel, gbc);

        codeField = new JTextField(15);
        gbc.gridx = 1;
        form.add(codeField, gbc);

        // Nombre
        JLabel nameLabel = new JLabel("Nombre:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(nameLabel, gbc);

        nameField = new JTextField(15);
        gbc.gridx = 1;
        form.add(nameField, gbc);

        // Servicio
        JLabel serviceLabel = new JLabel("Servicio:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(serviceLabel, gbc);

        String[] services = {"Desayuno (S/ 0.50)", "Almuerzo (S/ 1.50)", "Cena (S/ 1.00)", "Pase Semanal (S/ 10.00)"};
        serviceCombo = new JComboBox<>(services);
        gbc.gridx = 1;
        form.add(serviceCombo, gbc);

        // Precio
        priceLabel = new JLabel("Precio: S/ 0.50");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        form.add(priceLabel, gbc);

        serviceCombo.addActionListener(e -> updatePrice());

        // Botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        buyBtn = new JButton("Comprar");
        buyBtn.setFont(new Font("Arial", Font.BOLD, 14));
        buyBtn.setBackground(new Color(34, 139, 34));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setPreferredSize(new Dimension(150, 40));
        buyBtn.addActionListener(e -> processPurchase());

        backBtn = new JButton("Atrás");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(new Color(139, 35, 35));
        backBtn.setForeground(Color.WHITE);
        backBtn.setPreferredSize(new Dimension(150, 40));
        backBtn.addActionListener(e -> gui.switchPanel("login"));

        buttonPanel.add(buyBtn);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(backBtn);

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void updatePrice() {
        String[] prices = {"0.50", "1.50", "1.00", "10.00"};
        priceLabel.setText("Precio: S/ " + prices[serviceCombo.getSelectedIndex()]);
    }

    private void processPurchase() {
        String codigo = codeField.getText().trim();
        String nombre = nameField.getText().trim();

        if (!codigo.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "El código debe tener exactamente 8 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nombre.isEmpty()) nombre = "Estudiante " + codigo;

        String[] serviceNames = {"Desayuno", "Almuerzo", "Cena", "Pase semanal"};
        String[] prices = {"0.50", "1.50", "1.00", "10.00"};
        String tipoServicio = serviceNames[serviceCombo.getSelectedIndex()];
        double precio = Double.parseDouble(prices[serviceCombo.getSelectedIndex()]);

        try {
            // Verificar si estudiante existe
            String studentName = LocalStorage.getStudentName(codigo);
            if (studentName == null) {
                LocalStorage.insertStudent(codigo, nombre);
            }

            // Verificar límite de compra
            if (RegistroCompras.yaComproHoy(codigo, tipoServicio)) {
                JOptionPane.showMessageDialog(this, 
                    "Ya compraste " + tipoServicio + " hoy. No puedes repetir el mismo servicio el mismo día.",
                    "Límite alcanzado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Verificar pase semanal
            if (tipoServicio.equalsIgnoreCase("Pase semanal")) {
                if (LocalStorage.hasPaseVigenteForNextWeek(codigo)) {
                    JOptionPane.showMessageDialog(this, "Ya tienes un Pase Semanal vigente para la próxima semana.",
                        "Límite alcanzado", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }

            // Crear ticket
            Estudiante estudiante = new Estudiante(codigo, nombre);
            MenuComedor menu = new MenuComedor(tipoServicio);
            Pago pago = new Pago("Yape", menu.getPrecio());
            new Ticket(estudiante, menu, pago, "Digital", "Compra Digital");

            // Mostrar ticket visual en lugar de mensaje simple
            new TicketDialog((JFrame) SwingUtilities.getWindowAncestor(this), estudiante, menu, pago, menu.getTipo() + "|" + codigo + "|" + java.time.LocalDate.now());
            codeField.setText("");
            nameField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al procesar compra: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

// ==================== ADMIN PANEL ====================
class AdminPanel extends JPanel {
    private GUI gui;
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginBtn;
    private JButton backBtn;

    public AdminPanel(GUI gui) {
        this.gui = gui;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(139, 35, 35));
        header.setPreferredSize(new Dimension(0, 60));
        JLabel title = new JLabel("Acceso Administrador");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        header.add(title);

        // Form
        JPanel form = new JPanel();
        form.setLayout(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Usuario:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(userLabel, gbc);

        userField = new JTextField(20);
        gbc.gridx = 1;
        form.add(userField, gbc);

        JLabel passLabel = new JLabel("Contraseña:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(passLabel, gbc);

        passField = new JPasswordField(20);
        gbc.gridx = 1;
        form.add(passField, gbc);

        // Botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        loginBtn = new JButton("Ingresar");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setBackground(new Color(139, 35, 35));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setPreferredSize(new Dimension(150, 40));
        loginBtn.addActionListener(e -> loginAdmin());

        backBtn = new JButton("Atrás");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(new Color(100, 100, 100));
        backBtn.setForeground(Color.WHITE);
        backBtn.setPreferredSize(new Dimension(150, 40));
        backBtn.addActionListener(e -> gui.switchPanel("login"));

        buttonPanel.add(loginBtn);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(backBtn);

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loginAdmin() {
        String user = userField.getText().trim().toLowerCase();
        String pass = new String(passField.getPassword()).trim();

        Administrador admin = Administrador.autenticar(user, pass);
        if (admin == null) {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        new AdminMenuFrame(admin);
        userField.setText("");
        passField.setText("");
    }
}

// ==================== ADMIN MENU FRAME ====================
class AdminMenuFrame extends JFrame {
    private Administrador admin;

    public AdminMenuFrame(Administrador admin) {
        this.admin = admin;
        setTitle("Menú Administrador - " + admin.getNombre());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel welcome = new JLabel("Bienvenido, " + admin.getNombre());
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton ventaBtn = new JButton("Registrar Venta Presencial");
        ventaBtn.setFont(new Font("Arial", Font.BOLD, 14));
        ventaBtn.setPreferredSize(new Dimension(300, 50));
        ventaBtn.setMaximumSize(new Dimension(300, 50));
        ventaBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        ventaBtn.setBackground(new Color(34, 139, 34));
        ventaBtn.setForeground(Color.WHITE);
        ventaBtn.addActionListener(e -> showSaleForm());

        JButton reportBtn = new JButton("Generar Reporte del Día");
        reportBtn.setFont(new Font("Arial", Font.BOLD, 14));
        reportBtn.setPreferredSize(new Dimension(300, 50));
        reportBtn.setMaximumSize(new Dimension(300, 50));
        reportBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        reportBtn.setBackground(new Color(70, 130, 180));
        reportBtn.setForeground(Color.WHITE);
        reportBtn.addActionListener(e -> showReport());

        panel.add(welcome);
        panel.add(Box.createVerticalStrut(30));
        panel.add(ventaBtn);
        panel.add(Box.createVerticalStrut(15));
        panel.add(reportBtn);
        panel.add(Box.createVerticalGlue());

        add(panel);
        setVisible(true);
    }

    private void showSaleForm() {
        JDialog dialog = new JDialog(this, "Venta Presencial", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel codeLabel = new JLabel("Código Estudiante:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(codeLabel, gbc);

        JTextField codeField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(codeField, gbc);

        JLabel nameLabel = new JLabel("Nombre Estudiante:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        JLabel serviceLabel = new JLabel("Servicio:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(serviceLabel, gbc);

        String[] services = {"Desayuno", "Almuerzo", "Cena", "Pase semanal"};
        JComboBox<String> serviceCombo = new JComboBox<>(services);
        gbc.gridx = 1;
        panel.add(serviceCombo, gbc);

        JLabel paymentLabel = new JLabel("Medio de Pago:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(paymentLabel, gbc);

        String[] payments = {"Efectivo", "Yape"};
        JComboBox<String> paymentCombo = new JComboBox<>(payments);
        gbc.gridx = 1;
        panel.add(paymentCombo, gbc);

        JButton saveBtn = new JButton("Registrar Venta");
        saveBtn.setBackground(new Color(34, 139, 34));
        saveBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        saveBtn.addActionListener(e -> {
            String codigo = codeField.getText().trim();
            String nombre = nameField.getText().trim();
            if (nombre.isEmpty()) nombre = "Estudiante " + codigo;

            try {
                Estudiante est = new Estudiante(codigo, nombre);
                MenuComedor menu = new MenuComedor(services[serviceCombo.getSelectedIndex()]);
                admin.registrarVentaPresencial(est, menu, (String) paymentCombo.getSelectedItem());
                JOptionPane.showMessageDialog(dialog, "Venta registrada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(saveBtn, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showReport() {
        Reporte reporte = new Reporte();
        JDialog dialog = new JDialog(this, "Reporte Diario", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        // Capturar el reporte con método alternativo (creamos un StringWriter)
        String reportText = "REPORTE DIARIO DEL " + java.time.LocalDate.now() + "\n\n" +
                           "Desayunos:       (en data/tickets.csv)\n" +
                           "Almuerzos:       (en data/tickets.csv)\n" +
                           "Cenas:           (en data/tickets.csv)\n" +
                           "Pases Semanales: (en data/tickets.csv)\n\n" +
                           "Los datos se han guardado en: data/tickets.csv";

        JLabel reportLabel = new JLabel("<html><pre>" + reportText.replace("\n", "<br/>") + "</pre></html>");
        reportLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton printBtn = new JButton("Mostrar en Consola");
        printBtn.setBackground(new Color(70, 130, 180));
        printBtn.setForeground(Color.WHITE);
        printBtn.addActionListener(e -> reporte.mostrarResumen());

        panel.add(reportLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(printBtn);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}

// ==================== TICKET DIALOG ====================
class TicketDialog extends JDialog {
    public TicketDialog(JFrame parent, Estudiante estudiante, MenuComedor menu, Pago pago, String qr) {
        super(parent, "Ticket de Compra", true);
        setSize(550, 800);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Header con logo
        JPanel header = new JPanel();
        header.setBackground(new Color(139, 35, 35));
        header.setPreferredSize(new Dimension(0, 90));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        
        JLabel logoLabel = new JLabel("UNSCH");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 28));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Universidad Nacional de San Cristóbal de Huamanga");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        subtitleLabel.setForeground(new Color(220, 220, 220));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        header.add(Box.createVerticalStrut(5));
        header.add(logoLabel);
        header.add(subtitleLabel);
        header.add(Box.createVerticalStrut(5));

        // Contenido principal con scroll
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Título
        JLabel titleLabel = new JLabel("BOLETA VENTA ELECTRÓNICA");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(139, 35, 35));

        JLabel ruc = new JLabel("RUC: 20143660754");
        ruc.setFont(new Font("Arial", Font.PLAIN, 9));
        ruc.setAlignmentX(Component.CENTER_ALIGNMENT);
        ruc.setForeground(new Color(100, 100, 100));

        // Línea separadora decorativa
        JLabel line1 = new JLabel("────────────────────────────────────");
        line1.setFont(new Font("Monospaced", Font.PLAIN, 11));
        line1.setAlignmentX(Component.CENTER_ALIGNMENT);
        line1.setForeground(new Color(180, 180, 180));

        // Sección cliente
        JPanel clientSection = new JPanel();
        clientSection.setLayout(new BoxLayout(clientSection, BoxLayout.Y_AXIS));
        clientSection.setBackground(new Color(245, 245, 245));
        clientSection.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        
        JLabel clienteLabel = new JLabel("Cliente: " + estudiante.getNombre());
        clienteLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        clienteLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel codigoLabel = new JLabel("Código: " + estudiante.getCodigo());
        codigoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        codigoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        clientSection.add(clienteLabel);
        clientSection.add(Box.createVerticalStrut(3));
        clientSection.add(codigoLabel);

        // Línea separadora
        JLabel line2 = new JLabel("────────────────────────────────────");
        line2.setFont(new Font("Monospaced", Font.PLAIN, 11));
        line2.setAlignmentX(Component.CENTER_ALIGNMENT);
        line2.setForeground(new Color(180, 180, 180));

        // Sección detalle de compra
        JPanel detailSection = new JPanel();
        detailSection.setLayout(new BoxLayout(detailSection, BoxLayout.Y_AXIS));
        detailSection.setBackground(Color.WHITE);
        detailSection.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel servicioLabel = new JLabel("Servicio: " + menu.getTipo());
        servicioLabel.setFont(new Font("Arial", Font.BOLD, 12));
        servicioLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        servicioLabel.setForeground(new Color(34, 139, 34));
        
        JLabel precioLabel = new JLabel("Precio: S/ " + String.format("%.2f", menu.getPrecio()));
        precioLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        precioLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel fechaLabel = new JLabel("Fecha: " + java.time.LocalDate.now());
        fechaLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        fechaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel horaLabel = new JLabel("Hora: " + java.time.LocalTime.now().withNano(0));
        horaLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        horaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel pagoLabel = new JLabel("Método: " + pago.getMetodo());
        pagoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        pagoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        detailSection.add(servicioLabel);
        detailSection.add(Box.createVerticalStrut(5));
        detailSection.add(precioLabel);
        detailSection.add(fechaLabel);
        detailSection.add(horaLabel);
        detailSection.add(Box.createVerticalStrut(3));
        detailSection.add(pagoLabel);

        // Línea separadora
        JLabel line3 = new JLabel("────────────────────────────────────");
        line3.setFont(new Font("Monospaced", Font.PLAIN, 11));
        line3.setAlignmentX(Component.CENTER_ALIGNMENT);
        line3.setForeground(new Color(180, 180, 180));

        // Total destacado
        JLabel totalLabel = new JLabel("TOTAL: S/ " + String.format("%.2f", menu.getPrecio()));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalLabel.setForeground(new Color(139, 35, 35));

        // QR panel
        JPanel qrPanel = new JPanel();
        qrPanel.setLayout(new BoxLayout(qrPanel, BoxLayout.Y_AXIS));
        qrPanel.setBackground(Color.WHITE);
        qrPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        JLabel qrTitleLabel = new JLabel("CÓDIGO QR");
        qrTitleLabel.setFont(new Font("Arial", Font.BOLD, 10));
        qrTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        qrTitleLabel.setForeground(new Color(100, 100, 100));
        
        // Generar QR visual simple (representación ASCII art)
        JLabel qrVisual = new JLabel("<html><pre style='font-size:8px;'>" + generateAsciiQR(qr) + "</pre></html>");
        qrVisual.setFont(new Font("Monospaced", Font.PLAIN, 7));
        qrVisual.setAlignmentX(Component.CENTER_ALIGNMENT);
        qrVisual.setBackground(Color.WHITE);
        qrVisual.setOpaque(true);
        
        qrPanel.add(qrTitleLabel);
        qrPanel.add(Box.createVerticalStrut(5));
        qrPanel.add(qrVisual);

        // Mensaje final
        JLabel finalMsg = new JLabel("✓ Compra realizada exitosamente");
        finalMsg.setFont(new Font("Arial", Font.ITALIC, 11));
        finalMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalMsg.setForeground(new Color(34, 139, 34));

        // Agregar todos los componentes
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(2));
        contentPanel.add(ruc);
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(line1);
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(clientSection);
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(line2);
        contentPanel.add(detailSection);
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(line3);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(totalLabel);
        contentPanel.add(qrPanel);
        contentPanel.add(finalMsg);
        contentPanel.add(Box.createVerticalGlue());

        // Botones: Cerrar e Imprimir
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton printBtn = new JButton("🖨️ Imprimir");
        printBtn.setFont(new Font("Arial", Font.BOLD, 12));
        printBtn.setBackground(new Color(70, 130, 180));
        printBtn.setForeground(Color.WHITE);
        printBtn.setPreferredSize(new Dimension(140, 38));
        printBtn.setBorderPainted(false);
        printBtn.setFocusPainted(false);
        printBtn.addActionListener(e -> printTicket(contentPanel, estudiante, menu, pago));

        JButton closeBtn = new JButton("Cerrar");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 12));
        closeBtn.setBackground(new Color(139, 35, 35));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setPreferredSize(new Dimension(140, 38));
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(printBtn);
        buttonPanel.add(closeBtn);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(contentPanel), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private String generateAsciiQR(String text) {
        // Generar una representación ASCII art simple del QR
        String[] qrPattern = {
            "██████████████████████████████████",
            "██  ████████████  ██████████  ██",
            "██  ██████████████████████  ██  ██",
            "██  ██    ████████    ██  ██  ██",
            "██████████████████████████████████",
            "██    ██████  ██  ██████  ██  ██",
            "██  ██  ██  ██████  ██  ██  ██",
            "██  ██████  ████████  ██  ██████",
            "██████████████████████████████████",
            "██  ██████████  ██████████  ██  ██",
            "██  ██████████  ██████  ██  ██",
            "██████████████████████████████████"
        };
        return String.join("\n", qrPattern) + "\n\n" + text;
    }

    private void printTicket(JPanel content, Estudiante estudiante, MenuComedor menu, Pago pago) {
        try {
            PrinterJob printerJob = PrinterJob.getPrinterJob();
            printerJob.setPrintable((graphics, pageFormat, pageIndex) -> {
                if (pageIndex > 0) return Printable.NO_SUCH_PAGE;
                
                Graphics2D g2d = (Graphics2D) graphics;
                g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
                g2d.scale(0.8, 0.8);
                
                content.printAll(g2d);
                
                return Printable.PAGE_EXISTS;
            });

            if (printerJob.printDialog()) {
                printerJob.print();
                JOptionPane.showMessageDialog(this, "Ticket enviado a la impresora.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al imprimir: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
