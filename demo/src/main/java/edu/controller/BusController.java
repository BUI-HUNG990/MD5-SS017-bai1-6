package edu.controller;

import edu.model.Bus;
import edu.model.TypeSeat;
import edu.model.Customer;
import edu.service.BusService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buses")
public class BusController {

    @Autowired
    private BusService busService;


    private boolean isAdmin(HttpSession session) {
        Customer loggedIn = (Customer) session.getAttribute("loggedInUser");
        return loggedIn != null && loggedIn.getRole().name().equals("ADMIN");
    }


    @GetMapping
    public String listBuses(Model model,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "5") int size,
                            HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        Page<Bus> busPage = busService.getAll(PageRequest.of(page, size));
        model.addAttribute("busPage", busPage);
        return "busList";
    }


    @GetMapping("/add")
    public String showAddForm(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        model.addAttribute("bus", new Bus());
        model.addAttribute("typeSeats", TypeSeat.values());
        return "addBus";
    }


    @PostMapping("/add")
    public String addBus(@ModelAttribute Bus bus, Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        if (bus.getLicensePlate() == null || bus.getLicensePlate().isBlank()
                || bus.getCapacity() == null || bus.getCapacity() <= 0) {
            model.addAttribute("error", "Dữ liệu không hợp lệ!");
            model.addAttribute("bus", bus);
            model.addAttribute("typeSeats", TypeSeat.values());
            return "addBus";
        }
        busService.save(bus);
        return "redirect:/buses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        return busService.findById(id)
                .map(bus -> {
                    model.addAttribute("bus", bus);
                    model.addAttribute("typeSeats", TypeSeat.values());
                    return "editBus";
                })
                .orElse("redirect:/buses");
    }

    @PostMapping("/edit/{id}")
    public String updateBus(@PathVariable Long id, @ModelAttribute Bus updatedBus,
                            Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        return busService.findById(id)
                .map(bus -> {
                    if (updatedBus.getLicensePlate() == null || updatedBus.getLicensePlate().isBlank()
                            || updatedBus.getCapacity() == null || updatedBus.getCapacity() <= 0) {
                        model.addAttribute("error", "Dữ liệu không hợp lệ!");
                        model.addAttribute("bus", updatedBus);
                        model.addAttribute("typeSeats", TypeSeat.values());
                        return "editBus";
                    }
                    bus.setLicensePlate(updatedBus.getLicensePlate());
                    bus.setCapacity(updatedBus.getCapacity());
                    bus.setTypeSeat(updatedBus.getTypeSeat());
                    busService.save(bus);
                    return "redirect:/buses";
                })
                .orElse("redirect:/buses");
    }

    @GetMapping("/delete/{id}")
    public String deleteBus(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        busService.deleteById(id);
        return "redirect:/buses";
    }

}

