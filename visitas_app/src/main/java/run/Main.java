package run;

import dao.VisitDao;
import models.Visit;
import util.Conexion;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws SQLException {

        Visit visita = new Visit("Antony Lacayo", "123",
                "lacayo@gmail.com", "DGarcia", "Consulta");

        VisitDao dao = new VisitDao();

        dao.agregar(visita);

        ArrayList<Visit> visitas = dao.obtenerVisitas();

        for (Visit v : visitas) {
            System.out.println(v);
        }

//        visitas.forEach(System.out::println);

    }
}
