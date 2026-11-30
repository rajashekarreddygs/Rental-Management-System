package com.example.Rental_management.Service;

import com.example.Rental_management.Entity.Rental_Complaint;
import com.example.Rental_management.Repository.Rental_ComplaintRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Rental_ComplaintService {

    @Autowired
    Rental_ComplaintRepository rental_complaintRepository;

    // Insert one
    public Rental_Complaint insert(Rental_Complaint rentalComplaint)
    {
        return rental_complaintRepository.save(rentalComplaint);
    }

    // Insert many
    public List<Rental_Complaint> insertmany(List<Rental_Complaint> rentalComplaints)
    {
        return rental_complaintRepository.saveAll(rentalComplaints);
    }

    // Fetch all
    public List<Rental_Complaint> fetch()
    {
        return rental_complaintRepository.findAll();
    }

    // Fetch by ID
    public Rental_Complaint fetchbyid(Integer complaint_id)
    {
        return rental_complaintRepository.findById(complaint_id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));
    }

    // Update
    public Rental_Complaint update(Integer complaint_id, Rental_Complaint rentalComplaint)
    {
        Rental_Complaint oldData = rental_complaintRepository.findById(complaint_id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        oldData.setRental_id(rentalComplaint.getRental_id());
        oldData.setComplaining_user_id(rentalComplaint.getComplaining_user_id());
        oldData.setReported_user_id(rentalComplaint.getReported_user_id());
        oldData.setComplaint_type(rentalComplaint.getComplaint_type());
        oldData.setComplaint_description(rentalComplaint.getComplaint_description());
        oldData.setComplaint_status(rentalComplaint.getComplaint_status());

        return rental_complaintRepository.save(oldData);
    }

    // Delete
    public String delete(Integer complaint_id)
    {
        Rental_Complaint rentalComplaint = rental_complaintRepository.findById(complaint_id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        rental_complaintRepository.delete(rentalComplaint);

        return "Complaint deleted successfully";
    }
}
