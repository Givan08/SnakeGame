package com.example.javafxsnakegame;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class DB {
    private static final String DB_URL = "jdbc:sqlite:snake_scores.db";

    public DB() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if (conn != null) {
                String createTableSQL = "CREATE TABLE IF NOT EXISTS scores ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "player_name TEXT NOT NULL,"
                        + "score INTEGER NOT NULL"
                        + ");";
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute(createTableSQL);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void saveScore(String playerName, int score) {
        String sql = "INSERT INTO scores(player_name, score) VALUES(?,?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, playerName);
            pstmt.setInt(2, score);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<ScoreEntry> getHighScores() {
        String sql = "SELECT player_name, score FROM scores ORDER BY score DESC LIMIT 10";
        List<ScoreEntry> scores = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                scores.add(new ScoreEntry(rs.getString("player_name"), rs.getInt("score")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return scores;
    }

    public static class ScoreEntry {
        String playerName;
        int score;

        public ScoreEntry(String playerName, int score) {
            this.playerName = playerName;
            this.score = score;
        }

        @Override
        public String toString() {
            return playerName + ": " + score;
        }
    }
}
