package com.mydaytodo.sfa.asset.repository;

import com.mydaytodo.sfa.asset.model.db.Schedule;

import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends CustomScheduleRepository<Schedule, String> {
    Schedule save(Schedule schedule);
    Optional<Schedule> findById(String id);
    List<Schedule> findAll();
    void delete(Schedule schedule);
}
