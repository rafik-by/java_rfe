package bsu.rfe.java.group9.lab4Berkovich;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestDataGenerator {
    public static void main(String[] args) {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("sinus.bin"))) {
            for (double x = -6.0; x <= 6.0; x += 0.2) {
                out.writeDouble(x);
                out.writeDouble(4.0 * Math.sin(x)); // Функция y = 4 * sin(x)
            }
            System.out.println("Файл sinus.bin успешно создан!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}