import javax.swing.*;
import java.awt.*;

class TimePanel extends JPanel {
    public Timer timer;
    public int x = 0, y = 0, z = 0, t = 0;

    public TimePanel() {
        timer = new Timer(1000, e -> {
            t++;
            if (t > 9) {
                t = 0;
                z++;
            }
            if (z == 6) {
                z = 0;
                y++;
            }
            if (y > 9) {
                y = 0;
                x++;
            }
            repaint();
        });
    }

    public void startTimer() { timer.start(); }
    public void stopTimer() { timer.stop(); }
    public void restartTimer() {
        x = 0; y = 0; z = 0; t = 0;
        repaint();
        timer.restart();
    }
    public String record() {
        return "" + x + y + ":" + z + t;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.drawString("Elapsed Time", 10, 20);

        g.setFont(new Font("Monospaced", Font.BOLD, 28));
        g.drawString("" + x + y + ":" + z + t, 10, 55);
    }
}

public class Main {
    private static int recordedCount = 0;
    public static void main(String[] args) {
        JFrame f = new JFrame("Timer");
        TimePanel p = new TimePanel();
        JPanel bar = new JPanel();

        JLabel controlLabel = new JLabel("Controls");
        JLabel logLabel = new JLabel("Recorded Times");

        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton restart = new JButton("Restart");
        JButton record = new JButton("Record");

        JTextArea log = new JTextArea(7, 7);
        log.setEditable(false);
        log.setLineWrap(false);
        JScrollPane pane = new JScrollPane(log);

        start.addActionListener(e -> p.startTimer());
        stop.addActionListener(e -> p.stopTimer());
        record.addActionListener(e -> {
            recordedCount++;
            log.append(recordedCount + " - " + p.record() + "\n");
        });
        restart.addActionListener(e -> {
            log.setText("");
            p.restartTimer();
        });

        bar.add(controlLabel);
        bar.add(start); bar.add(stop); bar.add(record); bar.add(restart);
        bar.add(logLabel); bar.add(pane);
        f.add(bar, BorderLayout.SOUTH);
        f.add(p);
        f.setSize(400, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}