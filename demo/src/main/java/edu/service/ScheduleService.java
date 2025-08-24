package edu.service;

import edu.model.Bus;
import edu.model.Schedule;
import edu.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public List<Schedule> findAll() {
        return scheduleRepository.findAll();
    }

    public Schedule save(Schedule schedule) {
        if (schedule.getBus() != null) {
            switch (schedule.getBus().getTypeSeat()) {
                case STANDARD -> schedule.setPrice(50000.0);
                case VIP -> schedule.setPrice(70000.0);
                case LUXURY -> schedule.setPrice(90000.0);
            }
            schedule.setAvailableSeat(schedule.getBus().getCapacity());
        }
        return scheduleRepository.save(schedule);
    }

    public Schedule findById(Long id) {
        return scheduleRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        scheduleRepository.deleteById(id);
    }

    public void updateSchedule(Long id, Schedule schedule, MultipartFile imageFile) {
    }
}
