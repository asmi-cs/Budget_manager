import java.awt.*;
import java.awt.event.*;
import mypack.ExpenseManager;
import mypack2.filecreate;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.time.LocalDate;


class guis extends JFrame
{
  CardLayout cl;
  ExpenseManager obj1=new ExpenseManager();
  filecreate obj2=new filecreate();
  JPanel p5;
   //String file=filecreate.filename;
   boolean filecreated=false;
  int year;
  //String currentmonth;
    public static void main(String[] args)
    {
      
        new guis();
    }
   
    guis()
    {
      
       setTitle("Personal Expenses & Budget Management");

       cl=new CardLayout();
        JPanel mainpanel=new JPanel();
        mainpanel.setLayout(cl); 
        add(mainpanel);
       JMenuBar mb=new JMenuBar();
       JPanel p1=new JPanel();
       JPanel p=new JPanel();
       JPanel p2=new JPanel();
       mainpanel.add(p1,"card1");
       mainpanel.add(p,"card");
       mainpanel.add(p2,"card2");
  File loginFile = new File("loginpage.txt");

   if(loginFile.exists())
   {
       cl.show(mainpanel, "card");
   }
   else
   {
       cl.show(mainpanel, "card1");
   }

       
       //------------------------------------------------------------------------------------------------------
       // 1 card =login card
       // p1=new JPanel();
       p1.setLayout(null);
      ImageIcon icon1 = new ImageIcon("img.jpg"); // give your image path
     // System.out.println(icon1.getIconWidth());
      Image img1 = icon1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH); 
      ImageIcon scaledIcon = new ImageIcon(img1);

      JLabel imageLabel1 = new JLabel(scaledIcon);
      imageLabel1.setBounds(400,300,150,150); // position & size

      p1.add(imageLabel1);
       JLabel ls=new JLabel("*****WELCOME*****");
       ls.setBounds(120,20,200,30);
       p1.add(ls);
       JLabel l1=new JLabel("Username");
       l1.setBounds(100,100,100,30);
       JTextField text=new JTextField();
       text.setBounds(300,100,140,30);
       JLabel l2=new JLabel("Enter Password");
       l2.setBounds(100,180,150,30);
       JPasswordField psw=new JPasswordField();
       psw.setBounds(300,180,140,30);
      // psw.setEchoChar('*');
       JButton b1=new JButton("Login");
       b1.setBounds(170,250,80,30);
       b1.setBackground(Color.lightGray);
       setMenuBar(null);
 
       b1.addActionListener(new ActionListener()
       {
          public void actionPerformed(ActionEvent e)
          {
             setJMenuBar(mb);
          String password = new String(psw.getPassword());
          
          if(filecreate.filename == null)
{
    filecreate fc = new filecreate();
    fc.show();
}
         // Check empty password
         if(password.trim().isEmpty())
         {
            JOptionPane.showMessageDialog(null, "Password cannot be empty!");
            return;
         }
            //return; // stop here
      try
      {
            FileWriter fws=new FileWriter("loginpage.txt");
                                                     char[] pwd = psw.getPassword();
                                                     String s = new String(pwd);
                                                      fws.write(s);
                                                      fws.close();
                 // cl.show(mainpanel,"card2");
                 }
                 catch(Exception E)
                 {
                   System.out.println(E);
                 }
            
             cl.show(mainpanel,"card2");
           
              File files=new File(filecreate.filename);
            if(!files.exists())
            {
             obj2.show();
             filecreated =true;
            }
            
          
         
          }
       }); 
      
     p1.add(l1);
     p1.add(l2);
     p1.add(text);
     p1.add(psw);
     p1. add(b1);
     p1.setLayout(null); 
//card

     JLabel ls2=new JLabel("Enter Password");
     ls2.setBounds(100,180,150,30);     
     JPasswordField psws=new JPasswordField();
     psws.setBounds(250,180,120,30);
     JButton enter=new JButton("sign in");
     enter.setBounds(170,250,150,30);
     p.add(psws);
     p.add(enter);
     p.add(ls2);
   
