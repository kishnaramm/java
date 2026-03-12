
package com.hospital.main;

import java.util.Scanner;
import com.hospital.patient.Patient;
import com.hospital.service.HospitalService;
import com.hospital.exception.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        try {

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            Patient p = new Patient(id, name, age, disease);

            service.addPatient(p);

            System.out.println("\nAll Patients:");
            service.displayPatients();

            System.out.print("\nEnter Patient ID to Search: ");
            int searchId = sc.nextInt();

            service.searchPatient(searchId);

        } catch (InvalidAgeException |
                 DuplicatePatientException |
                 PatientNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected Error: " + e);

        }

        sc.close();
    }
}
