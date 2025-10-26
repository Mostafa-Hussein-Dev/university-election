
package Functions;

import MainFrames.DBConnection;
import static StudentElectionPanels.StudentNominationPanel.getAge;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;



public class FetchData {
    
    Connection conn = null;
    private String id;
    private String fname;
    private String lname;
    private String fullname;
    private String age;
    private String address;
    private String phone;
    private String email;
    private String campus;
    private String faculity;
    private String major;
    private String year;
    private String credits;
    private String gpa;
    private String club;
    private String slogan;
    private String program;
    private String leadership;
    private String achieve;
    private String adminResponse = "N/A";
    

    
    public int getNominationLastId() {
        
        int lastId = 2000;  // Default value if no records exist

        // SQL query to get the last ID
        String sql = "SELECT TOP 1 nomination_id FROM NOMINATION ORDER BY nomination_id DESC";

        // JDBC statement and result set
        try (PreparedStatement stmt = this.conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Check if the result set has at least one record
            if (rs.next()) {
                lastId = rs.getInt("nomination_id");
                return lastId;
            } else return lastId;

        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return lastId;
}
    
    public boolean isNominated(String student_id){
        this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM NOMINATION WHERE student_id = ? and election_id = (SELECT election_id FROM ELECTION WHERE isValid = 1)";
        try (PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setString(1, student_id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0; // Return true if count is greater than 0
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            // Handle exception or rethrow as needed
        }
        return false;
    }
    
    public boolean isPublished(){
        this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM ELECTION WHERE published = ? and election_id = 501";
        try (PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, 1);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0; // Return true if count is greater than 0
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            // Handle exception or rethrow as needed
        }
        return false;
    }

     
    public boolean submitNomination(String[] info) {
    this.conn = DBConnection.getConnection();
    int last_id = getNominationLastId();  // Assuming this method retrieves the last ID correctly and increments it
    int new_id = last_id+=1;
    String insertQuery = "INSERT INTO NOMINATION (" +
            "nomination_id, student_id, club_id, election_id, admin_id, election_program, election_slogan, leaderships, achievements" +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
        // Setting parameters for the prepared statement
        stmt.setInt(1, new_id);
        for (int i = 0; i < info.length; i++) {
            stmt.setString(i + 2, info[i]);  // Info array starts from index 0, and SQL parameters start from index 2 in this case
        }

        // Execute the insert query
        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            return true;
        } else {
            return false;
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
        return false;
    }
}

    public String getNameById(String tableName, String idColumn, String nameColumn, String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT " + nameColumn + " FROM " + tableName + " WHERE " + idColumn + " = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }

