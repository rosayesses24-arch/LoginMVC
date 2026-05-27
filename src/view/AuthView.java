package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class AuthView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblMensaje;
    private JButton btnRegistro;

    public AuthView() {
    setTitle("Login");
    setSize(500, 500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

   
    JPanel fondo = new JPanel(new GridBagLayout()) {
        private Image bg = new ImageIcon(getClass().getResource("/image/fondo.jpg")).getImage();

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
           g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    };

    
   
    JPanel panel = new JPanel(new GridBagLayout());
    panel.setPreferredSize(new Dimension(350, 400));
    panel.setBackground(new Color(0, 0, 0, 150));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    JLabel titulo = new JLabel("Bienvenido", JLabel.CENTER);
    titulo.setFont(new Font("Arial", Font.BOLD, 24));
    titulo.setForeground(Color.WHITE);

    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    panel.add(titulo, gbc);

    gbc.gridwidth = 1;
    gbc.gridy = 1;
    gbc.gridx = 0;

    JLabel user = new JLabel("Usuario:");
    user.setForeground(Color.WHITE);
    panel.add(user, gbc);

    gbc.gridx = 1;
    txtUsuario = new JTextField(15);
    panel.add(txtUsuario, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;

    JLabel pass = new JLabel("Contraseña:");
    pass.setForeground(Color.WHITE);
    panel.add(pass, gbc);

    gbc.gridx = 1;
    txtPassword = new JPasswordField(15);
    panel.add(txtPassword, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;

    btnLogin = new JButton("Acceder");
    btnLogin.setBackground(new Color(52, 152, 219));
    btnLogin.setForeground(Color.WHITE);
    panel.add(btnLogin, gbc);

    gbc.gridy = 4;
    lblMensaje = new JLabel(" ", JLabel.CENTER);
    lblMensaje.setForeground(Color.RED);
    panel.add(lblMensaje, gbc);
    
    btnRegistro = new JButton("Ir a registro");

    gbc.gridy = 5;
    panel.add(btnRegistro, gbc);
    
    fondo.add(panel, new GridBagConstraints());
    
    setContentPane(fondo);

}
    public String getUsuario() {
        return txtUsuario.getText();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }

    public void setMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    public void addLoginListener(ActionListener listener) {
        btnLogin.addActionListener(listener);
    }
    public void addRegistroListener(ActionListener listener) {
        btnRegistro.addActionListener(listener);
    }
    public void mostrarRegistro() {
    	JFrame registro = new JFrame("Registro");
        registro.setSize(400, 500);
        registro.setLocationRelativeTo(null);
        registro.setLayout(null);
        
        JLabel titulo = new JLabel("Registro");
        titulo.setBounds(120, 30, 200, 40);
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        registro.add(titulo);
        
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(50, 100, 100, 30);
        registro.add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(150, 100, 180, 30);
        registro.add(txtUser);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(50, 160, 100, 30);
        registro.add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(150, 160, 180, 30);
        registro.add(txtPass);

        JButton crear = new JButton("Crear cuenta");
        crear.setBounds(100, 250, 180, 40);
        registro.add(crear);

        JLabel mensaje = new JLabel("");
        mensaje.setBounds(80, 320, 250, 30);
        registro.add(mensaje);
        
        crear.addActionListener(e -> {

            boolean valido = true;

            String usuario = txtUser.getText();
            String password = new String(txtPass.getPassword());

            if(usuario.equals("") || usuario.contains(" ")) {
                txtUser.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
                valido = false;
            } else {
                txtUser.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            if(password.length() < 4) {
                txtPass.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
                valido = false;
            } else {
                txtPass.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            if(valido) {
                mensaje.setText("Registro exitoso");
            } else {
                mensaje.setText("Corrige los errores");
            }
        });

        registro.setVisible(true);
        
    }
}

   