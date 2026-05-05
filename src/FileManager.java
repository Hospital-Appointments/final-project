
import java.util.*;
import java.io.*;

abstract class FileManager extends User {

    protected ArrayList<String[]> newline;

    private boolean openfile(String filepath) {
        try {

            BufferedReader read = new BufferedReader(new FileReader(filepath));
            newline = new ArrayList<>();
            String line;
            while ((line = read.readLine()) != null) {
                String[] row = line.split(",");
                newline.add(row);
            }
            read.close();
            return true;
        } catch (Exception r) {
            System.out.println("Erorr: " + r);
            return false;
        }
    }//خدنا كوبي من الفايل وخزناه فارراي لست اوف ارراي

    protected int search(String filepath, String data) {
        if (openfile(filepath)) {
            for (int i = 0; i < newline.size(); i++) {

                for (int j = 0; j < newline.get(i).length; j++) {

                    if (data.equals(newline.get(i)[j])) {

                        System.out.println("data " + newline.get(i)[j] + " was found in row: '" + i + "' column: '" + j + "'");
                        return i;
                    }
                }
            }
        }
        System.out.println("data not found");

        return -1;
    } //لو موجود بنرجع الاندكس بتاع الصف لو مش موجود بترجع -1

    protected void add(String filepath, Doctor d) {

        if (openfile(filepath)) {

            String[] row = new String[]{
                String.valueOf(d.id),
                d.name,
                d.username,
                String.valueOf(d.password),
                d.getSpecialization(),
                d.getDepartment(),
                String.valueOf(d.password),};
            newline.add(row);
            savefile(filepath, row);
        }

    }

    private void savefile(String filepath, String[] row) {

        try {
            BufferedWriter write = new BufferedWriter(new FileWriter(filepath, true));

            write.write(String.join(",", row));
            write.newLine();
            write.close();

        } catch (Exception r) {
            System.out.println("Erorr: " + r);
        }

    }

    protected void display(String filepath) {
        
        if(openfile(filepath)){
        
            for(int i = 0;i < newline.size(); i++){
            
                for(int j =0;j < newline.get(i).length;j++){
                
                    System.out.print(newline.get(i)[j]+",");
                }
                
                    System.out.println("\n");
            
            }
            
        }
        
    }

}
