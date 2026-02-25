package org.example.customannotation;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class StartWork {

    private final WorkerService workerService;

    public StartWork(WorkerService workerService) {
        this.workerService = workerService;
    }

    @PostConstruct
    public void start(){
        workerService.doWork();

    }
}
