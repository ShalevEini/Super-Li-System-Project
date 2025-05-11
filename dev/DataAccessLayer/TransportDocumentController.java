package DataAccessLayer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransportDocumentController {
    private static final String TABLE_NAME = "TransportDocumentDAO";
    private final String connectionString;

    public TransportDocumentController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

    public void addTransportDocument(TransportDocumentDAO docDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TransportDocumentDAO.CN_TRANSPORT_ID + ", " +
                TransportDocumentDAO.CN_DESTINATION_ADDRESS +
                ") VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, docDAO.getTransportId());
            pstmt.setString(2, docDAO.getDestinationAddress());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The transport document was not added.");
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    docDAO.setDocumentId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating transport document failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new Exception("Database error adding transport document: " + e.getMessage(), e);
        }
    }

    public List<TransportDocumentDAO> getDocumentsByTransportId(int transportId) {
        List<TransportDocumentDAO> documents = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + TransportDocumentDAO.CN_TRANSPORT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, transportId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                TransportDocumentDAO docDAO = new TransportDocumentDAO(
                        rs.getInt(TransportDocumentDAO.CN_DOCUMENT_ID),
                        rs.getInt(TransportDocumentDAO.CN_TRANSPORT_ID),
                        rs.getString(TransportDocumentDAO.CN_DESTINATION_ADDRESS)
                );
                DocumentItemController dic = new DocumentItemController();
                docDAO.setDocumentItems(dic.getItemsByDocumentId(docDAO.getDocumentId()));
                docDAO.persistAfterLoad();
                documents.add(docDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching documents for transport ID '" + transportId + "': " + e.getMessage());
        }
        return documents;
    }

    public void deleteDocumentsByTransportIdCascade(int transportId) throws SQLException {
        List<TransportDocumentDAO> docsToDelete = getDocumentsByTransportId(transportId);
        DocumentItemController dic = new DocumentItemController();
        for(TransportDocumentDAO doc : docsToDelete){
            dic.deleteItemsByDocumentId(doc.getDocumentId());
        }

        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + TransportDocumentDAO.CN_TRANSPORT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, transportId);
            pstmt.executeUpdate();
        }
    }

    public void deleteAllData() {
        String sql = "DELETE FROM " + TABLE_NAME;
        try (Connection con = DriverManager.getConnection(this.connectionString);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + TABLE_NAME);
        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + TABLE_NAME + "': " + e.getMessage());
        }
    }
}