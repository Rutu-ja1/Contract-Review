package com.rutuja.contract_review.controller;

import com.rutuja.contract_review.model.Contract;
import com.rutuja.contract_review.repository.ContractRepository;
import com.rutuja.contract_review.service.AIService;
import com.rutuja.contract_review.service.ClauseService;
import com.rutuja.contract_review.service.RiskService;
import com.rutuja.contract_review.util.TextExtractor;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*") // ✅ Allow React calls
@RestController
@RequestMapping("/contracts")
public class ContractController {

    private final ContractRepository repository;

    public ContractController(ContractRepository repository) {
        this.repository = repository;
    }

    // ✅ Upload + Analyze + Save
    @PostMapping("/upload")
    public Map<String, Object> uploadContract(@RequestParam("file") MultipartFile file) {

        // 1️⃣ Extract text
        String text = TextExtractor.extractText(file);

        // 2️⃣ Clause detection
        var clauses = ClauseService.detectClauses(text);

        // 3️⃣ Risk detection
        String risk = RiskService.detectRisk(text);

        // 4️⃣ Save to DB
        Contract contract = new Contract(
                file.getOriginalFilename(),
                text,
                risk);

        repository.save(contract);

        // 5️⃣ Response
        return Map.of(
                "message", "Contract uploaded & analyzed successfully",
                "detectedClauses", clauses,
                "riskLevel", risk);
    }

    // ✅ Get all contracts (History)
    @GetMapping
    public List<Contract> getAllContracts() {
        return repository.findAll();
    }

    // ✅ Get contract by ID
    @GetMapping("/{id}")
    public Contract getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // ✅ AI Analysis (Fallback safe)
    @PostMapping("/analyze-ai")
    public String analyzeWithAI(@RequestParam("file") MultipartFile file) {

        String text = TextExtractor.extractText(file);

        return AIService.analyzeContract(text);
    }
}