     enter.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
   setJMenuBar(mb);
    try
    {
        if(!filecreated)
        {
         obj2.show();
         filecreated=true;
        }
         FileReader frs=new FileReader("loginpage.txt");
         BufferedReader br=new BufferedReader(frs);
         String spw=br.readLine();
         char[] pwds= psws.getPassword();
         String sp = new String(pwds);
         if(sp.equals(spw))
         {
           cl.show(mainpanel,"card2");
          }
          else
          {
          JOptionPane.showMessageDialog(null, "Password is wrong!");
          cl.show(mainpanel,"card");
          }
     }
     catch(Exception Es)
                 {
                   System.out.println(Es);
                 }
     
       }
 });
 
 
  p.setLayout(null);   
 //-------------------------------------------------------------------------------------------------------------
    //card3=user input 
    
   JPanel p3=new JPanel();
   JLabel l=new JLabel("--------------------------------------------------**"+"ENTER DATA"+"**-------------------------------------------------------");
   l.setBounds(0,10,600,40);
   
   JLabel l3=new JLabel("RENT");
   l3.setBounds(50,50,100,30);
   JTextField rentfield=new JTextField();
   rentfield.setBounds(100,50,100,30);
   
   JLabel l4=new JLabel("EMI");
   l4.setBounds(50,80,100,30);
   JTextField emifield=new  JTextField();
   emifield.setBounds(100,80,100,30);
   
      
   JLabel other=new JLabel("Others");
   other.setBounds(50,110,100,30);
   JTextField otherfield=new  JTextField();
   otherfield.setBounds(100,110,100,30);
   
   JLabel l5=new JLabel("EXPENSES");
   l5.setBounds(50,120,100,30);
   JTextField itemfield=new JTextField();
   itemfield.setBounds(120,120,100,30);
   
   JLabel l6=new JLabel("AMOUNT");
  l6.setBounds(50,150,100,30);
  JTextField amountfield=new  JTextField();
  amountfield.setBounds(120,150,100,30);   
  

  
  JLabel l8=new JLabel("INCOME");
  l8.setBounds(50,170,100,30);
  JTextField incomefield=new  JTextField();
  incomefield.setBounds(120,170,100,30);  
  
//to save fixed expenses
  
JButton save1=new JButton("SAVE");
save1.setBounds(150,300,90,30);
save1.setBackground(Color.WHITE);
save1.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
    try
    {
         double rent = rentfield.getText().isEmpty() ? 0.0:Double.parseDouble(rentfield.getText());
         double emi =  emifield.getText().isEmpty() ? 0.0:Double.parseDouble(emifield.getText());
         double others=otherfield. getText().isEmpty() ? 0.0:Double.parseDouble(otherfield.getText());
         obj1.addFixedExpenses(rent, emi,others);   
        FileWriter fw=new FileWriter(filecreate.filename,true);

    fw.write("rent:"+rent+"\n");
    fw.write("emi:"+emi+"\n");
     fw.write("others:"+others+"\n");
    fw.close();
    }
    catch(Exception E)
    {
       
       JOptionPane.showMessageDialog(null,"Please enter valid numbers !");
    }
   }
 });
 
// to save variable expenses

JButton save2=new JButton("SAVE");
save2.setBounds(150,300,90,30);
save2.setBackground(Color.WHITE);
save2.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
    try
    {
     String item= itemfield.getText().isEmpty() ? "NULL":itemfield.getText();
     if(item.matches("\\d+"))
     {
      JOptionPane.showMessageDialog(null," enter item names !");
     }
    double amount= amountfield.getText().isEmpty() ? 0.0:Double.parseDouble(amountfield.getText());

     FileWriter fw=new FileWriter(filecreate.filename,true);
    fw.write(item+":"+amount+"\n");
 
    obj1.addItems(item,amount); 
    fw.close();
    }
    catch(Exception E)
    {
       
       JOptionPane.showMessageDialog(null,"Please enter valid numbers !");
    }
   }
 });
 
 // to save income data
