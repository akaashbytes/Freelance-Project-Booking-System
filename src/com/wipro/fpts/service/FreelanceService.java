package com.wipro.fpts.service;

import java.util.ArrayList;

import com.wipro.fpts.entity.*;
import com.wipro.fpts.util.*;

public class FreelanceService {

    private ArrayList<Client> clients;
    private ArrayList<Project> projects;
    private ArrayList<PaymentRecord> payments;
    

    public FreelanceService(ArrayList<Client> clients,
                            ArrayList<Project> projects,
                            ArrayList<PaymentRecord> payments) 
    {
        this.clients = clients;
        this.projects = projects;
        this.payments = payments;
    }

    public Client findClient(String clientId) throws ClientNotFoundException {
        for (Client c : clients) {
            if (c.getClientId().equals(clientId)) {
                return c;
            }
        }
        throw new ClientNotFoundException("Client not found");
    }

    public void createProject(Project p) throws ClientNotFoundException {
        findClient(p.getClientId());
        projects.add(p);
    }

    public Project findProject(String projectId)
            throws ProjectNotFoundException {
        for (Project p : projects) {
            if (p.getProjectId().equals(projectId)) {
                return p;
            }
        }
        throw new ProjectNotFoundException("Project not found");
    }

    public void recordPayment(String paymentId, String projectId,
                              double amount, String date)
            throws ProjectNotFoundException, InvalidPaymentException {

        Project project = findProject(projectId);

        if (amount <= 0) {
            throw new InvalidPaymentException("Invalid payment amount");
        }

        if (project.getAmountReceived() + amount > project.getBudget()) {
            throw new InvalidPaymentException("Payment exceeds budget");
        }

        project.addPayment(amount);
        payments.add(new PaymentRecord(paymentId, projectId, amount, date));
    }

    public void updateProjectStatus(String projectId, String newStatus)
            throws ProjectNotFoundException {
        Project project = findProject(projectId);
        project.setStatus(newStatus);
    }

    public String generateProjectSummary(String projectId) {
        try {
            Project p = findProject(projectId);
            Client c = findClient(p.getClientId());

            return "Client Name: " + c.getName() +
                   "\nProject Title: " + p.getTitle() +
                   "\nBudget: " + p.getBudget() +
                   "\nAmount Received: " + p.getAmountReceived() +
                   "\nOutstanding: " + (p.getBudget() - p.getAmountReceived()) +
                   "\nStatus: " + p.getStatus();

        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
