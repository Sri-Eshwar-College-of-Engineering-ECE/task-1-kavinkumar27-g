package service;

import dao.PatientDAO;
import model.Patient;

public class PatientService {

PatientDAO dao=new PatientDAO();

public void registerPatient(Patient p){

dao.addPatient(p);

}
}
