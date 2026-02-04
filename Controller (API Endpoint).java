package com.project.controller;

import com.project.model.Scheme;
import com.project.model.UserProfile;
import com.project.repository.UserProfileRepository;
import com.project.service.SchemeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SchemeController {

    private final SchemeService schemeService;
    private final UserProfileRepository userProfileRepository;

    public SchemeController(SchemeService schemeService,
                            UserProfileRepository userProfileRepository) {
        this.schemeService = schemeService;
        this.userProfileRepository = userProfileRepository;
    }

    @GetMapping("/schemes/suggest/{userId}")
    public List<Scheme> suggestSchemes(@PathVariable Long userId) {
        UserProfile user = userProfileRepository.findById(userId).orElseThrow();
        return schemeService.suggestSchemes(user);
    }
}
