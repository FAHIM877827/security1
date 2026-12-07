package com.example.security1.Controller;
import com.example.security1.Model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> list = new ArrayList<>(List.of(
            new Student(1,"Faa", 18),
            new Student(2,"Thaa", 20)
    ));

    @GetMapping("/student")
    public List<Student> student(){
        return list;
    }

    @GetMapping("/id")
    public String getId(HttpServletRequest request){
        return request.getSession().getId();
    }
    @GetMapping("/token")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("/add")
    public String add(@RequestBody Student student){
        list.add(student);
        return "success";
    }
}
