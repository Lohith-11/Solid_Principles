package org.example.customannotation;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class WorkerService {

    @ExecutionTime
    public void doWork() {
        List<Integer> list=new ArrayList<>();
        for (int i=0;i<1000;i++){
            list.add(i);
        }
        System.out.println("Starts Working....");
    }

}