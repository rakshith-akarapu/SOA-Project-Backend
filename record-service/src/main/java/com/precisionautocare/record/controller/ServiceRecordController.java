package com.precisionautocare.record.controller;

import com.precisionautocare.record.entity.ServiceRecord;
import com.precisionautocare.record.service.ServiceRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class ServiceRecordController {

    private final ServiceRecordService serviceRecordService;

    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @PostMapping
    public ResponseEntity<ServiceRecord> createRecord(@RequestBody ServiceRecord record) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(serviceRecordService.createRecord(record));
    }

    @GetMapping
    public ResponseEntity<List<ServiceRecord>> getAllRecords() {
        return ResponseEntity.ok(serviceRecordService.getAllRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRecord> getRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceRecordService.getRecordById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        serviceRecordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }
}
