package juan.castillo.prueba.model;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteService {

    public static void mostrarReporteRegistros() throws Exception {
        String rutaReporte = "/juan/castillo/prueba/reporte_registros.jrxml";
        InputStream reportStream = ReporteService.class.getResourceAsStream(rutaReporte);

        if (reportStream == null) {
            throw new IllegalStateException("No se encontró el reporte en: " + rutaReporte);
        }

        try (Connection cn = ConexionBD.obtenerConexion()) {
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            Map<String, Object> parametros = new HashMap<>();
            JasperPrint print = JasperFillManager.fillReport(jasperReport, parametros, cn);
            JasperViewer.viewReport(print, false);
        }
    }
}

