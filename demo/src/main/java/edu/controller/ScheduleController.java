package edu.controller;

import edu.model.Schedule;
import edu.model.Bus;
import edu.service.ScheduleService;
import edu.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Controller
@RequestMapping("/schedules")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @Autowired
    private BusService busService;

    @GetMapping
    public String listSchedules(Model model) {
        model.addAttribute("schedules", scheduleService.findAll());
        return "scheduleList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("buses", busService.findAll());
        return "addSchedule";
    }

    @PostMapping("/add")
    public String addSchedule(@ModelAttribute Schedule schedule,
                              @RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = "https://res.cloudinary.com/demo/image/upload/sample.jpg";
            schedule.setImage(imageUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
        scheduleService.save(schedule);
        return "redirect:/schedules";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Schedule> scheduleOpt = Optional.ofNullable(scheduleService.findById(id));
        if (scheduleOpt.isPresent()) {
            model.addAttribute("schedule", scheduleOpt.get());
            return "editSchedule";
        }
        return "redirect:/schedules";
    }


    @PostMapping("/edit/{id}")
    public String updateSchedule(@PathVariable Long id,
                                 @ModelAttribute Schedule schedule,
                                 @RequestParam("imageFile") MultipartFile imageFile) throws IOException {
        scheduleService.updateSchedule(id, schedule, imageFile);
        return "redirect:/schedules";
    }

    @GetMapping("/delete/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteById(id);
        return "redirect:/schedules?deleted=true";
    }
}

