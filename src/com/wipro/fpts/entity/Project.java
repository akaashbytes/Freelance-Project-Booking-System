package com.wipro.fpts.entity;

public class Project {
	private String projectId;
    private String clientId;
    private String title;
    private String description;
    private int budget;
    private int amountReceived;
    private String status;
    
    public Project( String projectId,String clientId,String title,String description,int budget ,int amountReceived,String status) {
    	this.projectId = projectId;
        this.clientId = clientId;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.amountReceived = amountReceived;
        this.status = status;
    	}

	public String getProjectId() {
		return projectId;
	}

	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getBudget() {
		return budget;
	}

	public void setBudget(int budget) {
		this.budget = budget;
	}

	public int getAmountReceived() {
		return amountReceived;
	}

	public void setAmountReceived(int amountReceived) {
		this.amountReceived = amountReceived;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public void addPayment(double amount) {
	    this.amountReceived += amount;
	}

	

	

}
