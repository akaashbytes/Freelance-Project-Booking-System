package com.wipro.fpts.main;
import java.util.ArrayList;
import com.wipro.fpts.entity.*;
import com.wipro.fpts.service.FreelanceService;
import com.wipro.fpts.util.*;
public class Main {
public static void main(String[] args) {
ArrayList<Client> clients = new ArrayList<>();
clients.add(new Client("CL001", "Rahul Sharma", "rahul@gmail.com"));
ArrayList<Project> projects = new ArrayList<>();
ArrayList<PaymentRecord> payments = new ArrayList<>();
FreelanceService service = new FreelanceService(clients, projects, payments);
try {
// Create project
Project p1 = new Project("PR001", "CL001", "Website Redesign",
"Complete redesign of corporate website with CMS integration",80000, 0, "ONGOING");
service.createProject(p1);
// Record payments
service.recordPayment("PAY001", "PR001", 25000, "2025-08-10");
service.recordPayment("PAY002", "PR001", 35000, "2025-08-18");
// Update status
service.updateProjectStatus("PR001", "COMPLETED");
// Summary
System.out.println(service.generateProjectSummary("PR001"));
} catch (Exception e) {
System.out.println(e);
}
}
}
