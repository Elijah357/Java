package io;


import java.io.*;

public class IoDemo {
    private static String  name = "Transportation";
    public static void read () throws IOException, FileNotFoundException {
        //try {
            FileReader fileReader = new FileReader("C:\\Users\\DELL  USER\\Documents\\IO.pdf");
                System.out.println((char) fileReader.read());
                fileReader.close();
               // throw new RuntimeException();

        //} catch (FileNotFoundException e) {
           // throw new RuntimeException(e);
           // System.out.println("exception in read : " + e.toString());
       // }  catch (IOException e) {
       // System.out.println("exception in read : " + e.toString());
    }

    public static void write(){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter("C:\\Users\\DELL  USER\\Documents\\IO\\write.txt");
            fileWriter.write("IntelliJ IDE is awesome");
            int result = 5/0;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            try {
                //if (fileWriter != null)fileWriter.close();
                if (fileWriter != null) {
                    fileWriter.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("----finally block will execute with exception or no exception-----");
        }
    }

    public static void bufferWriting (){

        try ( FileWriter fileWriter = new FileWriter("C:\\Users\\DELL  USER\\Documents\\IO\\buffer.txt"); ){
            fileWriter.write("Yesterday is paper and today is newspaper");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void verify () {
        assert 3>2;
        System.out.println("Three is greater than two");
    }

    public static void fileManagement(){
        File file = new File("C:\\Users\\DELL  USER\\Documents\\IO\\phantom.txt");
        try {
            boolean isCreated = file.createNewFile();
            System.out.println("is created :" + isCreated);
        } catch (IOException e) {
            System.out.println(e.toString());
        }
    }
    public static void createDirectoryExample () {
            File directory = new File("C:\\Users\\DELL  USER\\Documents\\IO\\Elitedirectory");

            if (directory.mkdir()) {
                System.out.println("Directory created: " + directory.getName());
            } else {
                System.out.println("Failed to create directory or directory already exists.");
            }

    }
    public static void fileLengthExample () {
            File file = new File("C:\\Users\\DELL  USER\\Documents\\IO\\write.txt");

            if (file.exists()) {
                System.out.println("File size: " + file.length() + " bytes");
            } else {
                System.out.println("File does not exist.");
            }
    }

    public static void string () {
        String name = "mide";
        System.out.println(name.toUpperCase());
        System.out.println(name.concat("olamide").toUpperCase() + " BADDO ");
        System.out.println(name);

    }
    public static void substring () {
        String subtext = name.substring(5,9);
        System.out.println("Substring : " + subtext);
    }
    public static void Replace () {
        String replaced = name.replace("a","o");
        System.out.println("Replaced : " + replaced);
    }





    public static void main(String[] args) {
        //try {
            //IoDemo.read();
        //} catch (IOException e) {
           // throw new RuntimeException(e);
        //}
        //write();
        //bufferWriting();
        //verify();
        //fileManagement();
        //string();
        //createDirectoryExample();
        //fileLengthExample();
        //substring();
        //Replace();
    }
}
