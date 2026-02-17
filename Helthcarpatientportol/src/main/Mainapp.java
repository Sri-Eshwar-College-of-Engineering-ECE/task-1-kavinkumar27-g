package main;

import java.util.Scanner;
import model.Patient;
import service.PatientService;

public class Mainapp {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Patient p = new Patient();

        System.out.println("===== ENTER PATIENT DETAILS =====");

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Blood Group: ");
        String bg = sc.nextLine();

        p.setId(id);
        p.setName(name);
        p.setAge(age);
        p.setBloodGroup(bg);

        PatientService service = new PatientService();

        service.registerPatient(p);

        sc.close();
    }
}
