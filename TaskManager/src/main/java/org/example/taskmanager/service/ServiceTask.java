package org.example.taskmanager.service;

import org.example.taskmanager.model.Task;
import org.example.taskmanager.repository.RepositoryTask;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceTask {

    private final RepositoryTask repo;

    public ServiceTask(RepositoryTask repo) {
        this.repo = repo;
    }

    public List<Task> findALl() {
        return repo.findAll();
    }

    public Task findById(UUID id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("No existe entidad con el id: "+id));
    }

    public Task save(Task task) {
        return repo.save(task);
    }
}
