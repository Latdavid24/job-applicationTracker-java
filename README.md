# Job Application Tracker (Java)

## Overview
This is a layered Java console application that simulates a job application tracking system similar to an ATS (Applicant Tracking System).  
It evaluates candidates based on experience and resume status and returns outcomes such as Interview Ready, Under Review, or Rejected.

## Features
- Layered architecture (Model, Service, App)
- ATS-style candidate evaluation logic
- Company simulation using arrays (Google, Amazon, etc.)
- Clean method-based design
- Return-based status evaluation (not just print statements)

## Project Structure

src/
├── model/
│ └── Application.java
├── service/
│ └── ApplicationEvaluator.java
└── JobApplicationApp.java
## How It Works
1. The Application model stores job data (company, role, experience, resume status)
2. The ApplicationEvaluator service processes candidate logic
3. The main app loops through companies and prints evaluation results

## ATS Evaluation Logic
- Resume Missing → Rejected
- 0–1 Years Experience → Rejected
- 2–3 Years Experience → Under Review
- 4+ Years Experience → Interview Ready

## Technologies Used
- Java
- IntelliJ IDEA
- Object-Oriented Programming (OOP)
- Layered Architecture

## Future Improvements
- Add user input (Scanner)
- Connect to a database
- Add GUI interface
- AI-powered job matching
