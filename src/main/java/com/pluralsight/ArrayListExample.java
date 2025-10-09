package com.pluralsight;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> studentNames = new ArrayList<>();
        studentNames.add("Catrina");
        studentNames.add("Nam Kiet");
        studentNames.add("Fatinur");
        studentNames.add("Mario");
        System.out.println(studentNames);

        studentNames.remove(2);

        for (String studentName: studentNames) {
            System.out.println(studentName);
        }

    }
}
