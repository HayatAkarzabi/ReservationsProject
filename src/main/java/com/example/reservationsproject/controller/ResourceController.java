package com.example.reservationsproject.controller;

import com.example.reservationsproject.entities.Resource;
import com.example.reservationsproject.services.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resources")
public class ResourceController {
    @Autowired
    private ResourceService resourceService;
    @GetMapping
    public List<Resource> getAllResources() {
        return resourceService.getAllResources();
    }
    @GetMapping("/{id}")
    public Resource getResourceById(@PathVariable Long id) {
        return resourceService.getResourceById(id);

    }
    @PostMapping
    public void addResource(@RequestBody Resource resource) {
        resourceService.createResource(resource);
    }
}
