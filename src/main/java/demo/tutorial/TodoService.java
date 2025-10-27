package demo.tutorial;

import demo.tutorial.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    //Autowire
    //auto intitaiton by spring parent should be bean
    @Autowired
    private TodoRepository todoRepository;


    public Todo createTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("no Todo found"));
    }

    public Page<Todo> getAllTodosPage(int page,int size){
        Pageable pg = PageRequest.of(page,size);
        return todoRepository.findAll(pg);
    }

    public List<Todo> getAllTodo(){
        return todoRepository.findAll();
    }

    public Todo updateTodo(Todo todo){
        return  todoRepository.save(todo);
    }

    public void deleteTodo(Long id){
        Todo todo = getTodoById(id);
//        todoRepository.deleteById(id);
        todoRepository.delete(todo);
    }




}
