package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.model.Plat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plats")
public class PlatController {

    @Autowired
    private PlatDao platDao;

    @GetMapping
    public List<Plat> getAll() {
        return platDao.findAll();
    }

    @GetMapping("/{id}")
    public Plat getById(@PathVariable long id) {
        return platDao.findById(id);
    }
}