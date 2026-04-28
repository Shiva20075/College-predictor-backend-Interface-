package com.shiva.collegePredictor.service;

import com.shiva.collegePredictor.model.CollegeModel;
import com.shiva.collegePredictor.repo.CollegeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CollegeServiceImplementation implements CollegeServiceInterface {

    @Autowired
    private CollegeRepo collegeRepo;

    @Override
    public CollegeModel getEligibleCollege(int rank, String gender, String category, String exam) {
        CollegeModel college =  collegeRepo.findEligibleCollege(rank,gender,category,exam);
        System.out.println("COlleege" + college);
        return college;
    }

    @Override
    public List<String> getCategory(String exam) {
        List<String> ListOfcategory = collegeRepo.findCategories(exam);
        return ListOfcategory;
    }

    @Override
    public List<String> getGender(String exam) {
        List<String> ListOfGenders = collegeRepo.getGender(exam);
        return ListOfGenders;
    }
}

