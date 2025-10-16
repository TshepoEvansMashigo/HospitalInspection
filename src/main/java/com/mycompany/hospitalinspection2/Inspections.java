/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalinspection2;

import java.util.ArrayList;

/**
 *
 * @author 
 */
public class Inspections {
    
    private ArrayList<Hospital> hospitals = new ArrayList<Hospital>() ;
    protected boolean exceedsLimit = false;
    
    //Method used to add value to the hospital
    public void addHospital(Hospital hospital){
        if(hospitals.size()< 4){
            this.hospitals.add(hospital);
        }
        else{
            exceedsLimit = true;
        }
    }
    
     //Method used to add value to the hospital
    public Hospital getHospital(){
        return hospitals.get(hospitals.size()-1);
    }
}
