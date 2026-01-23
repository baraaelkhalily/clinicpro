package persistence__database;

import java.util.ArrayList;
import java.util.List;

public class AppointmentRepository {

    private List<String> appointments = new ArrayList<>();

    public void save(String appointmentInfo) {
        appointments.add(appointmentInfo);
    }

    public List<String> findAll() {
        return appointments;
    }
}
