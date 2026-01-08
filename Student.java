import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Student {
    int id;
    String name;
    double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }


    static final String path = "students.csv";


    static ArrayList<Student> students = new ArrayList<>();



    static void loadAllData() throws FileNotFoundException{
        Scanner sc = new Scanner(new File(path));

        while(sc.hasNextLine()){

            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double gpa = sc.nextDouble();
            sc.nextLine();

            students.add(new Student(id, name, gpa));
        }
    }


    // static void loadAllData() throws FileNotFoundException{
    //     Scanner sc = new Scanner(new File(path));

    //     while(sc.hasNextLine()){
    //         String line = sc.nextLine();

    //         if(line.equals("")) continue;

    //         String[] studentData= line.split(";;;");

    //         int id = Integer.parseInt(studentData[0]);
    //         String name = studentData[1];
    //         double gpa = Double.parseDouble(studentData[2]);

    //         students.add(new Student(id, name, gpa));
    //     }
    // }



      static void loadAllDataAndWrite() throws IOException{
        Scanner sc = new Scanner(new File("students.csv"));
        FileWriter fw  = new FileWriter("output.csv");


        while(sc.hasNextLine()){
            String line = sc.nextLine();

            if(line.equals("")) continue;

            String[] studentData= line.split(";;;");

            int id = Integer.parseInt(studentData[0]);
            String name = studentData[1];
            double gpa = Double.parseDouble(studentData[2]);

            students.add(new Student(id, name, gpa));

            fw.append(id + ";;;" + name + ";;;" + gpa + "\n");
        }

        fw.flush();
    }


    static void saveStudents() throws IOException {
        FileWriter fw  = new FileWriter(path);

        for(Student s : students)
            fw.append(s.id + ";;;" + s.name + ";;;" + s.gpa +"\n");

        fw.flush();
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', gpa=" + gpa + "}";
    }

    public static void main(String[] args) throws IOException {
        loadAllDataAndWrite();
        System.out.println(students);


        // Student s = new Student(4, "Omar", 4);
    }

}
