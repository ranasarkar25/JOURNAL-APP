package net.rana.journalapp.controller;

import net.rana.journalapp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    private Map<Long, JournalEntry> JournalEntries = new HashMap();

    @GetMapping()
    public List<JournalEntry> getAll()
    {
       return new ArrayList<>(JournalEntries.values());
    }

    @PostMapping
    public  boolean createEntry(@RequestBody JournalEntry myEntry )
    {
        JournalEntries.put(myEntry.getId(),myEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry getJoutrnalEntryById(@PathVariable long myId){
        return JournalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry deleteJoutrnalEntryById(@PathVariable long myId){
        return JournalEntries.remove(myId);
    }

    @PutMapping("id/{id}")
    public JournalEntry updateJoutrnalEntryById(@PathVariable long id,@RequestBody JournalEntry myEntry){
        return JournalEntries.put(id,myEntry);
    }
}
