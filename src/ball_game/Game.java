package ball_game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Timer;
import java.util.TimerTask;

public class Game extends Canvas {
    Ball ball1 = new Ball(0, 10, 100, 100);
    Ball ball2 = new Ball(100, 100, 100, 100);
    Ball ball3 = new Ball(200, 200, 100, 100);

    int _worldW = 600;
    int _worldH = 600;
    int _worldBuffer = 50;

    public Game() {
        JFrame frame = new JFrame();
        this.setSize(_worldW, _worldH);
        frame.setTitle("The ball game.");
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Timer t = new Timer();
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                t.cancel();
                tt.cancel();
            }
        });

        Ball.setWorld(this.getPlayAreaWidth(),  this.getPlayAreaHeight());
    }

    public void draw() {
        this.repaint();
    }

    public void paint(Graphics g) {
        g.drawRect(0, 0, this.getPlayAreaWidth(),  this.getPlayAreaHeight());

        g.drawOval(ball1._x, ball1._y, ball1._w, ball1._h);
        g.drawOval(ball2._x, ball2._y, ball2._w, ball2._h);
        g.drawOval(ball3._x, ball3._y, ball3._w, ball3._h);

        ball1.move();
        ball2.move();
        ball3.move();
    }

    private int getPlayAreaWidth() {
        return _worldW - _worldBuffer;
    }

    private int getPlayAreaHeight() {
        return _worldH - _worldBuffer;
    }
}
