package com.shiva.collegePredictor.service;

import com.shiva.collegePredictor.model.CollegeModel;
import java.util.List;

public interface CollegeServiceInterface {

    CollegeModel getEligibleCollege(int rank, String gender, String category, String exam);
    List<String> getCategory(String exam);
    List<String> getGender(String exam);
}