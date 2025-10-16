/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalinspection2;

/**
 *
 * @author tshep
 */
public class Hospital {
   private String hospitalName;
   private String hospitalLocation;
   private String inspectionYears;
   
   public Hospital(){
   }
   
   public Hospital(String hospitalName,String hospitalLocation,String inspectionYears){
       this.hospitalName = hospitalName;
       this.hospitalLocation = hospitalLocation;
       this.inspectionYears = inspectionYears;
   }
   
   //Get and sets methods used to set class properties
   public void setHospitalName(String hospitalName){
    this.hospitalName = hospitalName;        
   }
   
   public String getHospitalName(){
       return hospitalName;
   }
   
   public void setHospitalLocation(String hospitalLocation){
    this.hospitalLocation = hospitalLocation;        
   }
   
   public String getHospitalLocation(){
       return hospitalLocation;
   }
   
   public void setHospitalInspectionYears(String years){
    this.inspectionYears = years;        
   }
   
   public String getHospitalInspectionYears(){
       return inspectionYears;
   }
}
