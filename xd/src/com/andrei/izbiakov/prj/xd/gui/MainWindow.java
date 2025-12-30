package com.andrei.izbiakov.prj.xd.gui;

import com.andrei.izbiakov.prj.xd.XdJsonParser;
import com.andrei.izbiakov.prj.xd.scene.Scene;
import com.andrei.izbiakov.prj.xd.scene.XdObject;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;

public class MainWindow extends JFrame {
    private final DecimalFormat distanceToProjectionPlaneFormatter = new DecimalFormat("#.00");

    private final Scene scene;

    private Canvas canvas;

    private JCheckBox jCheckboxShowOrigin;
    private JCheckBox jCheckboxShowCounts;
    private JSlider jSliderFov;
    private JSlider jSlider_zShift;
    private JSlider jSliderAngelShift;
    private Label jLabelDistanceToProjectionPlane;

    private JCheckBox jCheckboxShowObject;
    private JCheckBox jCheckBoxUpdateObjectRotationX;
    private JCheckBox jCheckBoxUpdateObjectRotationY;
    private JCheckBox jCheckBoxUpdateObjectRotationZ;
    private JCheckBox jCheckBoxUpdateObjectRotationW;
    private JCheckBox jCheckBoxUpdateObjectMoveX;
    private JCheckBox jCheckBoxUpdateObjectMoveY;
    private JCheckBox jCheckBoxUpdateObjectMoveZ;
    private JSlider jSliderObjectMultiplier;
    private JButton jButtonObjectDisableTransformation;
    private JButton jButtonObjectReset;

    public MainWindow(Scene scene) {
        this.scene = scene;

        initControls();

        setFontToAllComponents(this, new Font(Font.SANS_SERIF, Font.BOLD, 12));

        scene.setCanvas(canvas);

        initUiStates();

        refreshUiScene();
        refreshUiObject();
    }

    private void initUiStates() {
        jCheckboxShowOrigin.setSelected(scene.isShowOrigin());
        jCheckboxShowCounts.setSelected(scene.isShowCounts());
        jSliderFov.setValue((int) scene.getFov());
        jSlider_zShift.setValue((int) scene.getzShiftGlobal());
        jSliderAngelShift.setValue((int)(scene.getAngelShift() * 10));
    }

    private void refreshUiObject() {
        jCheckboxShowObject.setSelected(scene.isShowObject());
        jCheckBoxUpdateObjectRotationX.setSelected(scene.isUpdateObjectRotationX());
        jCheckBoxUpdateObjectRotationY.setSelected(scene.isUpdateObjectRotationY());
        jCheckBoxUpdateObjectRotationZ.setSelected(scene.isUpdateObjectRotationZ());
        jCheckBoxUpdateObjectRotationW.setSelected(scene.isUpdateObjectRotationW());
        jCheckBoxUpdateObjectMoveX.setSelected(scene.isUpdateObjectMoveX());
        jCheckBoxUpdateObjectMoveY.setSelected(scene.isUpdateObjectMoveY());
        jCheckBoxUpdateObjectMoveZ.setSelected(scene.isUpdateObjectMoveZ());
        jSliderObjectMultiplier.setValue((int) scene.getTetrahedronMultiplier());
    }

    private void refreshUiScene() {
        jLabelDistanceToProjectionPlane.setText("Distance to projection plane: " + distanceToProjectionPlaneFormatter.format(scene.getDistanceToProjectionPlane()));
    }

    private void initControls() {
        setLayout(new GridBagLayout());

        canvas = new Canvas();
        canvas.setPreferredSize(Scene.SCENE_SIZE);
        canvas.setIgnoreRepaint(true);

        createMenuBar();

        add(canvas, getGridBagConstraints(1, 0, 0, 0));

        JPanel jPanelSceneControls = new JPanel(false);
        jPanelSceneControls.setLayout(new GridBagLayout());
        add(jPanelSceneControls, getGridBagConstraints(1, 1, 0, 0));

        createSceneControls(jPanelSceneControls);

        JPanel jPanelObjectControls = new JPanel(false);
        jPanelObjectControls.setLayout(new GridBagLayout());
        add(jPanelObjectControls, getGridBagConstraints(2, 0, 0, 0));

        createObjectControls(jPanelObjectControls);
    }

    private static void setFontToAllComponents(Component component, Font font) {
        if (!(component instanceof JSlider))
            component.setFont(font);

        if (component instanceof Container) {
            Container container = (Container) component;
            for (int i = 0; i < container.getComponents().length; i++) {
                setFontToAllComponents(container.getComponent(i), font);
            }
        }
    }

    private void createMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();

        JMenu file = new JMenu("File");
        file.setMnemonic(KeyEvent.VK_F);

