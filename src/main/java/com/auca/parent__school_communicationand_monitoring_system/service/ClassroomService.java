package com.auca.parent__school_communicationand_monitoring_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.auca.parent__school_communicationand_monitoring_system.domain.Classroom;
import com.auca.parent__school_communicationand_monitoring_system.repository.ClassroomRepository;
import com.auca.parent__school_communicationand_monitoring_system.repository.TeacherRepository;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final TeacherRepository teacherRepository;

    public ClassroomService(ClassroomRepository classroomRepository, TeacherRepository teacherRepository) {
        this.classroomRepository = classroomRepository;
        this.teacherRepository = teacherRepository;
    }

    public String saveClassroom(Classroom classroom) {
        if (classroomRepository.existsByRoomNumber(classroom.getRoomNumber())) {
            return "Classroom with that roomNumber already exists";
        }
        classroomRepository.save(classroom);
        return "Classroom saved successfully";
    }

    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    public Optional<Classroom> getClassroomById(UUID id) {
        return classroomRepository.findById(id);
    }

    public String updateClassroom(UUID id, Classroom data) {
        Optional<Classroom> existing = classroomRepository.findById(id);
        if (existing.isEmpty()) {
            return "The classroom with that id does not exist";
        }
        Optional<Classroom> sameNumber = classroomRepository.findByRoomNumber(data.getRoomNumber());
        if (sameNumber.isPresent() && !sameNumber.get().getId().equals(id)) {
            return "Classroom with that roomNumber already exists";
        }
        Classroom classroom = existing.get();
        classroom.setName(data.getName());
        classroom.setRoomNumber(data.getRoomNumber());
        classroomRepository.save(classroom);
        return "Classroom updated successfully";
    }

    public String deleteClassroom(UUID id) {
        Optional<Classroom> existing = classroomRepository.findById(id);
        if (existing.isEmpty()) {
            return "The classroom with that id does not exist";
        }
        if (teacherRepository.existsByClassroom(existing.get())) {
            return "Cannot delete a classroom occupied by a teacher";
        }
        classroomRepository.delete(existing.get());
        return "Classroom deleted successfully";
    }

    public List<Classroom> getFreeClassrooms() {
        return classroomRepository.findFreeClassrooms();
    }
}
