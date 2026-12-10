package bsu.rfe.java.group9.lab4Berkovich;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

public class GraphicsDisplay extends JPanel {
    private Double[][] graphicsData;
    private boolean showAxis = true;
    private boolean showMarkers = true;
    private boolean showExtrema = true;
    private Font extremaFont = new Font("SansSerif", Font.PLAIN, 14);
    private double maxX, maxY;
    private double minX, minY;
    private double scale;
    private BasicStroke graphicsStroke;
    private BasicStroke axisStroke;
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

    public void setShowExtrema(boolean showExtrema) {
        this.showExtrema = showExtrema;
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

        double scaleX = getSize().getWidth()/(maxX-minX);
        double scaleY = getSize().getHeight()/(maxY-minY);

        scale = Math.min(scaleX, scaleY);

        if(scale == scaleX){
            double yIncrement = (getSize().getHeight() / scale - (maxY-minY)) / 2;
            maxY += yIncrement;
            minY -= yIncrement;
        }

        if(scale == scaleY){
            double xIncrement = (getSize().getWidth() / scale -  (maxX-minX)) / 2;
            maxX += xIncrement;
            minX -= xIncrement;

        }

        Graphics2D canvas = (Graphics2D) g;
        Stroke oldStroke = canvas.getStroke();
        Color oldColor = canvas.getColor();
        Paint oldPaint = canvas.getPaint();
        Font oldFont = canvas.getFont();

        if (showAxis) paintAxis(canvas);
        paintGraphics(canvas);
        if (showMarkers) paintMarkers(canvas);
        if (showAxis) paintAxis(canvas);
        paintGraphics(canvas);
        if (showMarkers) paintMarkers(canvas);
        if (showExtrema) paintExtrema(canvas);

        canvas.setFont(oldFont);
        canvas.setPaint(oldPaint);
        canvas.setColor(oldColor);
        canvas.setStroke(oldStroke);

    }

    protected void paintGraphics(Graphics2D canvas)
    {
        canvas.setStroke(graphicsStroke);
        canvas.setColor(Color.RED);
        GeneralPath graphics = new GeneralPath();
        for(int i = 0; i < graphicsData.length; i++){
            Point2D.Double point = xyToPoint(graphicsData[i][0], graphicsData[i][1]);
            if (i > 0) {
                graphics.lineTo(point.getX(), point.getY());
            } else {
                graphics.moveTo(point.getX(), point.getY());
            }
        }
        canvas.draw(graphics);
    }


    protected void paintMarkers(Graphics2D canvas) {
        canvas.setStroke(markerStroke);

        for (Double[] point : graphicsData) {
            // Выбор цвета в зависимости от условия варианта
            if (hasOnlyEvenDigitsInIntegerPart(point[1])) {
                canvas.setColor(Color.BLUE);
            } else {
                canvas.setColor(Color.RED);
            }

            Point2D.Double center = xyToPoint(point[0], point[1]);

            // Рисуем маркер размером 11x11 (отступ 5.5 от центра) в виде крестика '+'
            // (Если в твоей печатной методичке для В5 указан ромб или квадрат — скажи, заменю фигуру)
            GeneralPath marker = new GeneralPath();
            marker.moveTo(center.getX() - 5.5, center.getY());
            marker.lineTo(center.getX() + 5.5, center.getY());
            marker.moveTo(center.getX(), center.getY() - 5.5);
            marker.lineTo(center.getX(), center.getY() + 5.5);

            canvas.draw(marker);
        }
    }

