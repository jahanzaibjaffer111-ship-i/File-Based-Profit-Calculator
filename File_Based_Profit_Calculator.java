import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class File_Based_Profit_Calculator
{
    public static void main(String[] args)
    {
        try
        {
            int no=1;
            FileReader reader = new FileReader("C:\\Users\\Welcome\\Desktop\\sales.txt");
            FileWriter writer = new FileWriter("C:\\Users\\Welcome\\Desktop\\sales.final.txt");
            Scanner myfile = new Scanner (reader);
            while(myfile.hasNextLine())
            {
                String data = myfile.nextLine();
                String [] a=data.split("\t");
                if(no==1)
                {
                    System.out.println(data+"\t total profit");
                    writer.write(data+"\t total profit"+"\n");
                }
                if(no>1)
                {
                    int no1=Integer.parseInt(a[2]);
                    int no2=Integer.parseInt(a[3]);
                    int no3=no1*no2;
                    System.out.println(data+"\t"+no3);
                    writer.write(data+"\t"+no3+"\n");
                    System.out.println("File Writen succesfully in sales.file");
                }
                no++;
            }
            writer.close();
            myfile.close();
        }
        catch (Exception e)
        {
            System.out.println("error occured");
        }
    }
}