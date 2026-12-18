package com.kuliahin.kel6.controller;

import com.kuliahin.kel6.model.Mahasiswa;
import com.kuliahin.kel6.repository.MahasiswaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MahasiswaController {

    @Autowired
    private MahasiswaRepository repo;

    @GetMapping("/daftar")
    public String formDaftar(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());
        model.addAttribute("listMahasiswa", repo.findAll());
        return "daftar";
    }

    @PostMapping("/daftar")
    public String simpanMahasiswa(@ModelAttribute Mahasiswa mahasiswa) {
        repo.save(mahasiswa);
        return "redirect:/daftar";
    }
}
