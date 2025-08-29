package com.example.demo; // Your package name

public class SolutionRequest {
    private String finalQuery;

    // Default constructor
    public SolutionRequest() {}

    // Constructor
    public SolutionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    // Getter and Setter
    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
}