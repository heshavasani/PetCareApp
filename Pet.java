import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.sql.*;
import javax.swing.*;
// javac -cp ".;C:\libs\mysql-connector-j-9.4.0.jar" FirstPage.java
// java -cp ".;C:\libs\mysql-connector-j-9.4.0.jar" FirstPage


class Pet extends Frame implements ActionListener {
    Button Logout,vets,reminder,logout;
    Choice pet;
    TextField tips;
    Label l1,titlee;

    Pet(String title) {
        super(title);
        setLayout(null);
        setBackground(new Color(245, 250, 255));

        titlee = new Label("🐾 PetCare Application 🐾");
        titlee.setBounds(100, 40, 300, 30);
        titlee.setFont(new Font("Serif", Font.BOLD, 22));
        add(titlee);

        
        Logout = new Button("Log Out");
Logout.setBounds(50, 100, 100, 35);
add(Logout);
Logout.addActionListener(this);

vets = new Button("PetCare Places");
vets.addActionListener(this);
vets.setBounds(200, 100, 120, 35);  
add(vets);

reminder = new Button("Reminders");
reminder.addActionListener(this);
reminder.setBounds(350, 100, 100, 35);  
add(reminder);

l1= new Label("Select Breed to get grooming tips:");
l1.setBounds(50, 160, 200, 25);

pet = new Choice();
pet.setBounds(320, 160, 130, 25);
pet.add("German Shepherd");
pet.add("Golden Retriever");
pet.add("Pug");
pet.add("Dachshund");
pet.add("Doberman");
pet.add("Shih Tzu");
pet.add("Pomeranian");
pet.add("French Poodle");
add(l1);
add(pet);
pet.addItemListener(new ItemListener() {
    public void itemStateChanged(ItemEvent e) {
        String selectedPet = pet.getSelectedItem();
        String message = "";

        switch (selectedPet) {
            case "German Shepherd":
                message = " Grooming: Weekly brushing.\n Health: Watch for hip dysplasia.";
                break;
            case "Golden Retriever":
                message = " Grooming: Regular baths & brushing.\n Health: Prone to obesity.";
                break;
            case "Pug":
                message = " Grooming: Clean face folds daily.\n Health: Monitor breathing.";
                break;
            case "Dachshund":
                message = " Grooming: Occasional brushing.\n Health: Avoid jumping — back issues.";
                break;
            case "Doberman":
                message = " Grooming: Low-maintenance coat.\n Health: Cardiac issues possible.";
                break;
            case "Shih Tzu":
                message = " Grooming: Daily brushing needed.\n Health: Eye care important.";
                break;
            case "Pomeranian":
                message = " Grooming: Brush several times a week.\n Health: Dental care needed.";
                break;
            case "French Poodle":
                message = " Grooming: Regular trimming.\n Health: Sensitive to ear infections.";
                break;
        }

        tips.setText(message);
    }
});


tips = new TextField();
tips.setEditable(false);
tips.setBounds(50, 210, 400, 100);  
add(tips);
setSize(500,500);
setVisible(true);


        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
}

public void actionPerformed(ActionEvent ae) 
{
        
   Button src =(Button) ae.getSource();
    if (src == Logout) {
        new FirstPage("PetCo");
        this.dispose();
    } 
    else if(src==reminder)
    {
        new ReminderPage("My Reminders", LoginPage.getUsername());
        this.dispose();
    }
    else {
        new VetPage("Pet Places", LoginPage.getUsername());

        this.dispose();
    }
}
   public static void main(String[] args) {
        new Pet("PetCare App");
        
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/petcare",
                "root",
                ""
            );

            System.out.println(" Database connected!");
            con.close();
        } catch (Exception e) {
            System.out.println("Error "+e);
           }
    }
}
class LoginPage extends Frame implements ActionListener {
    Button log, sign;
    TextField tf1, tf2;
    Label l1, l2, title;
    static String u_name;

