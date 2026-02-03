package org.example.db;

import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseFeeder {

    public static void main(String[] args) {
        int[] data = DatabaseFeeder.loadFromFile("Z:\\UTP\\untitled\\src\\circles.bin");
        DatabaseFeeder.feedDB(data);
    }

    private static void feedDB(int[] data) {
        String url = "jdbc:h2:file:Z:/UTP/Circles/untitled/dbRes";

        String sql = "INSERT INTO circles (x, y, r, g, b) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int val : data) {
                int[] res = PositionAndColor.decode(val);
                Color c = PositionAndColor.byteToColor(res[2]);

                ps.setInt(1, res[0]);       // x
                ps.setInt(2, res[1]);       // y
                ps.setInt(3, c.getRed());   // r
                ps.setInt(4, c.getGreen()); // g
                ps.setInt(5, c.getBlue());  // b

                ps.addBatch();
            }

            ps.executeBatch();

            System.out.println("All circles inserted into database successfully!");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private static int[] loadFromFile(String absolutePath) {
        int[] circles = null;
        try (FileChannel channel = FileChannel.open(Paths.get(absolutePath), StandardOpenOption.READ)) {
            long fileSize = channel.size();
            ByteBuffer buffer = ByteBuffer.allocate((int) fileSize);

            channel.read(buffer);
            buffer.flip();

            int circlesCount = buffer.getInt();
            circles = new int[circlesCount];

            for (int i = 0; i < circlesCount; i++) {
                circles[i] = buffer.getInt();
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return circles;
    }
}
