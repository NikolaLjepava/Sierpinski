import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.geom.Path2D;

import static java.lang.Math.*;

public class panel extends JFrame {
    private static final long serialVersionUID = 1L;
    //defining options logic
    public panel(boolean isSequential, int length, int recursiveNumber) {
        super("Sierpinski Triangle");

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setEnabled(true);
        scrollPane.setVisible(true);
        scrollPane.setBackground(Color.GREEN);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        add(scrollPane);
        PanelDrawer boardPanel = new PanelDrawer(isSequential, length, recursiveNumber, this);
        scrollPane.setViewportView(boardPanel);}}

class drawPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private boolean sequentialMode = true;
    private boolean fitView = true;
    private int length = 120;
    private int iterations = 5;
    private JFrame frame;
    //zoom button definition
    private JButton zoomInButton = new JButton("Zoom In");
    private JButton zoomOutButton = new JButton("Zoom Out");
    private double scale = 1.0;
    double width_dimension = (double) this.getWidth();
    double height_dimension = (double) this.getHeight();

    public drawPanel(boolean sequentialMode, int length, int iterations, JFrame frame){

    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(5000, 3000);
    }

    public void paintComponent(Graphics graphic) {
        super.paintComponent(graphic);
//defining pointers
        Point p1 = new Point(70.0 - length / 2.0, 70.0 + length * sin(PI / 3));
        Point p2 = new Point(70.0 + length / 2.0, 70.0 + length * sin(PI / 3));
        Point p3 = new Point(70.0, 70.0);

        Graphics2D g2d = (Graphics2D) graphic.create();

        g2d.translate(width / 2.0, height / 2.0);
        g2d.scale(scale, scale);
        g2d.translate(-width / 2.0, -height / 2.0);

        if (fitView == true && width < (p2.getX() + length * (iterations - 1) + 10.0)) {
            scale = frame.getWidth() / ((p2.getX() + (length + 20) * (iterations - 1)) * 1.0);
            fitView = false;
            //defining screen parameters
            g2d.translate(width / 2.0, height / 2.0);
            g2d.scale(scale, scale);
            g2d.translate(-width / 2.0, -height / 2.0);}

        Point temporary_p1 = new Point(p1.getX(), p1.getY());
        Point temporary_p2 = new Point(p2.getX(), p2.getY());
        Point temporary_p3 = new Point(p3.getX(), p3.getY());

        for (int i = 0; i < iterations; i++) {

            blackFiller(temporary_p1, temporary_p2, temporary_p3, g2d);
            temporary_p1.setX(temporary_p1.getX() + length + 10);
            temporary_p2.setX(temporary_p2.getX() + length + 10);
            temporary_p3.setX(temporary_p3.getX() + length + 10);}

        Triangle whiteTriangle = new Triangle(p1, p2, p3, g2d, iterations, length, sequentialMode);
        g2d.draw(whiteTriangle);}

    public void blackFiller(Point p1, Point p2, Point p3, Graphics2D g2d) {
        double[] arrayX = {p1.getX(), p2.getX(), p3.getX()};
        double[] arrayY = {p1.getY(), p2.getY(), p3.getY()};

        Path2D path = new Path2D.Double();
        path.moveTo(arrayX[0], arrayY[0]);
        for (int j = 1; j < arrayX.length; ++j)
            path.lineTo(arrayX[j], arrayY[j]);
        path.closePath();

        g2d.setStroke(new BasicStroke(0.0f));
        g2d.setColor(Color.BLACK);
        g2d.draw(path);
        g2d.setColor(Color.BLACK);
        g2d.fill(path);}}