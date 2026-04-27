package com.bt.bai3.service;

import com.bt.bai3.model.Todo;
import com.bt.bai3.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAll(){
        return todoRepository.findAll();
    }

    public void add(Todo todo){
        todoRepository.save(todo);
    }

    public Todo getById(Long id){
        return todoRepository.findById(id);
    }

    public void edit(Todo todoElement){
        todoRepository.save(todoElement);
    }

    public void delete(Long id){
        Todo ele =  getById(id);
        todoRepository.delete(ele);
    }

}
