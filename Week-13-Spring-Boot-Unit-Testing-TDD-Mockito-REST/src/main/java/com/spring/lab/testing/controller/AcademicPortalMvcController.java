package com.spring.lab.testing.controller;

import com.spring.lab.testing.dto.ScholarTranscriptResponse;
import com.spring.lab.testing.service.AcademicLedgerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/portal")
public class AcademicPortalMvcController {

    private final AcademicLedgerService ledgerService;

    public AcademicPortalMvcController(AcademicLedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @GetMapping("/ledger")
    public String viewLedger(Model model) {
        List<ScholarTranscriptResponse> scholars = ledgerService.getFullLedger();
        model.addAttribute("scholars", scholars);
        return "ledger-index";
    }

    @PostMapping("/scholars")
    public String registerScholarFromPortal(@RequestParam("firstName") String firstName,
                                            @RequestParam("lastName") String lastName,
                                            @RequestParam("email") String email,
                                            @RequestParam(value = "cohortYear", defaultValue = "2026") int cohortYear,
                                            Model model) {
        ledgerService.registerScholar(firstName, lastName, email, cohortYear);
        model.addAttribute("scholars", ledgerService.getFullLedger());
        return "ledger-index";
    }

    @GetMapping("/scholars/{id}")
    public String viewScholarTranscript(@PathVariable("id") Integer id, Model model) {
        if (!ledgerService.scholarExists(id)) {
            return "ledger-error";
        }
        ScholarTranscriptResponse transcript = ledgerService.getScholarTranscript(id);
        model.addAttribute("scholar", transcript);
        return "scholar-transcript";
    }
}
