package com.mr360.inter;
import java.util.Scanner;
 class MainJobApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Mobile: ");
        long mob = sc.nextLong();
        sc.nextLine(); // consume newline

        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Enter Pincode (0 if not available): ");
        short pincode = sc.nextShort();

        System.out.println("Enter Qualification Code (0 if not available): ");
        int qual = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter Skill (leave blank if none): ");
        String skill = sc.nextLine();

        jobapplication app;
        if (pincode != 0 && qual != 0 && !skill.isEmpty()) {
            app = new jobapplication(name, mob, email, pincode, qual, skill);
        } else if (pincode == 0 && qual == 0 && skill.isEmpty()) {
            app = new jobapplication(name, mob, email);
        } else if (pincode != 0 && qual != 0 && skill.isEmpty()) {
            app = new jobapplication(name, mob, email, pincode, qual);
        } else if (pincode != 0 && skill != null && !skill.isEmpty() && qual == 0) {
            app = new jobapplication(name, mob, email, pincode, skill);
        } else {
            app = new jobapplication(name, mob, email, qual, skill);
        }

        app.display();
        sc.close();
    }
}
