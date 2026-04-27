package com.bt.bai3.controller;

import com.bt.bai3.model.Todo;
import com.bt.bai3.service.TodoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/todo")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        if (session.getAttribute("ownerName") == null) {
            return "redirect:/todo/login-owner";
        }
        model.addAttribute("todos", todoService.getAll());
        return "list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        Todo todo = new Todo();
        todo.setPriority("Low");
        model.addAttribute("todo",todo);
        return "form";
    }

    @PostMapping("/create")
    public String createPost(@Valid @ModelAttribute("todo") Todo todo, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form";
        }
        todo.setStatus(true);
        todoService.add(todo);
        return "redirect:/todo/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Long id) {
        Todo ele = todoService.getById(id);
        if (ele == null) {
            return "redirect:/todo/list";
        }
        model.addAttribute("todo", ele);
        return "form";
    }

    @PostMapping("/edit")
    public String editPost(@Valid @ModelAttribute("todo") Todo todo, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form";
        }
        todoService.edit(todo);
        return "redirect:/todo/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        todoService.delete(id);
        return "redirect:/todo/list";
    }

    @GetMapping("/login-owner")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/set-owner")
    public String setOwner(@RequestParam("owner") String owner, jakarta.servlet.http.HttpSession session) {
        session.setAttribute("ownerName", owner);
        return "redirect:/todo/list";
    }
}
