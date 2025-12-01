package main.fuggohidak;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class CSVParser {
    public static ArrayList<Fuggohid> parseCSV(String path) {
        ArrayList<Fuggohid> hidak = new ArrayList<>();

        try{
            Scanner scanner = new Scanner(new File(path));

            scanner.nextLine(); //skip header

            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("\t");

                int helyezes  = Integer.parseInt(parts[0]);
                String hid = parts[1];
                String hely = parts[2];
                String orszag = parts[3];
                int hossz =  Integer.parseInt(parts[4]);
                int ev = Integer.parseInt(parts[5]);

                Fuggohid hidObj = new Fuggohid(
                        helyezes,
                        hid,
                        hely,
                        orszag,
                        hossz,
                        ev
                );

                hidak.add(hidObj);
            }

            return hidak;
        }
        catch(Exception e){
            System.out.println("Hiba beolvasáskor");
            e.printStackTrace();
            return hidak;
        }
    }
}
