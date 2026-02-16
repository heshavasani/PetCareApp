import java.awt.*;
import java.awt.event.*;

class FirstPage extends Frame implements ActionListener {
    Button login, about, exit;
    Label heading, tagline;

    FirstPage(String title) {
        super(title);
        setLayout(null);
        setBackground(new Color(245, 250, 255)); 

        
        heading = new Label(" WELCOME TO PETCO ", Label.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 26));
        heading.setBounds(70, 80, 350, 40);
        add(heading);

        
        tagline = new Label("Your one-stop care hub for your furry friends ", Label.CENTER);
        tagline.setFont(new Font("SansSerif", Font.ITALIC, 14));
        tagline.setBounds(30, 130, 440, 25);
        add(tagline);

        
        login = new Button("Log In");
        login.setBackground(new Color(173, 216, 230));
        login.setFont(new Font("Dialog", Font.BOLD, 14));
        login.setBounds(180, 200, 120, 40);
        login.addActionListener(this);
        add(login);

        
        about = new Button("About");
        about.setBackground(new Color(255, 239, 186));
        about.setFont(new Font("Dialog", Font.BOLD, 14));
        about.setBounds(180, 260, 120, 40);
        about.addActionListener(this);
        add(about);

        
        exit = new Button("Exit");
        exit.setBackground(new Color(255, 182, 193));
        exit.setFont(new Font("Dialog", Font.BOLD, 14));
        exit.setBounds(180, 320, 120, 40);
        exit.addActionListener(this);
        add(exit);

        
        setSize(500, 450);
        setResizable(false);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        Button btn = (Button) ae.getSource();
        if (btn == login) {
            new LoginPage("Log in", LoginPage.getUsername());
            this.dispose();
        } else if (btn == about) {
            showAboutDialog();
        } else if (btn == exit) {
            System.exit(0);
        }
    }

    
    private void showAboutDialog() {
        Dialog aboutDialog = new Dialog(this, "About PetCo", true);
        aboutDialog.setLayout(null);
        aboutDialog.setSize(350, 200);
        aboutDialog.setBackground(new Color(255, 255, 240));

        Label info = new Label("PetCo helps you care for your pets easily!", Label.CENTER);
        info.setBounds(30, 50, 280, 30);
        info.setFont(new Font("SansSerif", Font.PLAIN, 13));
        aboutDialog.add(info);

        Button ok = new Button("OK");
        ok.setBounds(140, 120, 60, 30);
        ok.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        aboutDialog.dispose();
    }
});

        aboutDialog.add(ok);
        aboutDialog.setVisible(true);
    }

    public static void main(String args[]) {
        new FirstPage("PetCo");
    }
}
