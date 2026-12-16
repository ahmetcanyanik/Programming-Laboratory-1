
package stopwatch;

import java.awt.*;
import javax.swing.*;

public class Stopwatch {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setSize(350, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 36));

        JButton startBtn = new JButton("Start");
        JButton stopBtn = new JButton("Stop");
        JButton recordBtn = new JButton("Record");
        JButton restartBtn = new JButton("Restart");

        JTextArea recordArea = new JTextArea(8, 25);
        recordArea.setEditable(false);

        frame.add(timeLabel);
        frame.add(startBtn);
        frame.add(stopBtn);
        frame.add(recordBtn);
        frame.add(restartBtn);
        frame.add(new JScrollPane(recordArea));

        int[] seconds = {0};
        int[] count = {0};

        Timer timer = new Timer(1000, e -> {
            seconds[0]++;
            int m = seconds[0] / 60;
            int s = seconds[0] % 60;
            timeLabel.setText(String.format("%02d:%02d", m, s));
        });

        startBtn.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        stopBtn.addActionListener(e -> timer.stop());

        recordBtn.addActionListener(e -> {
            count[0]++;
            recordArea.append(count[0] + " " + timeLabel.getText() + "\n");
        });

        restartBtn.addActionListener(e -> {
            seconds[0] = 0;
            count[0] = 0;
            timeLabel.setText("00:00");
            recordArea.setText("");
            timer.restart();
        });

        frame.setVisible(true);
    }
}
