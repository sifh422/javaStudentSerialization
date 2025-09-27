import java.io.*;

public class StudentSerializationDemo {
    public static void main(String[] args) {
        // Create a Student object
        Student student = new Student(167, "Anshul Sharma", 7.5);

        // File to store serialized object
        String filename = "student.ser";

        // --- Serialization ---
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(student); // Serialize object
            System.out.println("Serialization successful. Object saved to " + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }

        // --- Deserialization ---
        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            Student deserializedStudent = (Student) in.readObject(); // Deserialize
            System.out.println("Deserialization successful. Student data:");
            System.out.println(deserializedStudent);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
