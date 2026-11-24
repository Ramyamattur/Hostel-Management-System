package com.hostel.service;

import com.hostel.dto.HostelStudentDTO;
import com.hostel.entity.HostelStudent;
import com.hostel.exception.ResourceNotFoundException;
import com.hostel.repository.HostelRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class HostelServiceImpl implements HostelService {

    private final HostelRepository repo;
    private final BigDecimal totalFee;   // fixed yearly hostel fee, set in application.properties

    public HostelServiceImpl(HostelRepository repo, @Value("${hostel.total-fee:60000}") BigDecimal totalFee) {
        this.repo = repo;
        this.totalFee = totalFee;
    }

    @Override
    public HostelStudentDTO create(HostelStudentDTO dto) {
        HostelStudent s = new HostelStudent();
        apply(s, dto);
        return toDto(repo.save(s));
    }

    @Override @Transactional(readOnly = true)
    public List<HostelStudentDTO> getAll() { return repo.findAll().stream().map(this::toDto).toList(); }

    @Override @Transactional(readOnly = true)
    public HostelStudentDTO getById(Integer id) { return toDto(find(id)); }

    @Override
    public HostelStudentDTO update(Integer id, HostelStudentDTO dto) {
        HostelStudent s = find(id);
        apply(s, dto);
        return toDto(repo.save(s));
    }

    @Override
    public void delete(Integer id) { repo.delete(find(id)); }

    @Override @Transactional(readOnly = true)
    public List<HostelStudentDTO> pendingFees() {
        return repo.findByPendingFeesGreaterThan(BigDecimal.ZERO).stream().map(this::toDto).toList();
    }

    @Override @Transactional(readOnly = true)
    public List<HostelStudentDTO> byRoom(String roomNo) {
        return repo.findByRoomNumber(roomNo.trim().toUpperCase()).stream().map(this::toDto).toList();
    }

    @Override @Transactional(readOnly = true)
    public List<HostelStudentDTO> admissions(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) throw new IllegalArgumentException("Start date must not be after end date");
        return repo.findByAdmissionDateBetween(start, end).stream().map(this::toDto).toList();
    }

    // ---- business rules ----
    private void apply(HostelStudent s, HostelStudentDTO d) {
        if (d.feesPaid().compareTo(totalFee) > 0)
            throw new IllegalArgumentException("Fees paid cannot be more than the total hostel fee (" + totalFee + ")");
        s.setStudentName(d.studentName().trim());
        s.setRoomNumber(d.roomNumber().trim().toUpperCase());
        s.setAdmissionDate(d.admissionDate());
        s.setFeesPaid(d.feesPaid());
        s.setPendingFees(totalFee.subtract(d.feesPaid()));   // PendingFees = TotalFee - FeesPaid
    }

    private HostelStudent find(Integer id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    private HostelStudentDTO toDto(HostelStudent s) {
        return new HostelStudentDTO(s.getId(), s.getStudentName(), s.getRoomNumber(), s.getAdmissionDate(), s.getFeesPaid(), s.getPendingFees());
    }
}
