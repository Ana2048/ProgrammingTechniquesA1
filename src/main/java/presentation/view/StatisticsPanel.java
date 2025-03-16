package presentation.view;
import javax.swing.*;
import java.awt.*;
public class StatisticsPanel extends JPanel{

    private JTextArea statisticsArea;
    private JButton showStatisticsButton;

    public StatisticsPanel(){

        setLayout(new BorderLayout());

        statisticsArea = new JTextArea();
        statisticsArea.setEditable(false);
        showStatisticsButton = new JButton("Show Statistics");

        add(statisticsArea, BorderLayout.CENTER);
        add(showStatisticsButton, BorderLayout.SOUTH);
    }

    public JTextArea getStatisticsArea() {
        return statisticsArea;
    }

    public JButton getShowStatisticsButton() {
        return showStatisticsButton;
    }

}
