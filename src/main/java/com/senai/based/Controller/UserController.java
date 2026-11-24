package com.senai.based.Controller;

import com.senai.based.Entities.User;
import com.senai.based.repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/user")
public class UserController {

private  final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String criar(@RequestBody User user){
       repository.save(user);
        return "User salvo";
    }

    @GetMapping
    public List<User> buscar(){
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public String delete( @PathVariable Integer id){
        repository.deleteById(id);
        return "user deletado com sucesso";
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable Integer id ,  @RequestBody User s){
        User user = repository.getReferenceById(id);

        user.setName(s.getName());
        user.setAge(s.getAge());
        user.setCpf(s.getCpf());
        user.setEmail(s.getEmail());
        user.setPass(s.getPass());
    }

}

