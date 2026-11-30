package com.example.Rental_management.Controller;

import com.example.Rental_management.Entity.Rental_score;
import com.example.Rental_management.Service.Rental_scoreService;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RestController
@RequestMapping("/Rental_score")
public class Rental_scoreController {
    @Autowired
    Rental_scoreService rental_scoreService;

    @PostMapping("/insert")
    public Rental_score insert(@RequestBody Rental_score rentalScore)
    {
        return rental_scoreService.insert(rentalScore);
    }

    @PostMapping("/insertmany")
    public List<Rental_score> insertmany(@RequestBody List<Rental_score> rentalScores)
    {
        return rental_scoreService.insertmany(rentalScores);
    }

    @GetMapping("/fetch")
    public List<Rental_score> fetch()
    {
        return rental_scoreService.fetch();
    }

    @GetMapping("/fetchall/{score_id}")
    public Rental_score fetchbyid(@PathVariable Integer score_id)
    {
        return rental_scoreService.fetchbyid(score_id);
    }

    @PutMapping("/update/{score_id}")
    public Rental_score update(
            @PathVariable Integer score_id,
            @RequestBody Rental_score rentalScore)
    {
        return rental_scoreService.update(score_id, rentalScore);
    }

    @DeleteMapping("/delete/{score_id}")
    public String delete(@PathVariable Integer score_id)
    {
        return rental_scoreService.delete(score_id);
    }

}
