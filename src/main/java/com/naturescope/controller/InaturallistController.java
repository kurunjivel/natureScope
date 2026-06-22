package com.naturescope.controller;

import com.naturescope.dto.external.inaturalist.InaturalistResponseDto;
import com.naturescope.service.external.InaturalistService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InaturallistController {

    private final InaturalistService service;

    public InaturallistController(InaturalistService service) {
        this.service = service;
    }

    @GetMapping("/api/test")
    public InaturalistResponseDto test() {
        return service.getObservations();
    }
    @PostMapping("/api/import")
    public String importData() {

        String imported =
                service.importObservations();

        return imported;
    }

}