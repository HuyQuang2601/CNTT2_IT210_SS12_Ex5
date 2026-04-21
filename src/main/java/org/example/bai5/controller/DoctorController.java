package org.example.bai5.controller;

import org.example.bai5.model.Doctor;
import org.example.bai5.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DoctorController {
    private DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/doctors")
    public String viewList(Model model, @RequestParam(value = "search", required = false) String keyword) {
        List<Doctor> doctors = new ArrayList<>();
        if (keyword == null) {
            doctors = doctorService.findAll();
            model.addAttribute("doctors", doctors);
        } else {
            doctors = doctorService.findByKeyword(keyword);
            model.addAttribute("doctors", doctors);
        }
        return "doctors";
    }

    @GetMapping("/add-doctor")
    public String addDoctor(
            Model model,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (id == null) {
            model.addAttribute("doctor", new Doctor());
        } else {
            Doctor doctor = doctorService.findById(id);
            if (doctor == null) {
                return "redirect:/doctors";
            }
            model.addAttribute("doctor", doctor);
        }
        return "doctor-form";
    }

    @PostMapping("/add-doctor")
    public String addDoctor(
            @ModelAttribute("doctor") Doctor doctor,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (id == null) {
            doctorService.addDoctor(doctor);
        } else {
            doctorService.editDoctor(id, doctor);
        }
        return "redirect:/doctors";
    }

    @GetMapping("/doctor/{id}")
    public String viewDetailDoctor(@PathVariable Long id, Model model) {
        if (id == null) {
            return "redirect:/doctors";
        }

        Doctor doctor = doctorService.findById(id);
        if (doctor == null) {
            return "redirect:/doctors";
        }
        model.addAttribute("doctor", doctor);
        return "doctor-detail";
    }
}
