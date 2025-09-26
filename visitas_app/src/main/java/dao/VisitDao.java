package dao;

import interfaces.IVisit;
import models.Visit;
import org.jetbrains.annotations.NotNull;
import java.sql.SQLException;
import util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class VisitDao implements IVisit {
//    public void createVisit(@NotNull Visit v) throws SQLException {
//        String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?, ?, ?, ?, ?)";
//
//        try (Connection con = Conexion.getConnection();
//            PreparedStatement ps = con.prepareStatement(sql)) {
//            ps.setString(1, v.getVisitorName());
//            ps.setString(2, v.getVisitorDocument());
//            if (v.getVisitorEmail() == null) ps.setNull(3, Types.VARCHAR);
//            else ps.setString(3, v.getVisitorEmail());
//            ps.setString(4, v.getHostName());
//            ps.setString(5, v.getReason());
//            ps.executeUpdate();
//        }
//    }
//
//    public int closeVisit(long id) throws SQLException {
//        String sql = "UPDATE visit SET visit_exit = NOW() WHERE id = ? AND visit_exit IS NULL";
//        try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
//            ps.setLong(1, id);
//            return ps.executeUpdate();
//        }
//    }
//
//    public List<Visit> listAll() throws SQLException {
//        String sql = "SELECT id, visitor_name, visitor_document, visitor_email, host_name, reason, visit_entry, visit_exit FROM visit ORDER BY visit_entry DESC ";
//        try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//            return mapAll(rs);
//        }
//    }
//
//    public List<Visit> listToday() throws SQLException {
//        String sql = "SELECT id, visitor_name, visitor_document, visitor_email, host_name, reason, visit_entry, visit_exit FROM visit WHERE visit_entry::date = CURRENT_DATE ORDER BY visit_entry DESC ";
//        try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery()) {
//            return mapAll(rs);
//        }
//    }
//
//    public List<Visit> listOpen() throws SQLException {
//        String sql = "SELECT id, visitor_name, visitor_document, visitor_email, host_name, reason, visit_entry, visit_exit FROM visit WHERE visit_exit IS NULL ORDER BY visit_entry";
//        try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery()) {
//            return mapAll(rs);
//        }
//    }

//    private List<Visit> mapAll(ResultSet rs) throws SQLException {
//        List<Visit> list = new ArrayList<>();
//        while (rs.next()) {
//            Visit v = new Visit();
//            v.setId(rs.getLong("id"));
//            v.setVisitorName(rs.getString("visitor_name"));
//            v.setVisitorDocument(rs.getString("visitor_document"));
//            v.setVisitorEmail(rs.getString("visitor_email"));
//            v.setHostName(rs.getString("host_name"));
//            v.setReason(rs.getString("reason"));
//
//            Timestamp entry = rs.getTimestamp("visit_entry");
//            Timestamp exit = rs.getTimestamp("visit_exit");
//            v.setVisitEntry(entry != null ? entry.toLocalDateTime() : null);
//            v.setVisitExit(exit != null ? exit.toLocalDateTime() : null);
//
//            list.add(v);
//        }
//        return list;
//    }

    @Override
    public void agregar(Visit visita) {
        try{
            String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            ps.setString(1, visita.getVisitorName());
            ps.setString(2, visita.getVisitorDocument());
            ps.setString(3, visita.getVisitorEmail());
            ps.setString(4, visita.getHostName());
            ps.setString(5, visita.getReason());
            ps.executeUpdate();
            ps.close();
            System.out.println("Visita agregada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al agregar visita." + e.getMessage());
        }
    }

    @Override
    public ArrayList<Visit> obtenerVisitas() {
        ArrayList<Visit> visitas = new ArrayList<>();

        try {
            String sql = "SELECT * FROM visit ORDER BY visitor_name ASC";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Visit vis = new Visit();
                vis.setId(rs.getLong("id"));
                vis.setVisitorName(rs.getString("visitor_name"));
                vis.setVisitorDocument(rs.getString("visitor_document"));
                vis.setVisitorEmail(rs.getString("visitor_email"));
                vis.setHostName(rs.getString("host_name"));
                vis.setReason(rs.getString("reason"));
                visitas.add(vis);
            }

        } catch (SQLException e) {
            System.out.println("Error. " + e.getMessage());
        }
        return visitas;
    }
}
