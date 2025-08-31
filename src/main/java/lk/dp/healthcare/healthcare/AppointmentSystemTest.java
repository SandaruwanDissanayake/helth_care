package lk.dp.healthcare.healthcare;

import lk.dp.healthcare.healthcare.appoinment.AppointmentController;
import lk.dp.healthcare.healthcare.appoinment.ConcreteSchedulerMediator;
import lk.dp.healthcare.healthcare.appoinment.SchedulerMediator;
import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.model.Patient;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentSystemTest {
    public static void main(String[] args) {
        // Create the Mediator
        SchedulerMediator mediator = new ConcreteSchedulerMediator();

        // Create Patients
//        Patient patient1 = new Patient("P001");
//        Patient patient2 = new Patient("P002");

        // Create Doctors
        Doctor doctor1 = new Doctor("D001");
        Doctor doctor2 = new Doctor("D002");

        // Create Controller (Colleague) and inject Mediator



        AppointmentController controller = new AppointmentController(mediator);

        System.out.println("----- Scheduling Appointments -----");

        // Schedule appointments

        controller.createAppointment("Sahan","Dr Saman", LocalDate.now(), LocalTime.now());

    }
}
