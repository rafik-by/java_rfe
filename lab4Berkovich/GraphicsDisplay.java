package bsu.rfe.java.group9.lab4Berkovich;

import javax.swing.*;
import java.awt.*;

public class GraphicsDisplay extends JPanel {
    private Double[][] graphicsData;
    private boolean showAxis = true;
    private boolean showMarkers = true;
    private double maxX, maxY;
    private double minX, minY;
    private double scale;
    private BasicStroke graphicsStroke
    private BasicStroke axisStroke
    private BasicStroke markerStroke;
    private Font axisFont;

    public GraphicsDisplay() {
        setBackground(Color.WHITE);

        graphicsStroke = new BasicStroke(2.0f,
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10.0f, null, 0.0f);

        axisStroke = new BasicStroke(2.0f, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_MITER, 10.0f, null, 0.0f);

        markerStroke = new BasicStroke(1.0f, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_MITER, 10.0f, null , 0.0f);

        axisFont = new Font("Times New Roman", Font.BOLD, 36);
    }

    public void showGraphics(Double[][] graphicsData) {
        this.graphicsData = graphicsData;
        repaint();
    }

    public void setShowMarkers(boolean showMarkers) {
        this.showMarkers = showMarkers;
        repaint();
    }

    public void setShowAxis(boolean showAxis) {
        this.showAxis = showAxis;
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (graphicsData == null || graphicsData.length == 0) return;

        minX = graphicsData[0][0];
        maxX = graphicsData[graphicsData.length-1][0];
        minY = graphicsData[0][1];
        maxY = minY;

        for(int i = 0; i < graphicsData.length; i++) {
            if (graphicsData[i][1] < minY){
                minY = graphicsData[i][1];
            }
            if (graphicsData[i][1] > maxY){
                maxY = graphicsData[i][1];
            }
        }

        double scaleX = (maxX-minX)/(maxX-minX);
        double scaleY = (maxY-minY)/(maxY-minY);


    }




}
