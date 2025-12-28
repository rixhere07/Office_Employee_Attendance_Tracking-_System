package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog save(AttendanceLog attendanceLog);
    AttendanceLog findById(Long id);
    AttendanceLog update(Long id, AttendanceLog attendanceLog);
    List<AttendanceLog> findAll();
}