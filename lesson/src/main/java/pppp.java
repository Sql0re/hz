package main.java;


import com.example.lesson.models.User;
import org.springframework.web.bind.annotation.*;

public class pppp {
   User user = new User(id 1L, username "skywhywallker", email "hzsdlogs@gmail.com")

   @PutMapping("/api/data/{id}");
   public User (@PathVariable long id, @RequestAttribute User user){
      user.setId(id);
      return user;
   }
   @PatchMapping ("/api/data/{id}")
   public User (@PathVariable long id, @RequestBody Password ){
      return "User with id: " + id + " chanced password" + password.getPassword();
   }
   @DeleteMapping ("/api/data/{id}")
   public User (@PathVariable long id, @RequestBody Password ){
      return "User with id: " + id ;
}
