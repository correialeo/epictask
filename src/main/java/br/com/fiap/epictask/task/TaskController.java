package br.com.fiap.epictask.task;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/task")
@AllArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public String index(Model model){
        var tasks = taskService.getAllTasks();
        System.out.println(tasks);
        model.addAttribute("tasks", tasks);
        return "index";
    }
}
