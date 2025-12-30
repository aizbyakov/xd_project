package com.andrei.izbiakov.prj.xd;

import com.andrei.izbiakov.prj.xd.engine.Engine;
import com.andrei.izbiakov.prj.xd.gui.MainWindow;
import com.andrei.izbiakov.prj.xd.scene.Scene;

import javax.swing.*;
import java.awt.event.WindowEvent;


public class XD {
    private static Engine ENGINE;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(XD::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        Scene scene = new Scene();

        ENGINE = new Engine(scene);

        MainWindow main_window = new MainWindow(scene);
        main_window.setTitle("xD Project");
        main_window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        main_window.addWindowStateListener(XD::onWindowStateChanged);
        main_window.setResizable(false);

        main_window.pack();

        main_window.setLocationRelativeTo(null);

        main_window.setVisible(true);

        ENGINE.start();
    }

    private static void onWindowStateChanged(WindowEvent args) {
        if (args.getNewState() == WindowEvent.WINDOW_OPENED - WindowEvent.WINDOW_FIRST)
            ENGINE.start();
        if (args.getNewState() == WindowEvent.WINDOW_CLOSING - WindowEvent.WINDOW_FIRST)
            ENGINE.stop();
    }
}
