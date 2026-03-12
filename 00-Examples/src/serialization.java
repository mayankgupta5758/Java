
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student1 implements Serializable {
    int id;
    String name;

    Student1(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class serialization {
    public static void main(String[] args) throws Exception {

        try { 
        	Student1 s1 = new Student1(1, "Mayank");

            FileOutputStream fos = new FileOutputStream("student.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

//            oos.writeObject(s1);   // serialization

            oos.close();
            fos.close();

            System.out.println("Object Serialized");
        } catch (Exception e) {
        	System.out.println(e);
        }
        
//        FileInputStream fis = new FileInputStream("student.txt");
//        ObjectInputStream ois = new ObjectInputStream(fis);
//
//        Student s = (Student) ois.readObject();   // deserialization
//
//        System.out.println(s.id + " " + s.name);
//
//        ois.close();
//        fis.close();
    }
}