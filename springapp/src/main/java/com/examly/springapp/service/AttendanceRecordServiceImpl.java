package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceRecordServiceImpl implements AttendanceRecordService {
    @Autowired
    private AttendanceRecordRepository attendanceRecordRepository;

    @Override
    public AttendanceRecord save(AttendanceRecord attendanceRecord) {
        return attendanceRecordRepository.save(attendanceRecord);
    }

    @Override
    public AttendanceRecord findById(Long id) {
        return attendanceRecordRepository.findById(id).orElse(null);
    }

    @Override
    public AttendanceRecord update(Long id, AttendanceRecord attendanceRecord) {
        attendanceRecord.setId(id);
        return attendanceRecordRepository.save(attendanceRecord);
    }

    @Override
    public List<AttendanceRecord> findAll() {
        return attendanceRecordRepository.findAll();
    }
}