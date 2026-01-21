package com.wipro.fpts.entity;

public class PaymentRecord {
   private String paymentId;
   private String projectId;
   private double amount;
   private String date;
   
   public PaymentRecord(String paymentId,String projectId,double amount,String date) {
	   this.paymentId=paymentId;
	   this.projectId=projectId;
	   this.amount=amount;
	   this.date=date;
   }

public String getProjectId() {
	return projectId;
}

public void setProjectId(String projectId) {
	this.projectId = projectId;
}

public String getDate() {
	return date;
}

public void setDate(String date) {
	this.date = date;
}

public void setAmount(double amount) {
	this.amount = amount;
}

public double getAmount() {
	return amount;
}
  
}