        JMenuItem jMenuItemExit = new JMenuItem("Exit", new ImageIcon(this.getClass().getResource("/icon/exit.png")));
        jMenuItemExit.setMnemonic(KeyEvent.VK_E);
        jMenuItemExit.setToolTipText("Exit application");
        jMenuItemExit.addActionListener((ActionEvent event) -> System.exit(0));

        file.add(jMenuItemExit);

        JMenuItem jMenuItemLoadObject = new JMenuItem("Load Object", new ImageIcon(this.getClass().getResource("/icon/add.png")));
        jMenuItemLoadObject.setMnemonic(KeyEvent.VK_L);
        jMenuItemLoadObject.setToolTipText("Load new object from JSON file");
        jMenuItemLoadObject.addActionListener((ActionEvent event) -> chooseFile());

        file.add(jMenuItemLoadObject);

        jMenuBar.add(file);

        setJMenuBar(jMenuBar);
    }

    private void chooseFile() {
        JFileChooser jFileChooser = new JFileChooser(FileSystemView.getFileSystemView().getDefaultDirectory());
        jFileChooser.setFileFilter(new FileNameExtensionFilter( "JSON", "json"));

        if(jFileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
            createXdObjectFromFile(jFileChooser.getSelectedFile());
    }

    private void createXdObjectFromFile(File file) {
        try {
            XdObject xdObject = XdJsonParser.parse(file);

            scene.addNewObject(xdObject);

            JOptionPane.showMessageDialog(this, "Object name: " + xdObject.name);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "File could not be read: " + file.getName());
        }
    }

    private void createSceneControls(JPanel jPanelSceneControls) {
        jCheckboxShowOrigin = new JCheckBox("Show Origin");
        jCheckboxShowOrigin.addActionListener(this::onCheckboxStateChanged);
        jPanelSceneControls.add(jCheckboxShowOrigin, getGridBagConstraints(0, 0, 0, 0));

        jCheckboxShowCounts = new JCheckBox("Show Counts");
        jCheckboxShowCounts.addActionListener(this::onCheckboxStateChanged);
        jPanelSceneControls.add(jCheckboxShowCounts, getGridBagConstraints(0, 1, 0, 0));

        jPanelSceneControls.add(new Label("FOV Horizontal", Label.CENTER), getGridBagConstraints(1, 0, 5, 0));
        jSliderFov = getSlider(180, 5, 10, 20);
        jSliderFov.addChangeListener(this::onSliderChanged);
        jPanelSceneControls.add(jSliderFov, getGridBagConstraints(1, 1, 5, 0));

        jPanelSceneControls.add(new Label("Global Z shift", Label.CENTER), getGridBagConstraints(2, 0, 5, 0));
        jSlider_zShift = getSlider(1000, 10, 100, 100);
        jSlider_zShift.addChangeListener(this::onSliderChanged);
        jPanelSceneControls.add(jSlider_zShift, getGridBagConstraints(2, 1, 5, 0));

        jPanelSceneControls.add(new Label("Global Angle Shift", Label.CENTER), getGridBagConstraints(0, 2, 5, 0));
        jSliderAngelShift = getSlider(100, 5, 10, 10);
        jSliderAngelShift.addChangeListener(this::onSliderChanged);
        jPanelSceneControls.add(jSliderAngelShift, getGridBagConstraints(0, 3, 5, 0));

        jLabelDistanceToProjectionPlane = new Label("", Label.CENTER);
        jPanelSceneControls.add(jLabelDistanceToProjectionPlane, getGridBagConstraints(1, 2, 0, 0));
    }

    private void createObjectControls(JPanel jPanel) {
        jCheckboxShowObject = new JCheckBox("Show Object");
        jCheckboxShowObject.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckboxShowObject, getGridBagConstraints(0, 0, 0, 0));

        jCheckBoxUpdateObjectRotationX = new JCheckBox("Rotation X");
        jCheckBoxUpdateObjectRotationX.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectRotationX, getGridBagConstraints(0, 1, 0, 0));

        jCheckBoxUpdateObjectRotationY = new JCheckBox("Rotation Y");
        jCheckBoxUpdateObjectRotationY.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectRotationY, getGridBagConstraints(0, 2, 0, 0));

        jCheckBoxUpdateObjectRotationZ = new JCheckBox("Rotation Z");
        jCheckBoxUpdateObjectRotationZ.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectRotationZ, getGridBagConstraints(0, 3, 0, 0));

        jCheckBoxUpdateObjectRotationW = new JCheckBox("Rotation W");
        jCheckBoxUpdateObjectRotationW.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectRotationW, getGridBagConstraints(0, 4, 0, 0));

        jCheckBoxUpdateObjectMoveX = new JCheckBox("Move X");
        jCheckBoxUpdateObjectMoveX.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectMoveX, getGridBagConstraints(0, 5, 0, 0));

        jCheckBoxUpdateObjectMoveY = new JCheckBox("Move Y");
        jCheckBoxUpdateObjectMoveY.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectMoveY, getGridBagConstraints(0, 6, 0, 0));

        jCheckBoxUpdateObjectMoveZ = new JCheckBox("Move Z");
        jCheckBoxUpdateObjectMoveZ.addActionListener(this::onCheckboxStateChanged);
        jPanel.add(jCheckBoxUpdateObjectMoveZ, getGridBagConstraints(0, 7, 0, 0));

        jPanel.add(new Label("Size multiplier", Label.CENTER), getGridBagConstraints(0, 8, 0, 0));

        jSliderObjectMultiplier = getSlider(300, 10, 100, 100);
        jSliderObjectMultiplier.addChangeListener(this::onSliderChanged);
        jPanel.add(jSliderObjectMultiplier, getGridBagConstraints(0, 9, 0, 0));

        jButtonObjectDisableTransformation = new JButton("Disable transformation");
        jButtonObjectDisableTransformation.addActionListener(this::onButtonClicked);
        jPanel.add(jButtonObjectDisableTransformation, getGridBagConstraints(0, 10, 0, 0));

        jButtonObjectReset = new JButton("Reset");
        jButtonObjectReset.addActionListener(this::onButtonClicked);
        jPanel.add(jButtonObjectReset, getGridBagConstraints(0, 11, 0, 0));

        jPanel.add(new Label(), getGridBagConstraints(0, 12, 0, 1));
    }

    private void onSliderChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == jSliderObjectMultiplier)
            scene.setTetrahedronMultiplier(((JSlider) changeEvent.getSource()).getValue());
        else if (changeEvent.getSource() == jSliderFov) {
            scene.setFov(((JSlider) changeEvent.getSource()).getValue());
            refreshUiScene();
        }
        else if (changeEvent.getSource() == jSlider_zShift)
            scene.setzShiftGlobal(((JSlider) changeEvent.getSource()).getValue());
        else if (changeEvent.getSource() == jSliderAngelShift)
            scene.setAngelShift(((JSlider) changeEvent.getSource()).getValue() / 10d);
    }

    private void onButtonClicked(ActionEvent actionEvent) {
        if (actionEvent.getSource() == jButtonObjectReset) {
            scene.resetObject();
            jSliderObjectMultiplier.setValue((int) scene.getCubeMultiplier());
        }

        if (actionEvent.getSource() == jButtonObjectDisableTransformation) {
            scene.setUpdateObjectRotationX(false);
            scene.setUpdateObjectRotationY(false);
            scene.setUpdateObjectRotationZ(false);
            scene.setUpdateObjectRotationW(false);
            scene.setUpdateObjectMoveX(false);
            scene.setUpdateObjectMoveY(false);
            scene.setUpdateObjectMoveZ(false);

            refreshUiObject();
        }
    }

    private void onCheckboxStateChanged(ActionEvent actionEvent) {
        if (actionEvent.getSource() == jCheckboxShowOrigin)
            scene.setShowOrigin(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckboxShowCounts)
            scene.setShowCounts(((JCheckBox) actionEvent.getSource()).isSelected());

        if (actionEvent.getSource() == jCheckboxShowObject)
            scene.setShowObject(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectRotationX)
            scene.setUpdateObjectRotationX(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectRotationY)
            scene.setUpdateObjectRotationY(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectRotationZ)
            scene.setUpdateObjectRotationZ(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectRotationW)
            scene.setUpdateObjectRotationW(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectMoveX)
            scene.setUpdateObjectMoveX(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectMoveY)
            scene.setUpdateObjectMoveY(((JCheckBox) actionEvent.getSource()).isSelected());
        if (actionEvent.getSource() == jCheckBoxUpdateObjectMoveZ)
            scene.setUpdateObjectMoveZ(((JCheckBox) actionEvent.getSource()).isSelected());
    }

    private static GridBagConstraints getGridBagConstraints(int x, int y, int wx, int wy) {
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        gridBagConstraints.gridx = x;
        gridBagConstraints.gridy = y;
        gridBagConstraints.weightx = wx;
        gridBagConstraints.weighty = wy;

        return gridBagConstraints;
    }

    private static JSlider getSlider(int max, int minorTicks, int majorTicks, int labels) {
        JSlider jSlider = new JSlider(0, max);
        jSlider.setOrientation(JSlider.HORIZONTAL);
        jSlider.setLabelTable(jSlider.createStandardLabels(labels));
        jSlider.setMajorTickSpacing(majorTicks);
        jSlider.setMinorTickSpacing(minorTicks);
        jSlider.setPaintLabels(true);
        jSlider.setPaintTicks(true);

        return jSlider;
    }
}
