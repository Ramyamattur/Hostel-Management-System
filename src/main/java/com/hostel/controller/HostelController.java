package com.hostel.controller;

import com.hostel.dto.HostelStudentDTO;
import com.hostel.service.HostelService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/hostel-students")
public class HostelController {

    private final HostelService service;

    public HostelController(HostelService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<HostelStudentDTO> add(@Valid @RequestBody HostelStudentDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public List<HostelStudentDTO> display() { return service.getAll(); }

    @GetMapping("/{id}")
    public HostelStudentDTO getById(@PathVariable Integer id) { return service.getById(id); }

    @PutMapping("/{id}")
    public HostelStudentDTO update(@PathVariable Integer id, @Valid @RequestBody HostelStudentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }

    // ---- reports ----
    @GetMapping("/reports/pending-fees")
    public List<HostelStudentDTO> pending() { return service.pendingFees(); }

    @GetMapping("/reports/room")
    public List<HostelStudentDTO> room(@RequestParam String roomNo) { return service.byRoom(roomNo); }

    @GetMapping("/reports/admissions")
    public List<HostelStudentDTO> admissions(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return service.admissions(start, end);
    }
}