JButton save3=new JButton("SAVE");
save3.setBounds(150,300,90,30);
save3.setBackground(Color.WHITE);
save3.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
    try
    {
    /*  //String month=monthfield.getText();
    double income= incomefield.getText().isEmpty() ? 0.0:Double.parseDouble(incomefield.getText()); 
    FileWriter fw=new FileWriter(filecreate.filename,true);
   // fw.write(monthfield.getText());
    fw.write("income:"+income+"\n");
    fw.close(); */
    
    try {
    BufferedReader br = new BufferedReader(new FileReader(filecreate.filename));
    StringBuilder data = new StringBuilder();
    String line;

    // remove old income
    while ((line = br.readLine()) != null) {
        if (!line.startsWith("income:")) {
            data.append(line).append("\n");
        }
    }
    br.close();

    // overwrite file without old income
    FileWriter fw = new FileWriter(filecreate.filename, false);
    fw.write(data.toString());

    // write new income
    fw.write("income:" + incomefield.getText() + "\n");
    fw.close();

    JOptionPane.showMessageDialog(null, "Income saved successfully!");
} catch (Exception ex) {
    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
}
    }
    catch(Exception E)
    {
       System.out.println(E);
       JOptionPane.showMessageDialog(null,"Please enter valid numbers !");
    }
   }
 });
 
 
 
   JButton back=new JButton("BACK");
   back.setBounds(300,300,90,30);
   back.setBackground(Color.WHITE);
   back.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
      setJMenuBar(mb);
      cl.show(mainpanel,"card2");
   }
});
p3.add(otherfield);
p3.add(rentfield);
p3.add(emifield);
p3.add(other);
p3.add(l3);
p3.add(l4);
p3.add(l);
p3.add(save1);

p3.add(itemfield);
p3.add(amountfield);
p3.add(l5);
p3.add(l6);
p3.add(save2);

p3.add(incomefield);
p3.add(l8);
p3.add(save3);


p3.add(back);


p3.setLayout(null);
mainpanel.add(p3,"card3");
 //----------------------------------------------------------------------------------------------------
   // card 2 =menu card

   // JPanel p2=new JPanel();
   p2.setLayout(null);
     ImageIcon icon = new ImageIcon("budget.jpg"); // give your image path
      Image img = icon.getImage().getScaledInstance(600, 500, Image.SCALE_SMOOTH); 
      ImageIcon scaledIcons = new ImageIcon(img);

      JLabel imageLabel = new JLabel(scaledIcons);
      imageLabel.setBounds(0, 0, 600, 500); // position & size

      p2.add(imageLabel);
    
    JMenu m1=new JMenu("EXPENSES");
    JMenu m2=new JMenu("INCOME");
    JMenu m3=new JMenu("ANALYSIS");
    JMenu m4=new JMenu("CHECK");
    
    
    JMenuItem fix=new JMenuItem("Fixed Expenses");
    JMenuItem var=new JMenuItem("Variable Expenses");
    
    JMenuItem display=new JMenuItem(" EXpenses Data");
    JMenuItem balance=new JMenuItem("balance");
       JMenuItem graphItem=new JMenuItem("Expense Graph");
    
    JMenuItem income=new JMenuItem("montlyincome");

    //Expenses menu items 
    
    fix.addActionListener(new ActionListener()
   {
      public void actionPerformed(ActionEvent e)
      {
         setJMenuBar(null);
         p5.setVisible(false);
        
         itemfield.setVisible(false);
         amountfield.setVisible(false);
         l5.setVisible(false);
         l6.setVisible(false);
         save2.setVisible(false);
         save3.setVisible(false);
         incomefield.setVisible(false);
         l8.setVisible(false);
         
         
         otherfield.setVisible(true);
         rentfield.setVisible(true);
         emifield.setVisible(true);
         l3.setVisible(true);
         l4.setVisible(true);
         other.setVisible(true);
         save1.setVisible(true);

         
          cl.show(mainpanel,"card3");
      }
   });
    
    var.addActionListener(new ActionListener()
   {
       public void actionPerformed(ActionEvent e)
       {
          setJMenuBar(null);
          p5.setVisible(false);
          
          l3.setVisible(false);
          l4.setVisible(false);
          rentfield.setVisible(false);
          emifield.setVisible(false);
          save1.setVisible(false);
         incomefield.setVisible(false);     
         otherfield.setVisible(false);
           other.setVisible(false);
         l8.setVisible(false);
         save3.setVisible(false);
         
          
         itemfield.setVisible(true);
         amountfield.setVisible(true);
         l5.setVisible(true);
         l6.setVisible(true);
         save2.setVisible(true);
         
         cl.show(mainpanel,"card3");
       }
       
   });
   
   income.addActionListener(new ActionListener()
   {
   public void actionPerformed(ActionEvent e)
   {
          setJMenuBar(null);
          p5.setVisible(false);
          
          l3.setVisible(false);
          l4.setVisible(false);
          rentfield.setVisible(false);
          emifield.setVisible(false);
          save1.setVisible(false);
         itemfield.setVisible(false);
         amountfield.setVisible(false);
            otherfield.setVisible(false);
           other.setVisible(false);
         l5.setVisible(false);
         l6.setVisible(false);
         save2.setVisible(false);
         
         incomefield.setVisible(true);
         l8.setVisible(true);
         save3.setVisible(true);
         
         cl.show(mainpanel,"card3");
         }
   });
   
     
   //adding menuitems
    m1.add(fix);
    m1.add(var);
    m2.add(income);
    m4.add(balance);
    m3.add(display);
    m3.add(graphItem);
   //adding menus
   mb.add(m1);
   mb.add(m2);
   mb.add(m3);
   mb.add(m4);
   
   //  mainpanel.add(p2,"card2");
     p2.setLayout(null);
