

    package appletdemo;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

    public class BouncingTextApplet extends Applet implements Runnable {

        private Thread thread;
        private int x = 0;
        private String name = "TIZBIT ALEMAYEHU";
        private int step = 5;
        private boolean running = false;

        public void init() {
            setSize(400, 200);
            setBackground(Color.BLACK);
        }

        public void start() {
            if (thread == null) {
                running = true;
                thread = new Thread(this);
                thread.start();
            }
        }

        public void stop() {
            running = false;
            thread = null;
        }

        public void run() {
            while (running) {
                x += step;
                if (x > getWidth()) {
                    x = 0;
                }
                repaint();
                try {
                    Thread.sleep(100);

                } catch (InterruptedException e) {

                }
            }
        }

        public void paint(Graphics g) {
            g.setColor(Color.GREEN);
            g.drawString(name, x, getHeight() / 2);
        }
    }