    LoginPage(String titleText, String username) {
        super(titleText);
        setLayout(null);
        setBackground(new Color(240, 248, 255));

        title = new Label("User Login", Label.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setBounds(150, 70, 200, 30);
        add(title);

        l1 = new Label("Username:");
        l1.setBounds(100, 130, 100, 30);
        add(l1);

        tf1 = new TextField(20);
        tf1.setBounds(220, 130, 180, 30);
        add(tf1);

        l2 = new Label("Password:");
        l2.setBounds(100, 180, 100, 30);
        add(l2);

        tf2 = new TextField(20);
        tf2.setEchoChar('*');
        tf2.setBounds(220, 180, 180, 30);
        add(tf2);

        log = new Button("Log In");
        log.setBounds(120, 240, 100, 35);
        log.setBackground(new Color(173, 216, 230));
        add(log);
        log.addActionListener(this);

        sign = new Button("Sign Up");
        sign.setBounds(260, 240, 100, 35);
        sign.setBackground(new Color(152, 251, 152));
        add(sign);
        sign.addActionListener(this);

        setSize(500, 400);
        setVisible(true);
        setResizable(false);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        Button btn = (Button) e.getSource();
        if (btn == log) {
            String username = tf1.getText();
            String password = tf2.getText();
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT * FROM login WHERE username=? AND password=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    u_name = username;
                    JOptionPane.showMessageDialog(this, " Successfully Logged In!");
                    new Pet("Main Page");
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, " Invalid Username or Password!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        } else if (btn == sign) {
            new signupPage("Sign Up Page");
            this.dispose();
        }
    }

    public static String getUsername() {
        return u_name;
    }
}

class signupPage extends Frame implements ActionListener {
    Button signup, reset;
    Label l1, l2, title;
    TextField tf1, tf2;

    signupPage(String titleText) {
        super(titleText);
        setLayout(null);
        setBackground(new Color(250, 250, 240));

        title = new Label("Create Account", Label.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setBounds(150, 70, 200, 30);
        add(title);

        l1 = new Label("Username:");
        l1.setBounds(100, 130, 100, 30);
        add(l1);

        tf1 = new TextField(20);
        tf1.setBounds(220, 130, 180, 30);
        add(tf1);

        l2 = new Label("Password:");
        l2.setBounds(100, 180, 100, 30);
        add(l2);

        tf2 = new TextField(10);
        tf2.setEchoChar('*');
        tf2.setBounds(220, 180, 180, 30);
        add(tf2);

        signup = new Button("Create Account");
        signup.setBounds(120, 240, 120, 35);
        signup.setBackground(new Color(152, 251, 152));
        add(signup);
        signup.addActionListener(this);

        reset = new Button("Reset");
        reset.setBounds(270, 240, 100, 35);
        reset.setBackground(new Color(255, 228, 181));
        add(reset);
        reset.addActionListener(this);

        setSize(500, 400);
        setVisible(true);
        setResizable(false);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        Button btn = (Button) ae.getSource();
        if (btn == signup) {
            String username = tf1.getText();
            String password = tf2.getText();
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both fields.");
                return;
            }
            try (Connection con = DBConnection.getConnection()) {
                String sql = "INSERT INTO login (username, password) VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Account created successfully!");
                new LoginPage("Log in", LoginPage.getUsername());
                this.dispose();
            } catch (SQLIntegrityConstraintViolationException ex) {
                JOptionPane.showMessageDialog(this, " Username already exists.");
            } catch (Exception ex) {
                System.out.println("Error: "+ex);
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        } else if (btn == reset) {
            tf1.setText("");
            tf2.setText("");
        }
    }
}

class VetPage extends Frame implements ActionListener {
    Choice placeList;
    Button addFav, openMap, viewFav, back, seemap;
    String currentUser;
    String urlmap = "https://www.google.com/maps/search/vets+near+me/@19.089058,72.8102558,14z?entry=ttu&g_ep=EgoyMDI1MTAwOC4wIKXMDSoASAFQAw%3D%3D";
    Label heading;

    
    private static final String[] PLACE_NAMES = {
        "Vetic Pet Clinic Andheri",
        "JUSTDOGS ",
        "Pet Pamperer Pet Grooming Salon & School ",
        "Wagger House",
        "Petbliss Veterinary clinic",
        "PETRIX ",
        "Happy Tails Veterinary Specialty",
        "Petbliss Veterinary clinic (Santacruz)" 
    };

