package mypack2;
import java.io.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class filecreate
{
    public static String filename;
    public static String currentMonth;
public void show()
    {
      
        try
        {
            LocalDate today = LocalDate.now();
            int year = today.getYear();

            currentMonth = today.getMonth()
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH)
                    .toUpperCase().trim();

            filename = "Expense_" + year + ".txt";

            File file = new File(filename);
            if(!file.exists())
                file.createNewFile();

            // check last written month
            String lastMonth = getLastMonth();

            if(!currentMonth.equals(lastMonth))
            {
                FileWriter fw = new FileWriter(file, true);
                fw.write("******" + currentMonth + "******\n");
                fw.close();
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    private String getLastMonth()
    {
        String last = "";

        try
        {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            while((line = br.readLine()) != null)
            {
                line = line.trim();

                if(line.startsWith("******"))
                {
                    last = line.replace("*","").trim();
                }
            }

            br.close();
        }
        catch(Exception e){}

        return last;
    }
}
