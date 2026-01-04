package com.docker.app.controller;

import com.docker.app.dto.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final List<String> users = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<String>> getUser(HttpServletResponse res){
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<ApiResponse> addUser(@RequestBody Map<String, String> request, HttpServletResponse res){

        if(request == null || request.isEmpty() || !request.containsKey("userId"))
            return ResponseEntity.badRequest().body(new ApiResponse(false, "userId is missing."));

        if (users.contains(request.get("userId")))
            return ResponseEntity.badRequest().body(new ApiResponse(false, "userId already exists."));

        users.add(request.get("userId"));
        return ResponseEntity.ok().body(new ApiResponse(true, "User added successfully."));
    }
}