    private static final String[] PLACE_ADDRESSES = {
        "Dadabhai Cross Rd Number 2, near Bhavans College, Tepgaon, Andheri West, Mumbai, Maharashtra 400058",
        "Shop no. 2 No.2, Palm Grove Beach Heaven Society & 3, Juhu Tara Rd, next to Hotel Ramada, Nazir Wadi, Theosophical Housing Colony, Juhu, Mumbai, Maharashtra 400049",
        "Shop No: 11, Sterling Society, Sundarvan Complex, Off Lokhandwala Road Andheri West Lokhandwala, Oshiwara, Mumbai, Maharashtra 400053",
        "KALIKA, Cross Rd Number 4, behind Juhu Club Millennium, Gulmohar Road, MHADA Colony, Juhu, Mumbai, Maharashtra 400049",
        "New krishna cottage, Hanuman Rd, next to Hanuman mandir on, Navpada, Vile Parle East, Vile Parle, Mumbai, Maharashtra 400057",
        "A2, parle colony, Sahakar Rd, near gokul arcade, Vishnu Prasad Society, Navpada, Vile Parle East, Vile Parle, Mumbai, Maharashtra 400057",
        "New krishna cottage, Hanuman Rd, next to Hanuman mandir on, Navpada, Vile Parle East, Vile Parle, Mumbai, Maharashtra 400057",
        "Kamla Spaces, VM Bhargav Rd, Hasmukh Nagar, Santacruz (West), Mumbai, Maharashtra 400054"
    };

    private static final String[] MAP_LINKS = {
        "https://www.google.com/maps/dir//near+Bhavans+College,+Dadabhai+Cross+Road+Number+2,+Tepgaon,+Andheri+West,+Mumbai,+Maharashtra+400058/@19.1254845,72.7557393,12z/data=!4m8!4m7!1m0!1m5!1m1!1s0x3be7c9a699c0c589:0x98bc53211b034a4f!2m2!1d72.838141!2d19.1255028?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Shop+no.+2+No.2,+JUSTDOGS+%7C+Juhu,+Mumbai+-+Pet+Spa,+Palm+Grove+Beach+Heaven+Society+%26+3,+Juhu+Tara+Rd,+next+to+Hotel+Ramada,+Juhu,+Mumbai,+Maharashtra+400049/@19.1014191,72.823569,15z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c964a2417e35:0xf60a0aa86065f21d!2m2!1d72.8274796!2d19.0990518?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Pet+Pamperer+Pet+Grooming+Salon+%26+School,+Shop+No:+11,+Sterling+Society,+Sundarvan+Complex,+Off+Lokhandwala+Road+Andheri+West+Lokhandwala,+Oshiwara,+Mumbai,+Maharashtra+400053/@19.1179127,72.8117439,14z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c9dd745177fb:0xbc1bcfe697e2b4bb!2m2!1d72.827153!2d19.137443?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Wagger+House+-+Pet+Grooming+Salon+%26+Spa,+KALIKA,+Cross+Rd+Number+4,+behind+Juhu+Club+Millennium,+Gulmohar+Road,+Juhu,+Mumbai,+Maharashtra+400049/@19.1059463,72.8329811,16z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c9e0b0cead55:0xff897801d8fc3894!2m2!1d72.8353993!2d19.1105445?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Petbliss+Veterinary+clinic,+New+krishna+cottage,+Hanuman+Rd,+next+to+Hanuman+mandir+on,+Vile+Parle+East,+Mumbai,+Maharashtra+400057/@19.1034127,72.8359448,15z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c9335200c1b5:0x61ead55d94e004c0!2m2!1d72.8531643!2d19.1037818?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/A2,+PETRIX+-+Dr+Gautami's+Small+Animal+Clinic,+parle+colony,+Sahakar+Rd,+near+gokul+arcade,+Vile+Parle+East,+Mumbai,+Maharashtra+400057/@19.105981,72.8351521,15z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c938a136d11d:0xcc6fbb6c982a2871!2m2!1d72.8513684!2d19.1097119?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Petbliss+Veterinary+clinic,+New+krishna+cottage,+Hanuman+Rd,+next+to+Hanuman+mandir+on,+Vile+Parle+East,+Mumbai,+Maharashtra+400057/@19.1034127,72.8359448,15z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c9335200c1b5:0x61ead55d94e004c0!2m2!1d72.8531643!2d19.1037818?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D",
        "https://www.google.com/maps/dir/19.100635,72.8406306/Happy+Tails+Veterinary+Specialty.,+Kamla+Spaces,+VM+Bhargav+Rd,+Hasmukh+Nagar,+Santacruz+(West),+Mumbai,+Maharashtra+400054/@19.0933335,72.8291739,15z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3be7c90c32029e8d:0xc67b61690d588e21!2m2!1d72.8380308!2d19.0864464?entry=ttu&g_ep=EgoyMDI1MTAxMy4wIKXMDSoASAFQAw%3D%3D"
    };

