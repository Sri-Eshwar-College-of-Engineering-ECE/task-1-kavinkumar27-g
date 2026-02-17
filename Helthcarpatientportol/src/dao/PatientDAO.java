package dao;

import model.Patient;
import java.util.ArrayList;

public class PatientDAO {

ArrayList<Patient> list=new ArrayList<>();

public void addPatient(Patient p){

list.add(p);

System.out.println("Patient Added Successfully");

for(Patient pt:list){

System.out.println(
pt.getId()+" "+
pt.getName()+" "+
pt.getAge()+" "+
pt.getBloodGroup()
);

}
}
}