    protected void paintAxis(Graphics2D canvas) {
        canvas.setStroke(axisStroke);
        canvas.setColor(Color.BLACK);
        canvas.setPaint(Color.BLACK);
        canvas.setFont(axisFont);

        FontRenderContext context = canvas.getFontRenderContext();

        if (minX <= 0.0 && maxX >= 0.0) {
            canvas.draw(new Line2D.Double(xyToPoint(0,maxY), xyToPoint(0, minY)));
            GeneralPath arrow = new GeneralPath();
            Point2D.Double lineEnd = xyToPoint(0, maxY);
            arrow.moveTo(lineEnd.getX(), lineEnd.getY());
            arrow.lineTo(arrow.getCurrentPoint().getX() + 5, arrow.getCurrentPoint().getY() + 20);
            arrow.lineTo(arrow.getCurrentPoint().getX() - 10, arrow.getCurrentPoint().getY());
            arrow.closePath();

            canvas.draw(arrow);
            canvas.fill(arrow);

            Rectangle2D bounds = axisFont.getStringBounds("y", context);
            Point2D.Double labelPos = xyToPoint(0, maxY);
            canvas.drawString("y",
                    (float) labelPos.getX() + 10,
                    (float) (labelPos.getY() - bounds.getY()));
        }

        if (minY <= 0.0 && maxY >= 0.0) {
            canvas.draw(new Line2D.Double(xyToPoint(minX, 0), xyToPoint(maxX, 0)));

            GeneralPath arrow = new GeneralPath();
            Point2D.Double lineEnd = xyToPoint(maxX, 0);
            arrow.moveTo(lineEnd.getX(), lineEnd.getY());
            arrow.lineTo(arrow.getCurrentPoint().getX() - 20, arrow.getCurrentPoint().getY() - 5);
            arrow.lineTo(arrow.getCurrentPoint().getX(), arrow.getCurrentPoint().getY() + 10);
            arrow.closePath();

            canvas.draw(arrow);
            canvas.fill(arrow);

            Rectangle2D bounds = axisFont.getStringBounds("x", context);
            Point2D.Double labelPos = xyToPoint(maxX, 0);
            canvas.drawString("x",
                    (float) (labelPos.getX() - bounds.getWidth() - 10),
                    (float) (labelPos.getY() + bounds.getY()));
        }
    }

    // Отображение точек локальных экстремумов и подписей их значений
    protected void paintExtrema(Graphics2D canvas) {
        if (graphicsData.length < 3) return;

        canvas.setStroke(new BasicStroke(2.0f));
        canvas.setFont(extremaFont);

        for (int i = 1; i < graphicsData.length - 1; i++) {
            double prevY = graphicsData[i - 1][1];
            double currY = graphicsData[i][1];
            double nextY = graphicsData[i + 1][1];

            boolean isLocalMax = (currY > prevY) && (currY > nextY);
            boolean isLocalMin = (currY < prevY) && (currY < nextY);

            if (isLocalMax || isLocalMin) {
                Point2D.Double center = xyToPoint(graphicsData[i][0], currY);

                // Рисуем выделенный кружок вокруг точки экстремума
                Ellipse2D.Double circle = new Ellipse2D.Double();
                circle.setFrameFromCenter(center, shiftPoint(center, 6, 6));
                canvas.setColor(new Color(0, 150, 0)); // Тёмно-зелёный
                canvas.draw(circle);

                // Формируем подпись значения функции в точке экстремума
                String label = String.format("y = %.2f", currY);

                // Для максимума подпись пишем чуть выше точки, для минимума — чуть ниже
                float textX = (float) center.getX() + 8;
                float textY = isLocalMax
                        ? (float) center.getY() + 18
                        : (float) center.getY() - 8;

                canvas.drawString(label, textX, textY);
            }
        }
    }

    // Преобразование декартовых координат в экранные координаты холста
    protected Point2D.Double xyToPoint(double x, double y) {
        double deltaX = x - minX;
        double deltaY = maxY - y;
        return new Point2D.Double(deltaX * scale, deltaY * scale);
    }

    // Проверка: в целой части значения функции используются только чётные цифры
    private boolean hasOnlyEvenDigitsInIntegerPart(double y) {
        long intPart = Math.abs((long) y);
        while (intPart > 0) {
            long digit = intPart % 10;
            if (digit % 2 != 0) {
                return false;
            }
            intPart /= 10;
        }
        return true;
    }

    // Смещение точки на заданное количество пикселей
    protected Point2D.Double shiftPoint(Point2D.Double src, double deltaX, double deltaY) {
        Point2D.Double dest = new Point2D.Double();
        dest.setLocation(src.getX() + deltaX, src.getY() + deltaY);
        return dest;
    }
}
