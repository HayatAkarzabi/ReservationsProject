package com.example.reservationsproject.services;

import com.example.reservationsproject.entities.Resource;
import com.example.reservationsproject.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {
    @Autowired
    private ResourceRepository resourceRepository;
    public void createResource(Resource resource) {
        resourceRepository.save(resource);
    }
    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }
    public Resource getResourceById(Long id) {
       return resourceRepository.findById(id).orElseThrow(()-> new RuntimeException("Resource not found"));
    }
}