    VetPage(String title, String username) {
        super(title);
        this.currentUser = username;
        setLayout(null);

        heading = new Label("Nearby PetCare Places", Label.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 20));
        heading.setBounds(100, 50, 300, 30);
        add(heading);
        
        
        placeList = new Choice();
        for (int i = 0; i < PLACE_NAMES.length; i++) {
            placeList.add(PLACE_NAMES[i]);
        }

        placeList.setBounds(250, 100, 200, 25);

        Label l1 = new Label("Select a Petcare Place:");
        l1.setBounds(80, 100, 150, 25);
        add(l1);

        back = new Button("<-");
        back.addActionListener(this);
        back.setBounds(180, 260, 120, 35);

        addFav = new Button("Add to Favourites");
        addFav.addActionListener(this);
        addFav.setBounds(80, 200, 150, 35);

        seemap = new Button("See vets nearby");
        seemap.addActionListener(this);
        seemap.setBounds(80, 150, 150, 35);

        openMap = new Button("Open in Map");
        openMap.addActionListener(this);
        openMap.setBounds(250, 150, 150, 35);

        viewFav = new Button("View Favourites");
        viewFav.addActionListener(this);
        viewFav.setBounds(250, 200, 150, 35);


        add(placeList);
        add(seemap);
        add(openMap);
        add(addFav);
        add(viewFav);
        add(back);

        setSize(500, 300);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        Button btn = (Button) ae.getSource();
        
        if (btn == addFav || btn == openMap) {
            
            int selectedIndex = placeList.getSelectedIndex(); 
            
            String selectedPlace = PLACE_NAMES[selectedIndex];
            String selectedLink = MAP_LINKS[selectedIndex];
            String selectedAddr = PLACE_ADDRESSES[selectedIndex];
            
            if (btn == addFav) {
                addToFavourites(selectedPlace, selectedAddr, selectedLink);
            } else if (btn == openMap) {
                openMap(selectedLink);
            }
        } else if (btn == viewFav) {
            viewFavourites();
        } else if (btn == back) {
            new Pet("Main Page");
                    this.dispose();
        } else if (btn == seemap) {
            try {
                Desktop.getDesktop().browse(new URI(urlmap));
            } catch (Exception ex) {
                System.out.println("Error "+ex);
                JOptionPane.showMessageDialog(this, "Failed to open general map.");
            }
        }
    }

    
    private void addToFavourites(String name, String address, String mapLink) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO favourites (username, place_name, place_address, map_link) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, currentUser);  
            pst.setString(2, name);
            pst.setString(3, address);
            pst.setString(4, mapLink);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, " " + name + " added to favourites!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e);
            e.printStackTrace();
        }
    }

    private void openMap(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Failed to open map.");
        }
    }

    
    private void viewFavourites() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT place_name, place_address, map_link FROM favourites WHERE username = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, currentUser);  
            ResultSet rs = pst.executeQuery();

            StringBuilder sb = new StringBuilder("Your Favourites:\n\n");
            int count = 0;
            while (rs.next()) {
                sb.append("Name: ").append(rs.getString("place_name")).append("\n")
                  .append("Address: ").append(rs.getString("place_address")).append("\n\n");
                  count++;
            }

            JOptionPane.showMessageDialog(this, count > 0 ? sb.toString() : "No favourites yet.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            System.out.println("Error "+e);
        }
    }

    public static void main(String[] args) {
        new VetPage("Pet Places", LoginPage.getUsername()); 
    }
}


