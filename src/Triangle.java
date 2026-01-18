import java.awt.*;
import java.awt.geom.*; //For Path2D class.
import java.util.ArrayList;

//defining temporary points
public class Triangle extends Path2D.Double{

    private static final long serialVersionUID = 1L;
    ArrayList<Point> arrayList = new ArrayList<Point>();

    public Triangle(Point p1, Point p2, Point p3, Graphics2D g2d, int numberOfTimes, int length, boolean isSequential) {

        Point temporary_p1 = new Point(p1.getX(), p1.getY());
        Point temporary_p2 = new Point(p2.getX(), p2.getY());
        Point temporary_p3 = new Point(p3.getX(), p3.getY());

        for(int i=0; i<numberOfTimes; i++){

            recursivePointAdder(temporary_p1, temporary_p2, temporary_p3, g2d, i+1);

            temporary_p1.setX( temporary_p1.getX() + length+10 );
            temporary_p2.setX( temporary_p2.getX() + length+10 );
            temporary_p3.setX( temporary_p3.getX() + length+10 );
        }

        drawLine(arrayList, g2d, numberOfTimes, isSequential);

    }

    public void recursivePointAdder(Point p1, Point p2, Point p3, Graphics2D g2d, int recursiveCount) {
        if(recursiveCount == 0 )
            return;

        Point temporary_p1 = new Point();
        Point temporary_p2 = new Point();
        Point temporary_p3 = new Point();

        temporary_p1.setX( (p1.getX() + p2.getX())/2.0 ) ;
        temporary_p1.setY( (p1.getY() + p2.getY())/2.0 );

        temporary_p2.setX( (p2.getX() + p3.getX())/2.0 );
        temporary_p2.setY( (p2.getY() + p3.getY())/2.0 );

        temporary_p3.setX( (p1.getX() + p3.getX())/2.0 );
        temporary_p3.setY( (p1.getY() + p3.getY())/2.0 );

        arrayList.add(temporary_p1, temporary_p2, temporary_p3);

        recursivePointAdder(temporary_p3, temporary_p2, p3, g2d, recursiveCount-1);
        arrayList.add(temporary_p1, temporary_p2, temporary_p3);
        recursivePointAdder(temporary_p1, p2, temporary_p2, g2d, recursiveCount-1);
        arrayList.add(temporary_p1, temporary_p2, temporary_p3);
        recursivePointAdder(p1, temporary_p1, temporary_p3, g2d, recursiveCount-1);
        arrayList.add(temporary_p1, temporary_p2, temporary_p3);

        recursivePointAdder(p1, p2, p3, g2d, recursiveCount-1);
    }

    public double[] createArray(double point1, double point2, double point3){
        double[] array;
        array = new double[3];
        array[0] = point1;
        array[1] = point2;
        array[2] = point3;
        return array;
    }
    //drawing lines
    public void drawLine(ArrayList<Point> arrayList, Graphics2D g2d, int numberOfTimes, boolean isSequential){
        if(isSequential == true)
        {
            long timeVar = System.currentTimeMillis();
            for(int k=0; k<20-numberOfTimes; k++)
                for(int i=0; i<arrayList.size(); i++){
                    Point point1 = arrayList.get(i)[0];
                    Point point2 = arrayList.get(i)[1];
                    Point point3 = arrayList.get(i)[2];

                    double[] arrayX = createArray( point1.getX(), point2.getX(), point3.getX() );
                    double[] arrayY = createArray( point1.getY(), point2.getY(), point3.getY() );

                    Path2D path = new Path2D.Double();
                    path.moveTo(arrayX[0], arrayY[0]);
                    for(int j = 1; j<arrayX.length; ++j)
                        path.lineTo(arrayX[j], arrayY[j]);
                    path.closePath();

                    g2d.setStroke(new BasicStroke(0.0f));
                    g2d.setColor(Color.BLACK);
                    g2d.draw(path);
                    g2d.setColor(Color.WHITE);
                    g2d.fill(path);
                }

            long time_e = System.currentTimeMillis();
            System.out.println("Sequential Time: " + (time_e-timeVar) );
        }
        {
            long time2 = System.currentTimeMillis();
            parallelDrawLine(arrayList, 1000, g2d);

            long time3 = System.currentTimeMillis();
            System.out.println("Parallel Time: " + (time3-time2) );
        }
    }

    public void parallelDrawLine(ArrayList<Point> arrayList, int nThreads, Graphics2D g2d){
        int chunk = (int) Math.ceil(1.0 * arrayList.size() / nThreads);

        DrawRunnable[] tasks = new DrawRunnable[nThreads];
        Thread[] threads = new Thread[nThreads];

        for(int i=0; i<nThreads; i++){

            int maxForPuttingToRunnable = Math.min((i+1)*chunk, arrayList.size() );
            tasks[i] = new DrawRunnable(arrayList, i*chunk,  maxForPuttingToRunnable);
            threads[i] = new Thread( tasks[i] );
            threads[i].start();
        }
        //threadings

        try{
            for(int i=0; i<nThreads; i++)
                threads[i].join();
        }catch(InterruptedException e){
            e.printStackTrace();}

        for(int i=0; i<nThreads; i++){

            g2d.setStroke(new BasicStroke(0.0f));
            g2d.setColor(Color.BLACK);
            g2d.draw( tasks[i].getPath() );
            g2d.setColor(Color.WHITE);
            g2d.fill( tasks[i].getPath() );
        }

    }

}

class DrawRunnable implements Runnable{
    ArrayList<Point> arrayList;
    int min, max;
    Path2D path = new Path2D.Double();

    public DrawRunnable(ArrayList<Point> arrayList, int min, int max){
        this.arrayList = arrayList;
        this.min = min;
        this.max = max;}

    public Path2D getPath(){
        return path;
    }

    @Override
    public void run(){

        for(int i=min; i<max; i++){
            Point p1 = arrayList.get(i)[0];
            Point p2 = arrayList.get(i)[1];
            Point p3 = arrayList.get(i)[2];

            double[] arrayX = { p1.getX(), p2.getX(), p3.getX() };
            double[] arrayY = { p1.getY(), p2.getY(), p3.getY() };

            path.moveTo(arrayX[0], arrayY[0]);
            path.lineTo(arrayX[1], arrayY[1]);
            path.lineTo(arrayX[2], arrayY[2]);
            path.closePath();}}}