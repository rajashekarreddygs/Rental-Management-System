
package com.example.Rental_management.Service;

import com.example.Rental_management.Entity.Rental_score;
import com.example.Rental_management.Repository.Rental_scoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Rental_scoreService {

    @Autowired
    Rental_scoreRepository rental_scoreRepository;
    public Rental_score insert(Rental_score rentalScore)
    {
        return rental_scoreRepository.save(rentalScore);
    }

    public List<Rental_score> insertmany(List<Rental_score> rentalScores)
    {
        return rental_scoreRepository.saveAll(rentalScores);
    }

    public List<Rental_score> fetch()
    {
        return rental_scoreRepository.findAll();
    }


    public Rental_score fetchbyid(Integer score_id)
    {
        return rental_scoreRepository.findById(score_id)
                .orElseThrow(() -> new RuntimeException("Rental score not found"));
    }

    public Rental_score update(Integer score_id, Rental_score rentalScore)
    {
        Rental_score oldData = rental_scoreRepository.findById(score_id)
                .orElseThrow(() -> new RuntimeException("Rental score not found"));

        oldData.setOwner_rental_score(rentalScore.getOwner_rental_score());
        oldData.setRental_rental_score(rentalScore.getRental_rental_score());
        oldData.setOwner_trust_score(rentalScore.getOwner_trust_score());
        oldData.setRental_trust_score(rentalScore.getRental_trust_score());
        oldData.setLocal_date(rentalScore.getLocal_date());

        return rental_scoreRepository.save(oldData);
    }

    public String delete(Integer score_id)
    {
        Rental_score rentalScore = rental_scoreRepository.findById(score_id)
                .orElseThrow(() -> new RuntimeException("Rental score not found"));

        rental_scoreRepository.delete(rentalScore);

        return "Rental score deleted successfully";
    }
}
