package com.example.Rental_management.Controller;

import com.example.Rental_management.Entity.Rental_Complaint;
import com.example.Rental_management.Repository.Rental_ComplaintRepository;
import com.example.Rental_management.Service.Rental_ComplaintService;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
@RestController
@RequestMapping("/Rental_Complaint")
public class Rental_ComplaintController {

    @Autowired
    Rental_ComplaintService rental_complaintService;

    @PostMapping("/insert")
    public Rental_Complaint insert(@RequestBody Rental_Complaint rentalComplaint)
    {
        return rental_complaintService.insert(rentalComplaint);
    }

    @PostMapping("/insertmany")
    public List<Rental_Complaint> insertmany(@RequestBody List<Rental_Complaint> rentalComplaints)
    {
        return rental_complaintService.insertmany(rentalComplaints);
    }

    @GetMapping("/fetch")
    public List<Rental_Complaint> fetch()
    {
        return rental_complaintService.fetch();
    }

    @GetMapping("/fetchall/{complaint_id}")
    public Rental_Complaint fetchbyid(@PathVariable Integer complaint_id)
    {
        return rental_complaintService.fetchbyid(complaint_id);
    }

    @PutMapping("/update/{complaint_id}")
    public Rental_Complaint update(
            @PathVariable Integer complaint_id,
            @RequestBody Rental_Complaint rentalComplaint)
    {
        return rental_complaintService.update(complaint_id, rentalComplaint);
    }

    @DeleteMapping("/delete/{complaint_id}")
    public String delete(@PathVariable Integer complaint_id)
    {
        return rental_complaintService.delete(complaint_id);
    }
}
