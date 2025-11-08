package com.amir.queryorbit.fileDAO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
/*
FileDAO class for performing Create & Read operations on document records
 */
public class FileDAO {

    private final String URL;
    private final String USER;
    private final String PASSWORD;

    public FileDAO(@Value("${spring.datasource.url}") String URL,
                   @Value("${spring.datasource.username}") String USER,
                   @Value("${spring.datasource.password}") String PASSWORD) {
        this.URL = URL;
        this.USER = USER;
        this.PASSWORD = PASSWORD;
    }

    public Integer getNumOfDocProcessed() {
        // mySQL query to get the total number of processed docs
        String query = "SELECT numOfDocProcessed FROM doc_count LIMIT 1";

        try {
            // Create the connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // Prepare the statement
            Statement stmt = conn.createStatement();
            // Execute the statement
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                return rs.getInt("numOfDocProcessed");
            }
            // Close the connection
            conn.close();
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setNumOfDocProcessed(String docId) {
        // SQL query to increment the count of processed documents
        String updateQuery = "UPDATE doc_count SET numOfDocProcessed = numOfDocProcessed + 1 WHERE id = 1";
        // Save doc metadata in the DB
        String insertDocQuery = "INSERT INTO documents (docId) VALUES (?)";

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            PreparedStatement insertStmt = conn.prepareStatement(insertDocQuery);

            //  increment total count
            updateStmt.executeUpdate();

            // insert doc metadata
            insertStmt.setString(1, docId);
            insertStmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
