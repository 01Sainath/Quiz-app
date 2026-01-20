package com.app.QuizApp.Controllers;

import com.app.QuizApp.Dtos.TestData;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/testing")
public class TestingController {

    @GetMapping("/")
    public String testing(){
        return "Server up and running";
    }

    @GetMapping("/data")
    public TestData testData(){
        return new TestData();
    }
}
