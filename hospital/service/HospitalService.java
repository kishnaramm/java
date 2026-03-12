
package com.hospital.service;

import com.hospital.patient.Patient;
import com.hospital.exception.*;

import java.io.*;

public class HospitalService {

    private static final String FILE_NAME = "patients.txt";

    public void addPatient(Patient p)
            throws IOException, DuplicatePatientException, InvalidAgeException {

        if (p.getAge() < 0 || p.getAge() > 120) {
            throw new InvalidAgeException("Invalid Age Entered!");
        }

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            file.createNewFile();
        }

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {
            String data[] = line.split(",");
            int id = Integer.parseInt(data[0]);

            if (id == p.getPatientId()) {
                br.close();
                throw new DuplicatePatientException("Patient ID already exists!");
            }
        }
        br.close();

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));

        bw.write(p.getPatientId() + "," + p.getPatientName() + "," +
                p.getAge() + "," + p.getDisease());
        bw.newLine();

        bw.close();

        if (p.getAge() > 60 && p.getDisease().equalsIgnoreCase("Heart Problem")) {
            System.out.println("Priority Patient – Immediate Attention Required");
        }

        System.out.println("Patient Added Successfully");
    }

    public void displayPatients() throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            System.out.println("Patient ID: " + data[0]);
            System.out.println("Name: " + data[1]);
            System.out.println("Age: " + data[2]);
            System.out.println("Disease: " + data[3]);
            System.out.println("--------------------");
        }

        br.close();
    }

    public void searchPatient(int patientId)
            throws IOException, PatientNotFoundException {

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            if (Integer.parseInt(data[0]) == patientId) {

                System.out.println("Patient Found");
                System.out.println("ID: " + data[0]);
                System.out.println("Name: " + data[1]);
                System.out.println("Age: " + data[2]);
                System.out.println("Disease: " + data[3]);

                found = true;
                break;
            }
        }

        br.close();

        if (!found) {
            throw new PatientNotFoundException("Patient ID not found!");
        }
    }
}
