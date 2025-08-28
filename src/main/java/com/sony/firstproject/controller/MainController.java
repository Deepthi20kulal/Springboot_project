package com.sony.firstproject.controller;


import com.sony.firstproject.dao.StudentDAO;
import com.sony.firstproject.entity.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/c1")
public class MainController {
    @Autowired
    StudentDAO obj;
    @GetMapping("/msg")
    public ResponseEntity<String> f1(){
        try{
            return new ResponseEntity<String>("welcome to rest application",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        }
        //return "welcome to rest service";
    }
    @GetMapping("/msg1")
    public ResponseEntity<List<StudentEntity>> f2(){
        try{
            return new ResponseEntity<List<StudentEntity>>(obj.findAll(),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        }
        //return "welcome to rest service";
    }

}
