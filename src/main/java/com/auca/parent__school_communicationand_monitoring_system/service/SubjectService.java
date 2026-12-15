package com.auca.parent__school_communicationand_monitoring_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.auca.parent__school_communicationand_monitoring_system.domain.Subject;
import com.auca.parent__school_communicationand_monitoring_system.repository.SubjectRepository;
import com.auca.parent__school_communicationand_monitoring_system.repository.TeacherRepository;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    public SubjectService(SubjectRepository subjectRepository, TeacherRepository teacherRepository) {
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
    }

    public String saveSubject(Subject subject) {
        if (subjectRepository.existsByNameIgnoreCase(subject.getName())) {
            return "Subject with that name already exists";
        }
        subjectRepository.save(subject);
        return "Subject saved successfully";
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Optional<Subject> getSubjectById(UUID id) {
        return subjectRepository.findById(id);
    }

    public String updateSubject(UUID id, Subject data) {
        Optional<Subject> existing = subjectRepository.findById(id);
        if (existing.isEmpty()) {
            return "The subject with that id does not exist";
        }
        Optional<Subject> sameName = subjectRepository.findByNameIgnoreCase(data.getName());
        if (sameName.isPresent() && !sameName.get().getId().equals(id)) {
            return "Subject with that name already exists";
        }
        Subject subject = existing.get();
        subject.setName(data.getName());
        subjectRepository.save(subject);
        return "Subject updated successfully";
    }

    public String deleteSubject(UUID id) {
        Optional<Subject> existing = subjectRepository.findById(id);
        if (existing.isEmpty()) {
            return "The subject with that id does not exist";
        }
        if (teacherRepository.existsBySubjectsContaining(existing.get())) {
            return "Cannot delete a subject assigned to a teacher";
        }
        subjectRepository.delete(existing.get());
        return "Subject deleted successfully";
    }

    public List<Subject> getUnusedSubjects() {
        return subjectRepository.findUnusedSubjects();
    }
}
