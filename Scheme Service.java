package com.project.service;

import com.project.model.Scheme;
import com.project.model.UserProfile;
import com.project.repository.SchemeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SchemeService {

    private final SchemeRepository schemeRepository;

    public SchemeService(SchemeRepository schemeRepository) {
        this.schemeRepository = schemeRepository;
    }

    public List<Scheme> suggestSchemes(UserProfile user) {
        List<Scheme> schemes = schemeRepository.findAll();
        List<Scheme> suggested = new ArrayList<>();

        for (Scheme scheme : schemes) {
            if (user.getAge() >= scheme.getMinAge()
                    && user.getAge() <= scheme.getMaxAge()
                    && user.getIncome() <= scheme.getMaxIncome()
                    && user.getCategory().equalsIgnoreCase(scheme.getCategory())
                    && user.getOccupation().equalsIgnoreCase(scheme.getOccupation())) {

                suggested.add(scheme);
            }
        }
        return suggested;
    }
}
