package com.spring.lab.testing.controller;

import com.spring.lab.testing.dto.ScholarTranscriptResponse;
import com.spring.lab.testing.entity.Scholar;
import com.spring.lab.testing.exception.LedgerResourceNotFoundException;
import com.spring.lab.testing.service.AcademicLedgerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ledger")
public class AcademicLedgerRestController {

    private final AcademicLedgerService ledgerService;

    public AcademicLedgerRestController(AcademicLedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @GetMapping("/scholars")
    public List<ScholarTranscriptResponse> listScholars() {
        return ledgerService.getFullLedger();
    }

    @GetMapping("/scholars/{id}")
    public ScholarTranscriptResponse getScholarTranscript(@PathVariable("id") Integer id) {
        if (!ledgerService.scholarExists(id)) {
            throw new LedgerResourceNotFoundException("Scholar or score record not found for ID: " + id);
        }
        return ledgerService.getScholarTranscript(id);
    }

    @PostMapping("/scholars")
    public ResponseEntity<List<ScholarTranscriptResponse>> registerScholar(@RequestBody Scholar scholar) {
        ledgerService.registerScholar(scholar.getFirstName(), scholar.getLastName(), scholar.getEmail(), scholar.getCohortYear());
        return ResponseEntity.status(HttpStatus.CREATED).body(ledgerService.getFullLedger());
    }

    @DeleteMapping("/scholars/{id}")
    public List<ScholarTranscriptResponse> deleteScholar(@PathVariable("id") Integer id) {
        if (!ledgerService.scholarExists(id)) {
            throw new LedgerResourceNotFoundException("Scholar or score record not found for ID: " + id);
        }
        ledgerService.removeScholar(id);
        return ledgerService.getFullLedger();
    }

    @PostMapping("/scores")
    public ResponseEntity<ScholarTranscriptResponse> recordScore(@RequestParam("score") double score,
                                                                 @RequestParam("subject") String subject,
                                                                 @RequestParam("scholarId") Integer scholarId) {
        if (!ledgerService.scholarExists(scholarId)) {
            throw new LedgerResourceNotFoundException("Scholar or score record not found for ID: " + scholarId);
        }
        boolean recorded = ledgerService.recordScore(score, scholarId, subject);
        if (!recorded) {
            throw new LedgerResourceNotFoundException("Invalid subject or score boundary for scholar ID: " + scholarId);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ledgerService.getScholarTranscript(scholarId));
    }

    @DeleteMapping("/scores/{id}/{subject}")
    public ScholarTranscriptResponse deleteScore(@PathVariable("id") Integer id, @PathVariable("subject") String subject) {
        Integer scholarId = ledgerService.removeScore(id, subject);
        if (scholarId == 0) {
            throw new LedgerResourceNotFoundException("Score record not found for ID: " + id);
        }
        return ledgerService.getScholarTranscript(scholarId);
    }
}