class ReminderPage extends Frame implements ActionListener {

    Label dateLabel, reasonLabel,titlee;
    TextField dateField, reasonField;
    Button addReminder, viewReminders,back;
    TextArea outputArea;
    String currentUser;

    ReminderPage(String title, String username) {
        super(title);
        this.currentUser = username;

        setLayout(null);
        titlee = new Label("My Reminders");
        titlee.setFont(new Font("Serif", Font.BOLD, 22));
        titlee.setBounds(150, 50, 200, 30);
        add(titlee);
        back= new Button("<-");
        back.addActionListener(this);
        back.setBounds(190, 360, 100, 35);

        dateLabel = new Label("Enter Date (YYYY-MM-DD):");
        dateLabel.setBounds(60, 100, 200, 25);

        reasonLabel = new Label("Reason:");
        reasonLabel.setBounds(60, 140, 100, 25);

        dateField = new TextField(20);
        dateField.setBounds(270, 100, 150, 25);

        reasonField = new TextField(20);
        reasonField.setBounds(270, 140, 150, 25);

        addReminder = new Button("Add Reminder");
        addReminder.setBounds(80, 190, 130, 35);

        viewReminders = new Button("View My Reminders");
        viewReminders.setBounds(240, 190, 130, 35);

        outputArea = new TextArea(10, 50);
        outputArea.setBounds(60, 240, 360, 100);
        outputArea.setEditable(false);

        add(dateLabel);
        add(dateField);
        add(reasonLabel);
        add(reasonField);
        add(addReminder);
        add(viewReminders);
        add(outputArea);
        add(back);

        addReminder.addActionListener(this);
        viewReminders.addActionListener(this);

        setSize(600, 400);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
    Button btn = (Button) ae.getSource();

    if (btn == addReminder) {
        String dateStr = dateField.getText().trim();  
        String reason = reasonField.getText().trim();

        if (dateStr.isEmpty() || reason.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            java.sql.Date selectedDate = java.sql.Date.valueOf(dateStr);
            java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());

            if (selectedDate.before(currentDate)) {
                JOptionPane.showMessageDialog(this, "Date cannot be in the past.");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {
                String sql = "INSERT INTO reminder (username, time, reason) VALUES (?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, currentUser); 
                pst.setDate(2, selectedDate);
                pst.setString(3, reason);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, " Reminder added successfully!");
                dateField.setText("");
                reasonField.setText("");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, " Invalid date format. Please use YYYY-MM-DD.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }

    } else if (btn == viewReminders) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT time, reason FROM reminder WHERE username = ? ORDER BY time";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, currentUser);
            ResultSet rs = pst.executeQuery();

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append(rs.getDate("time")).append(" - ")
                  .append(rs.getString("reason")).append("\n");
            }

            outputArea.setText(sb.length() > 0 ? sb.toString() : "No reminders set.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    else if(btn == back)
        {
            new Pet("PetCare App");
            this.dispose();
        }
}


    public static void main(String[] args) {
        new ReminderPage("My Reminders", LoginPage.getUsername()); 
    }
}









 
    