//------------------------------------------------------------------------------------------------------------------
   
    // card4 = analysis data of 1 year 
     
      p5=new JPanel();
      JLabel title2=new JLabel("**----**Monthly Wise Data Of Expenses**----**");
      title2.setBounds(30,5,350,30);
      p5.add(title2);
      JTextArea ta=new JTextArea();
      ta.setBounds(30, 40, 400, 400);  
      ta.setVisible(true); 
      p5.add(ta);
      ta.setLineWrap(true);
ta.setWrapStyleWord(true);

JScrollPane sp = new JScrollPane(ta);
sp.setBounds(30, 40, 400, 400);
sp.setVisible(true);
p5.add(sp);
      
     display.addActionListener(new ActionListener()
     {
      public void actionPerformed(ActionEvent e)
      {
           try
           {
           setJMenuBar(null);
           FileReader hr=new FileReader(filecreate.filename);
           BufferedReader br= new BufferedReader(hr);
           String line="";
           String data=" ";
            while((line=br.readLine()) != null)
            {
             data=data+line+"\n"; 				
            }
            br.close();
            cl.show(mainpanel,"card4");
            ta.setText(data);
         
           }
            catch(IOException E)
            {
            ta.setText("error in reading file");
            }
      }
   }); 
      
   JButton back1=new JButton("BACK");
   back1.setBounds(500,410,90,30);
   back1.setBackground(Color.WHITE);
   back1.addActionListener(new ActionListener()
  {
   public void actionPerformed(ActionEvent e)
   {
      setJMenuBar(mb);
      cl.show(mainpanel,"card2");
   }
  }); 

   p5.add(back1);
   p5.setLayout(null);
   mainpanel.add(p5,"card4");
   
   
