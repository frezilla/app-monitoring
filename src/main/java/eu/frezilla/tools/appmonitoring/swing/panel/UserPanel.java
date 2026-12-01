package eu.frezilla.tools.appmonitoring.swing.panel;

import eu.frezilla.tools.appmonitoring.service.user.AccountStatusReport;
import eu.frezilla.tools.appmonitoring.service.user.ConnectionReport;
import eu.frezilla.tools.appmonitoring.service.user.UserService;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Locale;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

public class UserPanel extends JPanel {
    
    private final UserService userService = new UserService();
    
    public UserPanel() {
        createUI();
    }
    
    private JPanel createAccountStatusPanel() {
        AccountStatusReport report = userService.generateAccountStatusReport();
        
        DefaultPieDataset dataSet = new DefaultPieDataset();
        dataSet.setValue("Comptes actifs", report.getActiveRecord().count());
        dataSet.setValue("Comptes inactifs", report.getInactiveRecord().count());
        dataSet.setValue("Comptes désactivés", report.getDisabledRecord().count());
        
        JFreeChart chart = ChartFactory.createPieChart(
                "Statut des comptes utilisateurs",
                dataSet,
                true,
                true,
                Locale.FRANCE
        );
        
        return new ChartPanel(chart);
    }

    private JPanel createConnectionPanel() {
        ConnectionReport report = userService.generateConnectionReport();
        
        DefaultCategoryDataset dataSet = new DefaultCategoryDataset();
        dataSet.addValue(report.getNever().count(), "connexions", "Jamais");
        dataSet.addValue(report.getBefore().count(), "connexions", "Avant");
        dataSet.addValue(report.getCurrentMonthMinus5().count(), "connexions", "-5");
        dataSet.addValue(report.getCurrentMonthMinus4().count(), "connexions", "-4");
        dataSet.addValue(report.getCurrentMonthMinus3().count(), "connexions", "-3");
        dataSet.addValue(report.getCurrentMonthMinus2().count(), "connexions", "-2");
        dataSet.addValue(report.getCurrentMonthMinus1().count(), "connexions", "-1");
        dataSet.addValue(report.getCurrentMonth().count(), "connexions", "Mois en cours");
        
        JFreeChart barChart = ChartFactory.createBarChart("Date de dernière connexion des profils non désactivés", "Période", "Nombre", dataSet, PlotOrientation.VERTICAL, true, true, false);
        
        return new ChartPanel(barChart);
    }
    
    private void createUI() {
        setLayout(new GridBagLayout());
        
        add(createAccountStatusPanel(), JPanelUtils.createDefaultGBC(1, 1));
        add(createConnectionPanel(), JPanelUtils.createDefaultGBC(2, 1));
    }
    
}
