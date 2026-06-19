import java.io.*;
import java.util.TreeSet;

public class MainCompany {
    public static void main(String[] args) {
        String home = System.getProperty("user.home");//strojem put na folder
        TreeSet<Employee> company = new TreeSet<>();

        String folderPath = home + File.separator + "company";//gde lezhit file
        String fileName = "employee.txt";
        
        readEmploeeysFromFile(company,folderPath,fileName);//otkuda chitat i kuda zapisowat
        printEmployeeSet(company);
        fillCompanySet(company);//chto to dobawit
        printEmployeeSet(company);
        saveCompanyToFile(company,folderPath,fileName);
    }

    private static void readEmploeeysFromFile(TreeSet<Employee> company,
                                              String folderPath,
                                              String fileName) {
        String filePath = folderPath + File.separator + fileName;//sozdali folderpath
        File fl = new File(filePath);
        if(!fl.exists())
        {
            System.out.println("file" + filePath + " not found");
            return;
        }
        try {
            FileReader fr = new FileReader(fl);
            BufferedReader br = new BufferedReader(fr);
            while(true) {
                String fromFile = br.readLine();//schitavaem strochku
                if(fromFile == null) {
                    br.close();
                    break;
                }
                //"Kristina Tomash# 1234# QA #2000"
                String [] ar = fromFile.split("_");
                //        0               1    2    3
                //ar->[Kristina Tomash][1234][QA][2000]
                String name = ar[0];
                int id = Integer.parseInt(ar[1]);
                String position = ar[2];
                double salary = Double.parseDouble(ar[3]);//parsiruem
                Employee emp = new Employee(name,id,position,salary);//stroem objekt employee
                company.add(emp);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void saveCompanyToFile(TreeSet<Employee> company,
                                          String folderPath,
                                          String fileName) {
        File folder = new File(folderPath);
        if(folder.exists()== false)
            folder.mkdirs();
        String filePath = folderPath + File.separator + fileName;
        File fl = new File(filePath);
        if(!fl.exists())// ili (fl.exists () ==false)
        {
            try {
                fl.createNewFile();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        //"Kristina Tomash# 1234# QA #2000"
        try {
            FileWriter fw = new FileWriter(fl);
            BufferedWriter bw = new BufferedWriter(fw);
            for(Employee e:company){
                String toFile = e.getName()
                        + "_" + e.getId()
                        + "_" +e.getPosition()
                        + "_" + e.getSalary();
                bw.write(toFile);
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
                System.out.println(e.getMessage());
        }
    }

    private static void printEmployeeSet(TreeSet<Employee> company) {
        for(Employee e: company){
            System.out.println(e);
        }
        System.out.println("***********************************");
    }

    private static void fillCompanySet(TreeSet<Employee> company) {
        InputStreamReader isr = new InputStreamReader(System.in);//"in" pozboljaet rabotat s console
        BufferedReader br = new BufferedReader(isr);//wraper delaet nad klasson , s pomochju strok
        while(true) {
            try {
                System.out.print("Enter name >>>>");
                String name = br.readLine();

                System.out.print("Enter id >>>>");
                String answer = br.readLine();

                int id = Integer.parseInt(answer);
                System.out.print("Enter position >>>>");
                String position = br.readLine();

                System.out.print("Enter salary >>>>");
                answer = br.readLine();
                double salary = Double.parseDouble(answer);

                Employee emp = new Employee(name, id, position, salary);
                company.add(emp);
                System.out.print("Another one? yes/no: ");
                answer = br.readLine();
                if(answer.equalsIgnoreCase("no"))
                {
                    br.close();
                    break;
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
/*
      HomeWork
   1.
   TreeSet<Book> bookStore
   Book
   -------
   title(String)
   author(string)
   pages(int)
   price(double)

   fillBooks set(bookStore)
   saveBooksToFile(bookStore, folderPath, fileName)
   readBooksFromFile(bookStore, folderPath, fileName)
   printBooksStore(bookStore)

   2.
   Advanced
   Project Supermarket
   2.1
   add methods in class Supermarket:
   public void readProductsFromFile(ArrayList<Product> stock, String folderPath, String fileName)

   public void saveProductsToFile(ArrayList<Product> stock, String folderPath, String fileName)

   public viod fillProducts()



 */