//---------------------------------------------------------------------------------------------------

     //card5=balance card
     
     JPanel p6=new JPanel();
     //mainpanel.add(p6,"card5");
     JLabel title1=new JLabel("----------Balance amount of the month after Expenses-----------");
     title1.setBounds(30,30,400,30);
     p6.add(title1);
     JTextField tb=new JTextField();
     tb.setBounds(100,80,200,60);
     p6.add(tb);
     
   /* balance.addActionListener(new ActionListener()
{
    public void actionPerformed(ActionEvent e)
    {
        try {
            setJMenuBar(mb);

            double totalExpense = 0;
            double income = 0;

            BufferedReader br = new BufferedReader(new FileReader(filecreate.filename));
            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) continue;

                // NEW MONTH START
                if (line.startsWith("income:")) {
                    income = Double.parseDouble(line.split(":")[1]);

                    // reset expenses for new month
                    totalExpense = 0;
                }

                // EXPENSES
                else if (line.contains(":")) {
                    String value = line.split(":")[1];
                    totalExpense += Double.parseDouble(value);
                }
            }

            br.close();

            double balance = income - totalExpense;

            tb.setText("Balance: Rs. " + String.format("%.2f", balance));

            cl.show(mainpanel,"card5");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
}); */
     balance.addActionListener(new ActionListener()
{
    public void actionPerformed(ActionEvent e)
    {
        try {
            setJMenuBar(mb);

            double totalExpense = 0;
            double income = 0;

            BufferedReader br = new BufferedReader(new FileReader(filecreate.filename));
            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                // get income
                if (line.startsWith("income:")) {
                    income = Double.parseDouble(line.split(":")[1]);
                }
                // get expenses ONLY
                else if (line.contains(":") && !line.startsWith("income:")) {
                    String value = line.split(":")[1];
                    totalExpense += Double.parseDouble(value);
                }
            }

            br.close();

            double balance = income - totalExpense;

            tb.setText("Balance: Rs. " + String.format("%.2f", balance));

            cl.show(mainpanel,"card5");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
    });
   
     
     
    JButton back2=new JButton("BACK");
   back2.setBounds(500,400,90,30);
   back2.setBackground(Color.WHITE);
   back2.addActionListener(new ActionListener()
{
   public void actionPerformed(ActionEvent e)
   {
      setJMenuBar(mb);
      cl.show(mainpanel,"card2");
   }
}); 
      p6.add(back2);        
     mainpanel.add(p6,"card5");
     p6.setLayout(null);
     
//----------------------------------------------------------------------------------------------------

   graphItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
         if ((filecreate.filename) == null || (filecreate.filename).isEmpty()) {
             JOptionPane.showMessageDialog(null, "No data file exists!");
             return;
         }
         try {
             JFrame graphFrame = new JFrame("Expense Graph");
             graphFrame.setSize(600, 450);
             graphFrame.setLocationRelativeTo(null);

             GraphPanel panel = new GraphPanel(filecreate.filename);
             graphFrame.add(panel);

             graphFrame.setVisible(true);
         } catch (Exception ex) {
             JOptionPane.showMessageDialog(null, "Error displaying graph: " + ex.getMessage());
         }
      }
   });
   
   setBackground(Color.pink);
   setSize(600,500);
   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

   setVisible(true);
  
      }
      class GraphPanel extends JPanel {
    private double[] values;
    private String[] months;
    private static final String[] MONTH_NAMES = {"January", "February", "March", "April", "May", "June", 
                                                   "July", "August", "September", "October", "November", "December"};
     String filename;
    GraphPanel(String filename) {
    this .filename=filename;
        loadData(filename);
    }

 
   private void loadData(String filename) {
    values = new double[12];
    months = MONTH_NAMES;

    // Initialize all months to 0
    for (int i = 0; i < 12; i++) {
        values[i] = 0;
    }

    try {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        int currentMonthIndex = -1;

        while ((line = br.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) continue;

            //  Detect month header like ******MARCH******
            if (line.startsWith("******")) {
                String monthName = line.replace("*", "").trim().toUpperCase();

                for (int i = 0; i < MONTH_NAMES.length; i++) {
                    if (MONTH_NAMES[i].toUpperCase().equals(monthName)) {
                        currentMonthIndex = i;
                        break;
                    }
                }
            }

            // Add expenses to current month
            else if (currentMonthIndex != -1 &&
                    (line.toLowerCase().startsWith("rent:") ||
                     line.toLowerCase().startsWith("emi:") ||
                     line.toLowerCase().startsWith("others:") ||
                     (line.contains(":") && !line.toLowerCase().startsWith("income:")))) {

                String numStr = line.replaceAll("[^0-9.]", "");

                if (!numStr.isEmpty()) {
                    try {
                        values[currentMonthIndex] += Double.parseDouble(numStr);
                    } catch (Exception e) {}
                }
            }
        }

        br.close();

      } 
      catch (Exception e) 
      {
        e.printStackTrace();
    } 
}

   

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int leftMargin = 80;
        int rightMargin = 60;
        int topMargin = 80;
        int bottomMargin = 100;

        // Draw background
        g2d.setColor(new Color(240, 240, 245));
        g2d.fillRect(0, 0, width, height);

        // Find max value for scaling
        double maxValue = 0;
        for (double v : values) {
            if (v > maxValue) maxValue = v;
        }
        if (maxValue == 0) maxValue = 1;

        // Draw title
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Monthly Expense Graph", width / 2 - 140, 40);

        // Draw axes
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2.5f));
        g2d.drawLine(leftMargin, height - bottomMargin, width - rightMargin, height - bottomMargin); // X-axis
        g2d.drawLine(leftMargin, topMargin, leftMargin, height - bottomMargin); // Y-axis

        // Draw Y-axis grid lines and labels
        g2d.setFont(new Font("Arial", Font.PLAIN, 11));
        g2d.setColor(new Color(200, 200, 200));
        g2d.setStroke(new BasicStroke(1));
        
        int gridLines = 5;
        for (int i = 0; i <= gridLines; i++) {
            double value = (maxValue * i) / gridLines;
            int yPos = height - bottomMargin - (int)((value / maxValue) * (height - topMargin - bottomMargin + 20));
            
            // Grid line
            g2d.drawLine(leftMargin, yPos, width - rightMargin, yPos);
            
            // Y-axis label
            g2d.setColor(Color.BLACK);
            g2d.drawString(String.format("%.0f", value), leftMargin - 65, yPos + 5);
            g2d.setColor(new Color(200, 200, 200));
        }

        // Draw Y-axis label
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 13));
        g2d.rotate(-Math.PI / 2);
        g2d.drawString("Expense Amount (Rs.)", -(height / 2 + 50), 20);
        g2d.rotate(Math.PI / 2);

        // Calculate bar dimensions
        int graphWidth = width - leftMargin - rightMargin;
        int barWidth = graphWidth / 12 - 8; // 12 months with 8px gap between bars
        int spacing = graphWidth / 12;
        int graphHeight = height - topMargin - bottomMargin + 20;

        // Draw bars with gradient
        for (int i = 0; i < 12; i++) {
            int xPos = leftMargin + (i * spacing) + (spacing - barWidth) / 2;
            int barHeight = (int)((values[i] / maxValue) * graphHeight);
            int yPos = height - bottomMargin - barHeight;

            // Draw gradient bar
            drawGradientBar(g2d, xPos, yPos, barWidth, barHeight);

            // Draw bar border
            g2d.setColor(Color.DARK_GRAY);
            g2d.setStroke(new BasicStroke(1.5f));
            g2d.drawRect(xPos, yPos, barWidth, barHeight);

            // Draw expense value above bar
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 11));
            String valueText = String.format("%.0f", values[i]);
            g2d.drawString(valueText, xPos + (barWidth - g2d.getFontMetrics().stringWidth(valueText)) / 2, yPos - 8);

            // Draw month name below X-axis
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            String monthLabel = months[i].substring(0, 3); // Jan, Feb, Mar, etc.
            g2d.drawString(monthLabel, xPos + (barWidth - g2d.getFontMetrics().stringWidth(monthLabel)) / 2, 
                           height - bottomMargin + 25);
        }

        // Draw X-axis label
        g2d.setFont(new Font("Arial", Font.BOLD, 13));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Months (January to December)", width / 2 - 120, height - 15);
    }

    private void drawGradientBar(Graphics2D g2d, int x, int y, int width, int height) {
        // Blue gradient - from dark blue at bottom to light blue at top
        Color[] colors = new Color[10];
        for (int i = 0; i < 10; i++) {
            float ratio = i / 10.0f;
            colors[i] = new Color(
                (int)(25 + (100 * ratio)),  // Red channel
                (int)(100 + (155 * ratio)), // Green channel
                (int)(255 - (50 * ratio))   // Blue channel
            );
        }

        // Draw gradient segments
        int segmentHeight = Math.max(1, height / 10);
        for (int i = 0; i < 10; i++) {
            g2d.setColor(colors[i]);
            int segY = y + (i * segmentHeight);
            int segH = (i == 9) ? (height - i * segmentHeight) : segmentHeight;
            g2d.fillRect(x, segY, width, segH);
        }
    }
}



   


   

}
 