    public String getIdbyName(Connection conn, String tableName, String nameColumn, String idColumn, String name) {
         conn = DBConnection.getConnection();
        String query = "SELECT " + idColumn + " FROM " + tableName + " WHERE " + nameColumn + " = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    // Fetch data from the NOMINATION table in the database
    public Object[][] fetchAnsweredNominations(String election_id) {
        this.conn = DBConnection.getConnection();
        // SQL query to fetch nomination_id, student_id, and club_id columns from the NOMINATION table
        String query = "SELECT nomination_id, student_id, club_id, status " +
        "FROM NOMINATION " +
        "WHERE status IS NOT NULL and election_id = '" + election_id +"'"+
        "ORDER BY status ASC;";
        
        // Using try-with-resources to automatically close resources
        try (PreparedStatement stmt = conn.prepareStatement(query, 
                ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)) {
            ResultSet rs = stmt.executeQuery();
            
            // Move the cursor to the last row to get the total number of rows
            rs.last();
            int rowCount = rs.getRow();  // Get the number of rows
                        
            // Initialize a 2D array to hold the data for the table, with 4 columns
            Object[][] data = new Object[rowCount][5]; // 5 columns including tools column

            
            if (rowCount == 0) {
                return data;
            } else  {                 
                // Iterate over the result set to populate the data array
                int rowIndex = 0;
                do
                {
                    data[rowIndex][0] = rs.getString("nomination_id"); // First column: Nomination ID
                    data[rowIndex][1] = getFullNameById("STUDENT", "student_id", "first_name", "last_name", rs.getString("student_id") );   // Second column: Student ID   // Second column: Student ID
                    data[rowIndex][2] = getClubById(rs.getString("club_id")); // Third column: Club ID
                    data[rowIndex][3] = rs.getString("status");
                    data[rowIndex][4] = "";  // Fourth column: Tools (empty placeholder for buttons)
                    rowIndex++;
                }
                while (rs.previous());
                return data; 
            }
             // Return the populated data array
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            // Return an empty data array in case of an error
            return new Object[0][5];
        }
    }
        
    // Fetch candidateData from the NOMINATION table in the database
    public Object[][] fetchRequestedNominations(String election_id) {
        this.conn = DBConnection.getConnection();
        // SQL query to fetch nomination_id, student_id, and club_id columns from the NOMINATION table
        String query = "SELECT nomination_id, student_id, club_id FROM NOMINATION WHERE status IS NULL and election_id = '" + election_id +"'";
        
        // Using try-with-resources to automatically close resources
        try (PreparedStatement stmt = conn.prepareStatement(query, 
                ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)) {
            ResultSet rs = stmt.executeQuery();
            
            // Move the cursor to the last row to get the total number of rows
            rs.last();
            int rowCount = rs.getRow();  // Get the number of rows

            // Initialize a 2D array to hold the candidateData for the table, with 4 columns
            Object[][] nominationData = new Object[rowCount][4]; // 4 columns including tools column

            if (rowCount == 0) {
                return nominationData;
            } else  {
                // Iterate over the result set to populate the candidateData array
                int rowIndex = 0;
                do
                {
                    nominationData[rowIndex][0] = rs.getString("nomination_id"); // First column: Nomination ID
                    nominationData[rowIndex][1] = getFullNameById("STUDENT", "student_id", "first_name", "last_name", rs.getString("student_id") );   // Second column: Student ID
                    nominationData[rowIndex][2] = getClubById(rs.getString("club_id")); // Third column: Club ID      // Third column: Club ID
                    nominationData[rowIndex][3] = "";  // Fourth column: Tools (empty placeholder for buttons)
                    rowIndex++;
                }
                while (rs.previous());
                return nominationData;  // Return the populated candidateData array
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            // Return an empty candidateData array in case of an error
            return new Object[0][4];
        }
    }

    public String getFullNameById(String tableName, String idColumn, String fnameColumn, String lnameColumn, String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT " + fnameColumn + ", " + lnameColumn + " FROM " + tableName + " WHERE " + idColumn + " = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1) + " " + rs.getString(2);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String getClubById(String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT name FROM CLUB WHERE club_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }

    public String[] getElectionByAdminID(String id) {
    this.conn = DBConnection.getConnection();
    ArrayList<String> elections = new ArrayList<>();
    String query = "SELECT title FROM ELECTION WHERE admin_id = ?";
    
    try (PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, id);
        
        try (ResultSet rs = stmt.executeQuery()) {
            // Iterate through the ResultSet and add all titles to the list
            while (rs.next()) {
                elections.add(rs.getString(1));
            }
        }
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
    
    // Convert the ArrayList to an array and return
    return elections.toArray(new String[0]);
}
    
    public String[] getElections() {
        this.conn = DBConnection.getConnection();
        ArrayList<String> elections = new ArrayList<>();
        String query = "SELECT title FROM ELECTION";

        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            // Iterate through the ResultSet and add all titles to the list
            while (rs.next()) {
                elections.add(rs.getString(1));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            // Handle exceptions properly, maybe log the error or show a message
        }

        // Convert the ArrayList to an array and return
        return elections.toArray(new String[0]);
    }

    public String[] getStudentIdByElectionId(String id) {
    this.conn = DBConnection.getConnection();
    ArrayList<String> elections = new ArrayList<>();
    String query = "SELECT student_id FROM ELECTION WHERE election_id = ?";
    
    try (PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, id);
        
        try (ResultSet rs = stmt.executeQuery()) {
            // Iterate through the ResultSet and add all titles to the list
            while (rs.next()) {
                elections.add(rs.getString(1));
            }
        }
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
    
    // Convert the ArrayList to an array and return
    return elections.toArray(new String[0]);
}

    public String[] getClubByElectionID(String id) {
    this.conn = DBConnection.getConnection();
    ArrayList<String> elections = new ArrayList<>();
    String query = "SELECT name FROM CLUB WHERE election_id = ?";
    
    try (PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, id);
        
        try (ResultSet rs = stmt.executeQuery()) {
            // Iterate through the ResultSet and add all titles to the list
            while (rs.next()) {
                elections.add(rs.getString(1));
            }
        }
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
    
    // Convert the ArrayList to an array and return
    return elections.toArray(new String[0]);
}
     
    public boolean isAnyElectionNotPublished() {
        this.conn = DBConnection.getConnection();
        String sql = "SELECT COUNT(*) FROM ELECTION WHERE isValid = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 1); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int count = rs.getInt(1);
                    return count > 0; // Returns true if there is at least one record
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }
        
        return false; // Returns false if no record is found or an exception occurred
    }
     
    public String[] getElectionDetailsNotPublished() {
        this.conn = DBConnection.getConnection();
        String sql = "SELECT election_id, title, expiration_date FROM ELECTION WHERE published = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 0); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String electionId = String.valueOf(rs.getInt("election_id"));
                    String title = rs.getString("title");
                    String expDate = rs.getString("expiration_date");
                    results.add(electionId);
                    results.add(title); // Store each value in the list
                    results.add(expDate);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new String[0]); // Convert List to array
    }
    
