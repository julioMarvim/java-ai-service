package com.estudos.ai.controller;

import com.estudos.ai.dto.AtendimentoRequest;
import com.estudos.ai.dto.AtendimentoResponse;
import com.estudos.ai.service.WorkflowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/workflow")
public class WorkflowController {

    private final WorkflowService workflowService;

    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @PostMapping("/atender")
    public ResponseEntity<AtendimentoResponse> atender(@RequestBody AtendimentoRequest request) {
        AtendimentoResponse response = workflowService.processarAtendimento(request);
        return ResponseEntity.ok(response);
    }
}