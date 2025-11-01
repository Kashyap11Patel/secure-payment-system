package com.sps.auth.controller;

import com.sps.auth.config.security.SpsUserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
@Validated
public class AboutController {

    @GetMapping("/about")
    public ResponseEntity<?> about(){
        return ResponseEntity.ok(((SpsUserPrincipal)SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser());
    }
}
