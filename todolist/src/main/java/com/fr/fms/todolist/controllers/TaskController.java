package com.fr.fms.todolist.controllers;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fr.fms.todolist.dtos.TaskDTO;
import com.fr.fms.todolist.models.Task;
import com.fr.fms.todolist.services.ITaskService;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {

    private final ITaskService taskService;

    public TaskController(ITaskService taskService) {
        this.taskService = taskService;
    }

    /*
     * Displaying all user tasks with pagination
     *
     * @RequestParam page
     *
     * @RequestParam keyword
     * 
     * @Return tasks view
     */
    @GetMapping("/index")
    public String displayAllTasks(Model model,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        Page<Task> tasks = taskService.searchTasks(keyword, page, 5);
        model.addAttribute("listTask", tasks);
        model.addAttribute("keyword", keyword);
        return "tasks";
    }

    /*
    * Display add page to add a new task in database

    * @Return add.html page
    */
    @GetMapping("/add")
    public String displayPageTask(Model model) {
        model.addAttribute("taskForm", new TaskDTO());
        return "add";
    }

    /*
    * The 'saveATask' method allows a task to be saved to the database. 
    * @ModelAttribute task to save
    *
    * @Return redirection to index.html
    */
    @PostMapping("/save")
    public String saveATask(@ModelAttribute("task") Task task) {
        taskService.saveATask(task);
        return "redirect:/index";
    }

    /*
    * DeleteATask method allows a task to be deleted into database
    * @RequestParam task's id 
    * @RequestParam retrieve the page number on which the selected task is located
    * @RequestParam retrieve keyword if exist
    * RedirectAttributes retains pagination and the search keyword after a task is deleted
    * 
    *  @Return Redirection to index page
    */
    @PostMapping("/delete")
    public String deleteATask(@RequestParam("id") Long id,
                              @RequestParam(name="page", defaultValue = "0") int page,
                              @RequestParam(name = "keyword", defaultValue = "") String keyword,
                              RedirectAttributes redirectAttributes) {
        taskService.deleteATask(id);
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        return "redirect:/index";
    }

    @GetMapping("/edit/{id}")
    public String editPageTask(@PathVariable Long id, Model model) {
        Task task = taskService.findTaskById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tâche introuvable"));
        model.addAttribute("taskForm", task);
        return "edit";
    }
}
