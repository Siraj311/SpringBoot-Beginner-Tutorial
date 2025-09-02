package com.example.amigoscode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {
    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.getAllSoftwareEngineers(id);
    }

    @PostMapping
    public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }

    @PutMapping("{id}")
    public SoftwareEngineer updateSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        return softwareEngineerService.updateSoftwareEngineer(softwareEngineer);
    }

    @DeleteMapping("{id}")
    public void removeSoftwareEngineer(@PathVariable Integer id) {
        softwareEngineerService.removeSoftwareEngineer(id);
    }

}
