package AdminElectionPanels;

import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedTextField;
import Functions.FetchData;
import MainFrames.DBConnection;
import static StudentElectionPanels.StudentNominationPanel.getAcademicYear;
import java.sql.Connection;
import java.awt.Color;
import java.awt.Component;
import static java.awt.Component.BOTTOM_ALIGNMENT;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

public class LiveStatusPanel extends roundedPanel {

    String election_id;
    String admin_id;
    String title;
    String year;
    String nom_start_date;
    String nom_end_date;
    String vote_start_date;
    String vote_end_date;
    String exp_date;
    String published;
    String isNominating;
    String isVoting;
    String isRunning;
    String isValid;
    String nbVotes;
    String nbClubs;
    String nbNom;
    String nbApprov;
    String nbRejec;
    String[] electionInfo = {election_id, admin_id, title, year,
        nom_start_date, nom_end_date,
        vote_start_date, vote_end_date,
        exp_date, published, isNominating,
        isVoting, isRunning, isValid};
    
    FetchData data = new FetchData();
    Connection conn = null;

    public static String getCurrentYear() {
        // Get the current date
        LocalDate currentDate = LocalDate.now();
        // Extract the year and convert it to a string
        return String.valueOf(currentDate.getYear());
    }

    public boolean isFieldsEmpty(JTextField[] fields) {
        for (JTextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                return true;  // Return true if any JTextField is empty
            }
        }
        return false;  // Return false if none are empty
    }

    public String getAdminId() {
        return admin_id;
    }

    public void removeAllComponents() {
        removeAll();
    }
    
    public void updateLabelStatus(JLabel label, String status, Color activeColor, Color inactiveColor) {
    if ("True".equals(status)) {
        label.setBackground(activeColor);
    } else if ("False".equals(status)) {
        label.setBackground(inactiveColor);
    }
    label.revalidate();
    label.repaint();
}
    
    public void updateElectionData(){
        
        electionInfo = data.getFullRunningElectionDetailsForVoting();
        election_id = electionInfo[0];
        this.admin_id = electionInfo[1];
        title = electionInfo[2];
        year = electionInfo[3];
        nom_start_date = electionInfo[4];
        nom_end_date = electionInfo[5];
        vote_start_date = electionInfo[6];
        vote_end_date = electionInfo[7];
        exp_date = electionInfo[8];
        published = electionInfo[9];
        isNominating = electionInfo[10];
        isVoting = electionInfo[11];
        isRunning = electionInfo[12];
        isValid = electionInfo[13];
        nbVotes = data.getVotesNumber(election_id);
        nbClubs = data.getClubsNumber(election_id);
        nbNom = data.getNominationsNumber(election_id);
        nbApprov = data.getApprovedNominationsNumber(election_id);
        nbRejec = data.getRejectedNominationsNumber(election_id);

        if (published.equals("0")) {
            published = "False";
        } else if (published.equals("1")) {
            published = "True";
        }

        if (isNominating.equals("0")) {
            isNominating = "False";
        } else if (isNominating.equals("1")) {
            isNominating = "True";
        }

        if (isVoting.equals("0")) {
            isVoting = "False";
        } else if (isVoting.equals("1")) {
            isVoting = "True";
        }

        if (isRunning.equals("0")) {
            isRunning = "False";
        } else if (isRunning.equals("1")) {
            isRunning = "True";
        }

        if (isValid.equals("0")) {
            isValid = "False";
        } else if (isValid.equals("1")) {
            isValid = "True";
        }
    }

    public LiveStatusPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String admin_id) {

        super(layout, radius, bgColor, fgColor);
        setPreferredSize(new Dimension(1125, 595)); // Left Panel Size
        setOpaque(false); // Make it transparent so only the rounded panel shows   
        setBorder(null);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.admin_id = admin_id;

        updateElectionData();

        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");

        // Define colors
        Color darkBlue = new Color(19, 26, 74);
        Color lightGray = new Color(237, 238, 255);
        Color Gray = new Color(83, 88, 123);
        Color lightBlue = new Color(115, 194, 251);
        Color green = new Color(0, 128, 0);
        Color darkGreen = new Color(15, 77, 15);
        Color red = new Color(198, 19, 27);
        Color darkRed = new Color(204, 0, 0);
        Color teal = new Color(0, 128, 128);
        Color darkTeal = new Color(10, 92, 92);
        Color orange = new Color(255, 165, 0);
        Color darkOrange = new Color(220, 120, 20);
        Color gold = new Color(218, 165, 32);
        Color darkGold = new Color(200, 145, 48);
        Color marine = new Color(0, 71, 171);
        Color sky = new Color(167, 187, 203);
        Color lightGreen = new Color(198, 238, 174);
        Color lightRed = new Color(244, 179, 180);

        Dimension dimension = new Dimension(1125, 80);

        Border emptyBorder = BorderFactory.createEmptyBorder(0, 0, 0, 0);
        Border emptyBorder2 = BorderFactory.createEmptyBorder(11, 0, 0, 0);
        roundedBorder blueBorder = new roundedBorder(20, darkBlue, new Insets(0, 0, 0, 0));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(5, 5, 5, 5));

        JLabel existedElectionLabel = new JLabel("<html><center>There is No Currently Active Election</html>", SwingConstants.LEFT);
        existedElectionLabel.setForeground(red);
        existedElectionLabel.setPreferredSize(new Dimension(1110, 60));
        existedElectionLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 35));
        existedElectionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        existedElectionLabel.setVisible(false);

        JLabel existedElectionLabel2 = new JLabel("<html><center>Navigate To The 'Start Election' Page And Initiate It!</html>", SwingConstants.LEFT);
        existedElectionLabel2.setForeground(darkBlue);
        existedElectionLabel2.setPreferredSize(new Dimension(1110, 40));
        existedElectionLabel2.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25));
        existedElectionLabel2.setHorizontalAlignment(SwingConstants.CENTER);
        existedElectionLabel2.setVisible(false);

        JLabel successLabel = new JLabel("Your Election Has Successfully Started "); //Set Text
        successLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 50)); // Set Font
        successLabel.setForeground(darkBlue); // Set text color to dark blue
        successLabel.setBorder(BorderFactory.createEmptyBorder(250, 0, 0, 0));
        successLabel.setVisible(false);

        JLabel successLabel2 = new JLabel("You Can Manage it from Other Sections ", SwingConstants.CENTER); //Set Text
        successLabel2.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25)); // Set Font
        successLabel2.setForeground(Gray); // Set text color to dark blue
        successLabel2.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 200));
        successLabel2.setVisible(false);

        JLabel formMainLabel = new JLabel("<html><center>Election live Status</html>", SwingConstants.CENTER); //Set Text
        formMainLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 35)); // Set Font
        formMainLabel.setForeground(marine); // Set text color to dark blue
        formMainLabel.setVisible(true);

        if (!data.isAnyElectionNotPublished()) {
            removeAll();
            existedElectionLabel.setVisible(true);
            existedElectionLabel2.setVisible(true);
            add(Box.createVerticalStrut(225));
            add(existedElectionLabel);
            add(Box.createVerticalStrut(5));
            add(existedElectionLabel2);
            revalidate();
            repaint();
        } else {

            JPanel topPanel = new JPanel();
            topPanel.setPreferredSize(new Dimension(1110, 90));
            topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
            topPanel.setBackground(Color.WHITE);
            topPanel.setVisible(true);

            topPanel.add(formMainLabel);

            

            roundedPanel mainPanel = new roundedPanel(30, lightGray, lightGray);
            mainPanel.setPreferredSize(new Dimension(1100, 350));
            mainPanel.setOpaque(false);
            mainPanel.setVisible(true);
            mainPanel.setBorder(null);
            GroupLayout groupLayout = new GroupLayout(mainPanel);
            mainPanel.setLayout(groupLayout);
            mainPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
            groupLayout.setAutoCreateGaps(true);
            groupLayout.setAutoCreateContainerGaps(true);

            roundedPanel leftPanel1 = new roundedPanel(30, lightGray, lightGray);
            leftPanel1.setPreferredSize(new Dimension(275, 350));
            leftPanel1.setOpaque(false);
            leftPanel1.setVisible(true);
            leftPanel1.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout leftGroupLayout1 = new GroupLayout(leftPanel1);
            leftPanel1.setLayout(leftGroupLayout1);
            leftGroupLayout1.setAutoCreateGaps(true);
            leftGroupLayout1.setAutoCreateContainerGaps(true);

            roundedPanel rightPanel1 = new roundedPanel(30, lightGray, lightGray);
            rightPanel1.setPreferredSize(new Dimension(275, 350));
            rightPanel1.setOpaque(false);
            rightPanel1.setVisible(true);
            rightPanel1.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout rightGroupLayout1 = new GroupLayout(rightPanel1);
            rightPanel1.setLayout(rightGroupLayout1);
            rightGroupLayout1.setAutoCreateGaps(true);
            rightGroupLayout1.setAutoCreateContainerGaps(true);

            roundedPanel leftPanel2 = new roundedPanel(30, lightGray, lightGray);
            leftPanel2.setPreferredSize(new Dimension(275, 350));
            leftPanel2.setOpaque(false);
            leftPanel2.setVisible(true);
            leftPanel2.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout leftGroupLayout2 = new GroupLayout(leftPanel2);
            leftPanel2.setLayout(leftGroupLayout2);
            leftGroupLayout2.setAutoCreateGaps(true);
            leftGroupLayout2.setAutoCreateContainerGaps(true);

            roundedPanel rightPanel2 = new roundedPanel(30, lightGray, lightGray);
            rightPanel2.setPreferredSize(new Dimension(275, 350));
            rightPanel2.setOpaque(false);
            rightPanel2.setVisible(true);
            rightPanel2.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout rightGroupLayout2 = new GroupLayout(rightPanel2);
            rightPanel2.setLayout(rightGroupLayout2);
            rightGroupLayout2.setAutoCreateGaps(true);
            rightGroupLayout2.setAutoCreateContainerGaps(true);

            

            JPanel clubPanel = new JPanel();
            clubPanel.setPreferredSize(new Dimension(1100, 370));
            clubPanel.setLayout(new FlowLayout());
            clubPanel.setBackground(Color.WHITE);
            clubPanel.setBorder(null);
            clubPanel.setVisible(true);

            JPanel lowerBottomPanel = new JPanel();
            lowerBottomPanel.setPreferredSize(new Dimension(1180, 60));
            lowerBottomPanel.setLayout(new BoxLayout(lowerBottomPanel, BoxLayout.X_AXIS));
            lowerBottomPanel.setBackground(Color.WHITE);
            lowerBottomPanel.setBorder(null);
            lowerBottomPanel.setVisible(true);
            
            JPanel upperBottomPanel = new JPanel();
            upperBottomPanel.setPreferredSize(new Dimension(1128, 60));
            upperBottomPanel.setLayout(new BoxLayout(upperBottomPanel, BoxLayout.X_AXIS));
            upperBottomPanel.setBackground(Color.WHITE);
            upperBottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, darkBlue));

            JLabel nominationLabel = new JLabel("<html><center>Nomination Process</html>", SwingConstants.CENTER); //Set Text
            nominationLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nominationLabel.setForeground(darkBlue); // Set text color to dark blue
            nominationLabel.setMaximumSize(new Dimension(282, 60));
            nominationLabel.setBorder(null);
            nominationLabel.setOpaque(true);
            
            JLabel votingLabel = new JLabel("<html><center>Voting Process</html>", SwingConstants.CENTER); //Set Text
            votingLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            votingLabel.setForeground(darkBlue); // Set text color to dark blue
            votingLabel.setMaximumSize(new Dimension(282, 60));
            votingLabel.setBorder(null);
            votingLabel.setOpaque(true);
            
            JLabel runLabel = new JLabel("<html><center>Running Election</html>", SwingConstants.CENTER); //Set Text
            runLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            runLabel.setForeground(darkBlue); // Set text color to dark blue
            runLabel.setMaximumSize(new Dimension(282, 60));
            runLabel.setBorder(null);
            runLabel.setOpaque(true);
            
            JLabel validLabel = new JLabel("<html><center>Valid Election</html>", SwingConstants.CENTER); //Set Text
            validLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            validLabel.setForeground(darkBlue); // Set text color to dark blue
            validLabel.setMaximumSize(new Dimension(284, 60));
            validLabel.setBorder(null);
            validLabel.setOpaque(true);
            
            System.out.println(isNominating);
            System.out.println(isVoting);
            System.out.println(isRunning);
            System.out.println(isValid);
            
            updateLabelStatus(nominationLabel, isNominating, lightGreen, lightRed);
            updateLabelStatus(votingLabel, isVoting, lightGreen, lightRed);
            updateLabelStatus(runLabel, isRunning, lightGreen, lightRed);
            updateLabelStatus(validLabel, isValid, lightGreen, lightRed);
            
            
            
            
            JLabel adminNameLabel = new JLabel("Admin Name: ", SwingConstants.CENTER); //Set Text
            adminNameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            adminNameLabel.setForeground(marine); // Set text color to dark blue
            adminNameLabel.setMaximumSize(new Dimension(220, 35));
            adminNameLabel.setBorder(emptyBorder2);

            roundedTextField adminNameField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            adminNameField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            adminNameField.setMaximumSize(new Dimension(220, 35)); // Set Size
            adminNameField.setBackground(Color.WHITE); //Set Background Color
            adminNameField.setHorizontalAlignment(SwingConstants.CENTER);
            adminNameField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            adminNameField.setText(data.getFullNameById("ADMINISTRATOR", "admin_id", "first_name", "last_name", this.admin_id));
            adminNameField.setEditable(false);

            JLabel elecNameLabel = new JLabel("Election Title: ", SwingConstants.CENTER); //Set Text
            elecNameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            elecNameLabel.setForeground(marine); // Set text color to dark blue
            elecNameLabel.setMaximumSize(new Dimension(220, 35));
            elecNameLabel.setBorder(emptyBorder2);

            roundedTextField elecNameField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            elecNameField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            elecNameField.setMaximumSize(new Dimension(220, 35)); // Set Size
            elecNameField.setBackground(Color.WHITE); //Set Background Color
            elecNameField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            elecNameField.setHorizontalAlignment(SwingConstants.CENTER);
            elecNameField.setText(this.title);
            elecNameField.setEditable(false);

            JLabel yearsLabel = new JLabel("Election year: ", SwingConstants.CENTER); //Set Text
            yearsLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            yearsLabel.setForeground(marine); // Set text color to dark blue
            yearsLabel.setMaximumSize(new Dimension(220, 35));
            yearsLabel.setBorder(emptyBorder2);

            roundedTextField yearsField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            yearsField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            yearsField.setMaximumSize(new Dimension(220, 35)); // Set Size
            yearsField.setBackground(Color.WHITE); //Set Background Color
            yearsField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            yearsField.setHorizontalAlignment(SwingConstants.CENTER);
            yearsField.setText(this.year);
            yearsField.setEditable(false);

            JLabel nomStartDateLabel = new JLabel("Nomination Start Date: ", SwingConstants.CENTER); //Set Text
            nomStartDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nomStartDateLabel.setForeground(marine); // Set text color to dark blue
            nomStartDateLabel.setMaximumSize(new Dimension(220, 35));
            nomStartDateLabel.setBorder(emptyBorder2);

            roundedTextField nomStartDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            nomStartDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            nomStartDateField.setMaximumSize(new Dimension(220, 35)); // Set Size
            nomStartDateField.setBackground(Color.WHITE); //Set Background Color
            nomStartDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            nomStartDateField.setHorizontalAlignment(SwingConstants.CENTER);
            nomStartDateField.setText(this.nom_start_date);
            nomStartDateField.setEditable(false);

            JLabel nomEndDateLabel = new JLabel("Nomination End Date: ", SwingConstants.CENTER); //Set Text
            nomEndDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nomEndDateLabel.setForeground(marine); // Set text color to dark blue
            nomEndDateLabel.setMaximumSize(new Dimension(220, 35));
            nomEndDateLabel.setBorder(emptyBorder2);

            roundedTextField nomEndDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            nomEndDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            nomEndDateField.setMaximumSize(new Dimension(220, 35)); // Set Size
            nomEndDateField.setBackground(Color.WHITE); //Set Background Color
            nomEndDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            nomEndDateField.setHorizontalAlignment(SwingConstants.CENTER);
            nomEndDateField.setText(this.nom_end_date);
            nomEndDateField.setEditable(false);

            JLabel voteStartDateLabel = new JLabel("Voting Start Date: ", SwingConstants.CENTER); //Set Text
            voteStartDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            voteStartDateLabel.setForeground(marine); // Set text color to dark blue
            voteStartDateLabel.setMaximumSize(new Dimension(220, 35));
            voteStartDateLabel.setBorder(emptyBorder2);

            roundedTextField voteStartDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            voteStartDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            voteStartDateField.setMaximumSize(new Dimension(220, 35)); // Set Size
            voteStartDateField.setBackground(Color.WHITE); //Set Background Color
            voteStartDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            voteStartDateField.setText(this.vote_start_date);
            voteStartDateField.setHorizontalAlignment(SwingConstants.CENTER);
            voteStartDateField.setEditable(false);

            JLabel voteEndDateLabel = new JLabel("Voting End Date: ", SwingConstants.CENTER); //Set Text
            voteEndDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            voteEndDateLabel.setForeground(marine); // Set text color to dark blue
            voteEndDateLabel.setMaximumSize(new Dimension(220, 35));
            voteEndDateLabel.setBorder(emptyBorder2);

            roundedTextField voteEndDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            voteEndDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            voteEndDateField.setMaximumSize(new Dimension(220, 35)); // Set Size
            voteEndDateField.setBackground(Color.WHITE); //Set Background Color
            voteEndDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            voteEndDateField.setHorizontalAlignment(SwingConstants.CENTER);
            voteEndDateField.setText(this.vote_end_date);
            voteEndDateField.setEditable(false);

            JLabel expDateLabel = new JLabel("Expiration Date: ", SwingConstants.CENTER); //Set Text
            expDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            expDateLabel.setForeground(marine); // Set text color to dark blue
            expDateLabel.setMaximumSize(new Dimension(220, 35));
            expDateLabel.setBorder(emptyBorder2);

            roundedTextField expDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            expDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            expDateField.setMaximumSize(new Dimension(220, 35)); // Set Size
            expDateField.setBackground(Color.WHITE); //Set Background Color
            expDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            expDateField.setHorizontalAlignment(SwingConstants.CENTER);
            expDateField.setText(this.exp_date);
            expDateField.setEditable(false);

            JLabel publishLabel = new JLabel("Published Results: ", SwingConstants.CENTER); //Set Text
            publishLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            publishLabel.setForeground(marine); // Set text color to dark blue
            publishLabel.setMaximumSize(new Dimension(220, 35));
            publishLabel.setBorder(emptyBorder2);

            roundedTextField publishField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            publishField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            publishField.setMaximumSize(new Dimension(220, 35)); // Set Size
            publishField.setBackground(Color.WHITE); //Set Background Color
            publishField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            publishField.setHorizontalAlignment(SwingConstants.CENTER);
            publishField.setText(this.published);
            publishField.setEditable(false);

            JLabel voteLabel = new JLabel("Successful Votes: ", SwingConstants.CENTER); //Set Text
            voteLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            voteLabel.setForeground(marine); // Set text color to dark blue
            voteLabel.setMaximumSize(new Dimension(220, 35));
            voteLabel.setBorder(emptyBorder2);

            roundedTextField voteField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            voteField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            voteField.setMaximumSize(new Dimension(220, 35)); // Set Size
            voteField.setBackground(Color.WHITE); //Set Background Color
            voteField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            voteField.setHorizontalAlignment(SwingConstants.CENTER);
            voteField.setText(this.nbVotes);
            voteField.setEditable(false);

            JLabel clubLabel = new JLabel("Clubs Number: ", SwingConstants.CENTER); //Set Text
            clubLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            clubLabel.setForeground(marine); // Set text color to dark blue
            clubLabel.setMaximumSize(new Dimension(220, 35));
            clubLabel.setBorder(emptyBorder2);

            roundedTextField clubField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            clubField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            clubField.setMaximumSize(new Dimension(220, 35)); // Set Size
            clubField.setBackground(Color.WHITE); //Set Background Color
            clubField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            clubField.setHorizontalAlignment(SwingConstants.CENTER);
            clubField.setText(this.nbClubs);
            clubField.setEditable(false);

            JLabel nomLabel = new JLabel("Nominations Number: ", SwingConstants.CENTER); //Set Text
            nomLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nomLabel.setForeground(marine); // Set text color to dark blue
            nomLabel.setMaximumSize(new Dimension(220, 35));
            nomLabel.setBorder(emptyBorder2);

            roundedTextField nomField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            nomField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            nomField.setMaximumSize(new Dimension(220, 35)); // Set Size
            nomField.setBackground(Color.WHITE); //Set Background Color
            nomField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            nomField.setHorizontalAlignment(SwingConstants.CENTER);
            nomField.setText(this.nbNom);
            nomField.setEditable(false);

            JLabel approvLabel = new JLabel("Approved Nominations: ", SwingConstants.CENTER); //Set Text
            approvLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            approvLabel.setForeground(marine); // Set text color to dark blue
            approvLabel.setMaximumSize(new Dimension(220, 35));
            approvLabel.setBorder(emptyBorder2);

            roundedTextField approvField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            approvField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            approvField.setMaximumSize(new Dimension(220, 35)); // Set Size
            approvField.setBackground(Color.WHITE); //Set Background Color
            approvField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            approvField.setHorizontalAlignment(SwingConstants.CENTER);
            approvField.setText(this.nbApprov);
            approvField.setEditable(false);

            JLabel rejecLabel = new JLabel("Rejected Nominations: ", SwingConstants.CENTER); //Set Text
            rejecLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            rejecLabel.setForeground(marine); // Set text color to dark blue
            rejecLabel.setMaximumSize(new Dimension(220, 35));
            rejecLabel.setBorder(emptyBorder2);

            roundedTextField rejecField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            rejecField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            rejecField.setMaximumSize(new Dimension(220, 35)); // Set Size
            rejecField.setBackground(Color.WHITE); //Set Background Color
            rejecField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            rejecField.setHorizontalAlignment(SwingConstants.CENTER);
            rejecField.setText(this.nbRejec);
            rejecField.setEditable(false);

            leftGroupLayout1.setHorizontalGroup(leftGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(leftGroupLayout1.createSequentialGroup()
                            .addGroup(leftGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(adminNameLabel)
                                    .addComponent(elecNameLabel)
                                    .addComponent(yearsLabel)
                                    .addComponent(nomStartDateLabel)
                                    .addComponent(nomEndDateLabel)
                                    .addComponent(voteStartDateLabel)
                                    .addComponent(voteEndDateLabel))
                    )
            );

            leftGroupLayout1.setVerticalGroup(leftGroupLayout1.createSequentialGroup()
                    .addComponent(adminNameLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(elecNameLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(yearsLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomStartDateLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomEndDateLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteStartDateLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteEndDateLabel)
            );

            rightGroupLayout1.setHorizontalGroup(rightGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(rightGroupLayout1.createSequentialGroup()
                            .addGroup(rightGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(adminNameField)
                                    .addComponent(elecNameField)
                                    .addComponent(yearsField)
                                    .addComponent(nomStartDateField)
                                    .addComponent(nomEndDateField)
                                    .addComponent(voteStartDateField)
                                    .addComponent(voteEndDateField))
                    )
            );

            rightGroupLayout1.setVerticalGroup(rightGroupLayout1.createSequentialGroup()
                    .addComponent(adminNameField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(elecNameField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(yearsField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomStartDateField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomEndDateField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteStartDateField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteEndDateField)
            );

            leftGroupLayout2.setHorizontalGroup(leftGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(leftGroupLayout2.createSequentialGroup()
                            .addGroup(leftGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(expDateLabel)
                                    .addComponent(publishLabel)
                                    .addComponent(voteLabel)
                                    .addComponent(clubLabel)
                                    .addComponent(nomLabel)
                                    .addComponent(approvLabel)
                                    .addComponent(rejecLabel))
                    )
            );

            leftGroupLayout2.setVerticalGroup(leftGroupLayout2.createSequentialGroup()
                    .addComponent(expDateLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(publishLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(clubLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(approvLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(rejecLabel)
            );

            rightGroupLayout2.setHorizontalGroup(rightGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(rightGroupLayout2.createSequentialGroup()
                            .addGroup(rightGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(expDateField)
                                    .addComponent(publishField)
                                    .addComponent(voteField)
                                    .addComponent(clubField)
                                    .addComponent(nomField)
                                    .addComponent(approvField)
                                    .addComponent(rejecField))
                    )
            );

            rightGroupLayout2.setVerticalGroup(rightGroupLayout2.createSequentialGroup()
                    .addComponent(expDateField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(publishField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(voteField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(clubField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nomField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(approvField)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(rejecField)
            );

            groupLayout.setHorizontalGroup(groupLayout.createSequentialGroup()
                    .addGap(30)
                    .addComponent(leftPanel1)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(rightPanel1)
                    .addGap(150)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(leftPanel2)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(rightPanel2)
                    .addGap(30)
            );

            groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(leftPanel1)
                    .addComponent(rightPanel1)
                    .addComponent(leftPanel2)
                    .addComponent(rightPanel2)
            );

            
            //add(lowerBottomPanel);
     
            // Next Button
            roundedButton nominationButton = new roundedButton("Start Nominations", 20, darkGreen,darkGreen); // Set text
            nominationButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            nominationButton.setForeground(Color.WHITE); // Set button text color to white
            nominationButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

            // Add Button
            roundedButton voteButton = new roundedButton("Start Voting", 20, green, green); // Set text
            voteButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            voteButton.setForeground(Color.WHITE); // Set button text color to white
            voteButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

            // Remove Button
            roundedButton endVoteButton = new roundedButton("End Voting", 20, darkOrange, darkOrange); // Set text
            endVoteButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            endVoteButton.setForeground(Color.WHITE); // Set button text color to white
            endVoteButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

            // Previous Button
            roundedButton endButton = new roundedButton("End Election", 20, red, red); // Set text
            endButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            endButton.setForeground(Color.WHITE); // Set button text color to white
            endButton.setMaximumSize(new Dimension(281, 60)); // Set button size with 30 pixels height
            
            upperBottomPanel.add(nominationLabel);
            upperBottomPanel.add(votingLabel);
            upperBottomPanel.add(runLabel);
            upperBottomPanel.add(validLabel);

            lowerBottomPanel.add(Box.createHorizontalStrut(35));
            lowerBottomPanel.add(nominationButton); 
            lowerBottomPanel.add(Box.createHorizontalStrut(35));
            lowerBottomPanel.add(voteButton);
            lowerBottomPanel.add(Box.createHorizontalStrut(35));
            lowerBottomPanel.add(endVoteButton);
            lowerBottomPanel.add(Box.createHorizontalStrut(35));
            lowerBottomPanel.add(endButton);
            lowerBottomPanel.add(Box.createHorizontalStrut(35));
            
            add(topPanel);
            add(Box.createVerticalStrut(10));
            add(mainPanel);
            add(Box.createVerticalStrut(20));
            add(upperBottomPanel);
            add(Box.createVerticalStrut(20));
            add(lowerBottomPanel);
            add(Box.createVerticalStrut(10));
            
         

            nominationButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    updateElectionData();
                    updateLabelStatus(nominationLabel, isNominating, lightGreen, lightRed);
                    updateLabelStatus(votingLabel, isVoting, lightGreen, lightRed);
                    updateLabelStatus(runLabel, isRunning, lightGreen, lightRed);
                    updateLabelStatus(validLabel, isValid, lightGreen, lightRed);
                    
                    revalidate();
                    repaint();

                }
            });
            endButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    updateElectionData();
                    updateLabelStatus(nominationLabel, isNominating, lightGreen, lightRed);
                    updateLabelStatus(votingLabel, isVoting, lightGreen, lightRed);
                    updateLabelStatus(runLabel, isRunning, lightGreen, lightRed);
                    updateLabelStatus(validLabel, isValid, lightGreen, lightRed);


                    revalidate();
                    repaint();

                }
            });
            voteButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    updateElectionData();
                    updateLabelStatus(nominationLabel, isNominating, lightGreen, lightRed);
                    updateLabelStatus(votingLabel, isVoting, lightGreen, lightRed);
                    updateLabelStatus(runLabel, isRunning, lightGreen, lightRed);
                    updateLabelStatus(validLabel, isValid, lightGreen, lightRed);
                }
            });
            endVoteButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    updateElectionData();
                    updateLabelStatus(nominationLabel, isNominating, lightGreen, lightRed);
                    updateLabelStatus(votingLabel, isVoting, lightGreen, lightRed);
                    updateLabelStatus(runLabel, isRunning, lightGreen, lightRed);
                    updateLabelStatus(validLabel, isValid, lightGreen, lightRed);
                }
            });
        }

    }
}
