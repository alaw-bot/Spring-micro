//user
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping(value = "api/v1")
public class UserController {

    @GetMapping("/getUser")
    public String getUser() {
        return "All users";
    }

    // @PostMapping("/postUser")
    // public String postUser() {
    // return "Post users";
    // }

}