    public int getElectionLastId() {
        
        int lastId = 3000;  // Default value if no records exist

        // SQL query to get the last ID
        String sql = "SELECT TOP 1 election_id FROM ELECTION ORDER BY election_id DESC";

        // JDBC statement and result set
        try (PreparedStatement stmt = this.conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Check if the result set has at least one record
            if (rs.next()) {
                lastId = rs.getInt("election_id");
                return lastId;
            } else return lastId;

        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return lastId;
}   
    
    public boolean submitElection(String[] info) {
    this.conn = DBConnection.getConnection();
    int last_election_id = getElectionLastId();  // Assuming this method retrieves the last ID correctly and increments it
    int new_election_id = last_election_id+=1;
    String insertQuery = "INSERT INTO ELECTION (" +
            "election_id, admin_id, title, year, nomination_start_date, nomination_end_date,"
            + "vote_start_date, vote_end_date, expiration_date, published, isNominating, isVoting, isRunning, isValid" +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?. ?, ?, ?, ?)";

    try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
        // Setting parameters for the prepared statement
        stmt.setInt(1, new_election_id);
        for (int i = 0; i < info.length ; i++) {
            stmt.setString(i + 2, info[i]);  // Info array starts from index 0, and SQL parameters start from index 2 in this case
        }

        // Execute the insert query
        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            return true;
        } else {
            return false;
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
        return false;
    }
}
   
    
    public String[] getRunningElections(){
        this.conn = DBConnection.getConnection();
        String sql = "SELECT title FROM ELECTION WHERE isRunning = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 1); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String title = rs.getString("title");
                    results.add(title); // Store each value in the list
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new String[0]); // Convert List to array
    }
    
    public String[] getRunningElectionsID(){
        this.conn = DBConnection.getConnection();
        String sql = "SELECT election_id FROM ELECTION WHERE isRunning = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 1); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String title = rs.getString("election_id");
                    results.add(title); // Store each value in the list
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new String[0]); // Convert List to array
    }
    
    public boolean checkStudentVote(String student_id, String election_id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM VOTE WHERE student_id = ? and election_id = ?";
        try (PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setString(1, student_id);
            statement.setString(2, election_id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0; // Return true if count is greater than 0
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            // Handle exception or rethrow as needed
        }
        return false;
    }
    
    public String getNominationResponseFromAdmin(String student_id, String election_id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT status FROM NOMINATION WHERE student_id = ? and election_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, student_id);
            stmt.setString(2, election_id);            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String[] getFullRunningElectionDetailsForVoting() {
        this.conn = DBConnection.getConnection();
        String sql = "SELECT election_id, admin_id, title, year, nomination_start_date, nomination_end_date, "
                + "vote_start_date, vote_end_date, expiration_date, published, isNominating, "
                + "isVoting, isRunning, isValid  FROM ELECTION WHERE isValid = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 1); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String electionId = String.valueOf(rs.getInt("election_id"));
                    String adminId = String.valueOf(rs.getInt("admin_id"));
                    String title = rs.getString("title");
                    String year = rs.getString("year");
                    String nomstart = rs.getString("nomination_start_date");
                    String nomend = rs.getString("nomination_end_date");
                    String votestart = rs.getString("vote_start_date");
                    String voteend = rs.getString("vote_end_date");
                    String expDate = rs.getString("expiration_date");
                    String publish = rs.getString("published");
                    String isNominating = rs.getString("isNominating");
                    String isVoting = rs.getString("isVoting");
                    String isRunning = rs.getString("isRunning");
                    String isValid = rs.getString("isValid");
                    results.add(electionId);
                    results.add(adminId); 
                    results.add(title);
                    results.add(year);
                    results.add(nomstart);
                    results.add(nomend); 
                    results.add(votestart);
                    results.add(voteend);
                    results.add(expDate); 
                    results.add(publish);
                    results.add(isNominating);
                    results.add(isVoting);
                    results.add(isRunning); 
                    results.add(isValid); 
                    
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new String[0]); // Convert List to array
    }
    
    public Object[][] fetchClubCandidates(String club_id) {
    String query = "SELECT candidate_id, nomination_id, election_id "
                 + "FROM CANDIDATE "
                 + "WHERE club_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        // Use parameterized query to safely pass the club_id
        stmt.setString(1, club_id);

        ResultSet rs = stmt.executeQuery();

        // Initialize a dynamic list to store the candidate data
        List<Object[]> candidateList = new ArrayList<>();

        // Iterate through the ResultSet and add rows to the list
        while (rs.next()) {
            Object[] candidateRow = new Object[3];  // 3 columns: candidate_id, nomination_id, election_id
            candidateRow[0] = rs.getInt("candidate_id");
            candidateRow[1] = rs.getInt("nomination_id");
            candidateRow[2] = rs.getInt("election_id");
            candidateList.add(candidateRow);
        }

        // Convert the list to a 2D array
        Object[][] candidateData = candidateList.toArray(new Object[0][]);

        return candidateData;  // Return the populated candidateData array

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
        return new Object[0][3];  // Return an empty array with 3 columns if there's an error
    }
}
    
    public Object[][] fetchSortedClubCandidates(String club_id) {
    String query = "SELECT candidate_id, nomination_id, election_id, nb_votes " +
                    "FROM CANDIDATE " +
                    "WHERE club_id = ? " +
                    "ORDER BY nb_votes DESC;";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        // Use parameterized query to safely pass the club_id
        stmt.setString(1, club_id);

        ResultSet rs = stmt.executeQuery();

        // Initialize a dynamic list to store the candidate data
        List<Object[]> candidateList = new ArrayList<>();

        // Iterate through the ResultSet and add rows to the list
        while (rs.next()) {
            Object[] candidateRow = new Object[4];  // 3 columns: candidate_id, nomination_id, election_id
            candidateRow[0] = rs.getInt("candidate_id");
            candidateRow[1] = rs.getInt("nomination_id");
            candidateRow[2] = rs.getInt("election_id");
            candidateRow[3] = rs.getInt("nb_votes");
            candidateList.add(candidateRow);
        }

        // Convert the list to a 2D array
        Object[][] candidateData = candidateList.toArray(new Object[0][]);

        return candidateData;  // Return the populated candidateData array

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
        return new Object[0][3];  // Return an empty array with 3 columns if there's an error
    }
}
    
    public String getVotesNumber(String election_id) {
    this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM VOTE WHERE election_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, election_id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String getClubsNumber(String election_id) {
    this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM CLUB WHERE election_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, election_id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String getNominationsNumber(String election_id) {
    this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM NOMINATION WHERE election_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, election_id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
     
     public String getApprovedNominationsNumber(String election_id) {
    this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM NOMINATION WHERE election_id = ? AND status = 'True'";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, election_id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
     
    public String getRejectedNominationsNumber(String election_id) {
    this.conn = DBConnection.getConnection();
        String query = "SELECT COUNT(*) FROM NOMINATION WHERE election_id = ? AND status = 'False'";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, election_id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    public Object[][] getClubsInfoByElection(String election_id) {
         this.conn = DBConnection.getConnection();
        String sql = "SELECT club_id, election_id, name, type, number_of_membes, campus_id FROM CLUB WHERE election_id = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, election_id); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String club_id = String.valueOf(rs.getInt("club_id"));
                    String elec_id = String.valueOf(rs.getInt("election_id"));
                    String name = rs.getString("name");
                    String type = rs.getString("type");
                    String number_of_membes = String.valueOf(rs.getInt("number_of_membes"));
                    String campus_id = String.valueOf(rs.getInt("campus_id"));
                    results.add(club_id);
                    results.add(elec_id); // Store each value in the list
                    results.add(name);
                    results.add(type);
                    results.add(number_of_membes); // Store each value in the list
                    results.add(campus_id);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new Object[0][0]); // Convert List to array
    
    }
    
    public String[] getClubsIdByElection(String election_id) {
        this.conn = DBConnection.getConnection();
        String sql = "SELECT club_id FROM CLUB WHERE election_id = ?";
        List<String> results = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.valueOf(election_id)); // Setting the parameter value to 0
            
            try (ResultSet rs = pstmt.executeQuery()) { 
                while (rs.next()) {
                    String club_id = String.valueOf(rs.getInt("club_id"));
                    results.add(club_id);
 
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Handle SQL exceptions
        }

        return results.toArray(new String[0]); // Convert List to array
    
 
    }
    
    public String getIdByNomination(String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT student_id FROM NOMINATION WHERE nomination_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String getNominationByCandidate(String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT nomination_id FROM CANDIDATE WHERE candidate_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
    
    public String getFullNameFromcandidate(String id) {
        String nomination_id = getNominationByCandidate(id);
        String student_id = getIdByNomination(nomination_id);
        String fullname = getFullNameById("STUDENT", "student_id", "first_name", "last_name", student_id);
        return fullname;
    }

    public Object getVotesForCandidate(String id) {
        this.conn = DBConnection.getConnection();
        String query = "SELECT nb_votes FROM CANDIDATE WHERE candidate_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return null;
    }
}
