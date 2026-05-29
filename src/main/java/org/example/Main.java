package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n1.Insert 2.View 3.Update 4.Delete 5.Report 6.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Id: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Dept: ");
                    String dept = sc.nextLine();
                    System.out.print("Salary: ");
                    int sal = sc.nextInt();

                    dao.insert(new Employee(id, name, dept, sal));
                    break;

                case 2:
                    dao.view();
                    break;

                case 3:
                    System.out.print("Id: ");
                    id = sc.nextLong();
                    System.out.print("New Salary: ");
                    sal = sc.nextInt();
                    dao.update(id, sal);
                    break;

                case 4:
                    System.out.print("Id: ");
                    id = sc.nextLong();
                    dao.delete(id);
                    break;

                case 5:
                    dao.reports();
                    break;

                case 6:
                    System.exit(1);
            }
        }
    }
}