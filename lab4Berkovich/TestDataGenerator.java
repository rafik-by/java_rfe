package bsu.rfe.java.group9.lab4Berkovich;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestDataGenerator {
    public static void main(String[] args) {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("parabola.bin"))) {
            for (double x = -5.0; x <= 5.0; x += 0.2) {
                out.writeDouble(x);
                out.writeDouble(x * x);
            }
            System.out.println("Файл parabola.bin успешно создан!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}