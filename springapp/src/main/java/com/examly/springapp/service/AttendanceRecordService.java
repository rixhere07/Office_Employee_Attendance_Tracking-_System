package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceRecord;
import java.util.List;

public interface AttendanceRecordService {
    AttendanceRecord save(AttendanceRecord attendanceRecord);
    AttendanceRecord findById(Long id);
    AttendanceRecord update(Long id, AttendanceRecord attendanceRecord);
    List<AttendanceRecord> findAll();
}