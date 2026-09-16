package com.precisionautocare.record.service;

import com.precisionautocare.record.entity.ServiceRecord;
import com.precisionautocare.record.repository.ServiceRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;

    public ServiceRecordService(
            ServiceRecordRepository serviceRecordRepository) {

        this.serviceRecordRepository = serviceRecordRepository;
    }

    public ServiceRecord createRecord(ServiceRecord record) {
        return serviceRecordRepository.save(record);
    }

    public List<ServiceRecord> getAllRecords() {
        return serviceRecordRepository.findAll();
    }

    public ServiceRecord getRecordById(Long id) {
        return serviceRecordRepository.findById(id)
                .orElse(null);
    }

    public void deleteRecord(Long id) {
        serviceRecordRepository.deleteById(id);
    }
}