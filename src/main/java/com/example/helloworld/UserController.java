package com.example.helloworld;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
// Unused imports to trigger static analysis warnings
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

@RestController
public class UserController {

    // Smell 1: Thread safety issue - mutable static state accessed by multiple threads without synchronization
    private static List<String> lst = new ArrayList<>();

    // Smell 2: Hardcoded secret/credential
    private static final String SECRET_TOKEN = "super-secret-admin-token-12345";

    // Smell 3: Dead/unused field
    private int unusedCounter = 0;

    // Smell 4: Cryptic method name and lack of HTTP method specification (defaults to GET, POST, etc. depending on Spring version, but typically binds to all)
    // Also lacks proper authorization handling - just checking secret token from header
    @RequestMapping("/api/users/add")
    public String doStuff(@RequestParam(value = "u", required = false) String u, @RequestHeader(value = "Authorization", required = false) String auth) {
        
        // Smell 5: Logging anti-pattern using System.out
        System.out.println("Adding user: " + u + " with auth token: " + auth);

        // Smell 6: Security: Hardcoded credential validation and potential NullPointer if auth is null
        if (!auth.equals(SECRET_TOKEN)) {
            System.out.println("Access denied!");
            return "Unauthorized";
        }

        // Smell 7: NullPointer Hazard - accessing u.trim() without null check
        if (u.trim().isEmpty()) {
            return "Empty user name not allowed";
        }

        lst.add(u);
        return "User added successfully";
    }

    // Smell 8: Inefficient operation - string concatenation in a loop
    @GetMapping("/api/users/export")
    public ResponseEntity<String> exportUsers() {
        String res = "";
        
        // Smell 9: Swallowing exceptions silently
        try {
            for (int i = 0; i < lst.size(); i++) {
                // Inefficient string concatenation in loop (O(N^2) time complexity)
                res += lst.get(i) + "\n";
            }
        } catch (Exception e) {
            // Swallowing exception
            e.printStackTrace();
        }

        return ResponseEntity.ok(res);
    }

    // Smell 10: Poor naming, unused local variables, and redundant logic
    @GetMapping("/api/users/find")
    public String find(@RequestParam(value = "q", required = false) String q) {
        int a = 10;
        int b = 20;
        int c = a + b; // Unused variable
        
        String result = null;
        for (String temp : lst) {
            // Null pointer vulnerability if q is null
            if (temp.toLowerCase().contains(q.toLowerCase())) {
                result = temp;
            }
        }

        // Returns null directly if not found (another potential NullPointerException for caller)
        return result;
    }
}
