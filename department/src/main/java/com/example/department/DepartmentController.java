package com.example.department;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    List<Department> list = new ArrayList<>();

    // GET /departments
    @GetMapping
    public List<Department> getDepartments() {
        return list;
    }

    // POST /departments
    @PostMapping
    public String addDepartment(@RequestBody Department d) {
        list.add(d);
        return "Department added";
    }
 // PUT /departments/{id}
    @PutMapping("/{id}")
    public String updateDepartment(@PathVariable int id,
                                   @RequestBody Department d) {
        for (Department dept : list) {
            if (dept.getId() == id) {
                dept.setName(d.getName());
                return "Department updated";
            }
        }
        return "Department not found";
    }
 // DELETE /departments/{id}
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable int id) {
        Iterator<Department> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return "Department deleted";
            }
        }
        return "Department not found";
    }
}
