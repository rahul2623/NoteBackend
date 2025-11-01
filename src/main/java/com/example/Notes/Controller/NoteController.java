package com.example.Notes.Controller;

import com.example.Notes.Entity.Notes;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class NoteController {
    List<Notes> mydb=new ArrayList<>();
    @GetMapping("/getnotes")
    List<Notes> getnotes(){
        return mydb;
    }
    @PostMapping("/addnotes")
    String addnotes(@RequestBody Notes myNote){
        myNote.setId(mydb.size()+1);
        mydb.add(myNote);
        return "Note is Added";
    }
    @Update()
    boolean  updatenotes(@RequestBody Notes myNote){
        for(Notes note:mydb){
            if(note.getId()==myNote.getId()){
                note.setTitle(myNote.getTitle());
                note.setContent(myNote.getContent());
                return true;
            }
        }
        return false;
    }
}
