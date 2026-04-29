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
}

   