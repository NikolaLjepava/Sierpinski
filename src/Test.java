import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Test extends JFrame{

    private static final long serialVersionUID = 1L;
    private JPanel mainPanel = new JPanel();

    //setting gui size and features
    private GridLayout gridLayout = new GridLayout(0, 1);
    private int widthSize  = 800;
    private int heightSize = 600;
    private int length = 120;
    private int recursiveNumber = 5;
    private boolean sequentialMode = true;
    private JButton setSizeButton = new JButton("Set width, height, len & num");
    private JTextField widthText = new JTextField("800",10);
    private JTextField heightText = new JTextField("600",10);
    private JTextField lengthText = new JTextField("120",10);
    private JTextField recursiveNumberText = new JTextField("5",10);
    private JRadioButton sequentialRadioButton = new JRadioButton("Sequential", true);
    private JRadioButton parallelRadioButton = new JRadioButton("Parallel", true);
    private ButtonGroup radioGroup = new ButtonGroup();
    private JButton showBoardButton = new JButton("Show the board");
    private JTextField text1 = new JTextField("Choose between sequential or parallel: ");
    private JTextField text2 = new JTextField("Enter board's width");
    private JTextField text3 = new JTextField("Enter board's height");
    private JTextField text4 = new JTextField("Enter initial line length");
    private JTextField text5 = new JTextField("Enter the value of number of recursive calls");

    public static void main(String args[]){
        Test app = new Test();
        app.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        app.setSize( 880, 600 );
        app.setLocationRelativeTo(null);
        app.setBackground(Color.GREEN);
        app.setVisible( true );}

    //error handlings
    public Test(){
        super("Sierpinski Triangle");

        setSizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                String prompt = "";
                try{
                    prompt = String.format("Size: %s x %s \n Length: %s \n Recursive Calls: %s",
                            widthText.getText(), heightText.getText(), lengthText.getText(), recursiveNumberText.getText() );
                    widthSize = Integer.parseInt(widthText.getText());
                    if (widthSize <= 1) {
                        prompt = "please enter a value that is bigger than one\n";
                        widthSize = 0;}

                    heightSize = Integer.parseInt(heightText.getText());
                    if (heightSize <= 1) {
                        prompt = "please enter a value that is bigger than one\n";
                        heightSize = 0;}
                    length = Integer.parseInt(lengthText.getText());
                    if(length < 1 || length > 500){
                        prompt = "please enter a value between 1 and 500\n";
                        widthSize = 0;}
                    recursiveNumber = Integer.parseInt(recursiveNumberText.getText());
                    if(recursiveNumber < 0 || recursiveNumber > 20){
                        prompt = "Error! Please enter recursive number properly between 0-20\n";
                        widthSize = 0;}
                    JOptionPane.showMessageDialog(null, prompt);}
                catch(NumberFormatException n){
                    prompt = "please enter a value that is bigger than one\n";
                    JOptionPane.showMessageDialog(null, prompt);}}});

        mainPanel.setLayout(gridLayout);

        text1.setEditable( false );
        text2.setEditable( false );
        text3.setEditable( false );
        text4.setEditable( false );
        text5.setEditable( false );

        mainPanel.add(text1);
        mainPanel.add(sequentialRadioButton);
        mainPanel.add(parallelRadioButton);

        radioGroup.add( sequentialRadioButton );
        radioGroup.add( parallelRadioButton );

        sequentialRadioButton.addItemListener( new ItemListener(){
            public void itemStateChanged( ItemEvent e ){
                if(e.getSource() == sequentialRadioButton)
                    sequentialMode = true;}});
        parallelRadioButton.addItemListener( new ItemListener(){
            public void itemStateChanged( ItemEvent e ){
                if(e.getSource() == parallelRadioButton)
                    sequentialMode = false;}});

        //creating interactive options
        JPanel radiobuttonpanel = new JPanel();
        BoxLayout radiobuttonpanellayout = new BoxLayout(radiobuttonpanel, BoxLayout.X_AXIS);
        radiobuttonpanel.setLayout(radiobuttonpanellayout);
        radiobuttonpanel.add(sequentialRadioButton); radiobuttonpanel.add(parallelRadioButton);
        mainPanel.add(radiobuttonpanel);
        mainPanel.add(text2);
        mainPanel.add(widthText);
        mainPanel.add(text3);
        mainPanel.add(heightText);
        mainPanel.add(text4);
        mainPanel.add(lengthText);
        mainPanel.add(text5);
        mainPanel.add(recursiveNumberText);
        mainPanel.add(setSizeButton);
        mainPanel.add(showBoardButton);

        showBoardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent act) {
                if (widthSize <= 1 || heightSize <= 1) {
                    JOptionPane.showMessageDialog(null, "please enter a value that is bigger than one\n");
                    return;}

                panel board = new panel(sequentialMode, length, recursiveNumber);

                board.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
                board.setSize( widthSize, heightSize );
                board.setLocationRelativeTo(null);
                board.setBackground(new Color(251, 195, 134));
                dispose();
                board.setVisible( true );}});

        add(mainPanel);}} 