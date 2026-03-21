package reports;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;
import java.util.HashMap;

import DBConnection.DBConnection;

public class ReportViewer {

    // ===== Show Loan Detailed Report =====
    public static void showLoanDetailedReport() {
        try {
            Connection con = DBConnection.getConnection();

            // Load JasperReport from resources folder via classpath
            JasperReport jr = (JasperReport) JRLoader.loadObject(
                    ReportViewer.class.getClassLoader().getResource("LoanDetailedReport.jasper")
            );

            // Fill the report with data from DB
            JasperPrint jp = JasperFillManager.fillReport(jr, new HashMap<>(), con);

            // Display the report
            JasperViewer.viewReport(jp, false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Show Loan Summary Report =====
    public static void showLoanSummaryReport() {
        try {
            Connection con = DBConnection.getConnection();

            JasperReport jr = (JasperReport) JRLoader.loadObject(
                    ReportViewer.class.getClassLoader().getResource("LoanSummaryReport.jasper")
            );

            JasperPrint jp = JasperFillManager.fillReport(jr, new HashMap<>(), con);

            JasperViewer.viewReport(jp, false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}