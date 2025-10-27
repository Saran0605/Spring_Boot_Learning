package demo.tutorial;

import demo.tutorial.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {
//auto intiation by spring
    @Autowired
    private TodoService todoService;

    //request body to create post method
    @PostMapping("/createTodo")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    //path variable for getting id
    //use try cache for better handling
    @GetMapping("/get/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable Long id){

        return new ResponseEntity<>(todoService.getTodoById(id), HttpStatus.OK);
    }


    @GetMapping("/getAll")
    ResponseEntity<List<Todo>> getAll(){
        return new ResponseEntity<>(todoService.getAllTodo(),HttpStatus.OK);
    }

    @PutMapping("/update")
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    void deleteTodo(@PathVariable Long id){
        todoService.deleteTodo(id);
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodoPaged(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllTodosPage(page,size), HttpStatus.OK);
    }
















//    // Request param method to get inout
//    //if multiple request param use @requestparan for all and use '&' in url to seperate
//    @GetMapping("/get1")
//    String getById(@RequestParam("todoId") int id){
//        return "ID :  " + id;
//    }
//
//
//
//    @PutMapping("/{id}")
//    String updateTodoById(@PathVariable int id){
//        return "Update endpoint";
//    }
//
//    @DeleteMapping("/{id}")
//    String deleteById(@PathVariable int id){
//        return "Delete endpoint";
//    }


}
