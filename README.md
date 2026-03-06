# Gym Training Scheduler

Java backend-style project for managing gym training sessions.

## Overview

This project implements a simple training timetable system for a gym.  
It allows storing and retrieving training sessions organized by day of the week and time.

The system demonstrates the use of Java collections, object-oriented design, and clean project structure.

## Features

- Add new training sessions
- Retrieve training sessions for a specific day
- Retrieve training sessions for a specific day and time
- Count how many sessions each coach conducts
- Sort coaches by number of training sessions

## Project Structure

src/main/java/gym

enums  
- Age  
- DayOfWeek  

model  
- Coach  
- Group  
- TrainingSession  

service  
- Timetable  

## Technologies

- Java
- Java Collections Framework
- Object-Oriented Programming (OOP)
- Git / GitHub

## Example Data Structure

The timetable uses the following nested collection structure:

Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>>

This allows efficient access to training sessions by:

- day of the week
- time of day
- coach

## Example Usage

Example of adding a training session:

```java
Timetable timetable = new Timetable();

Coach coach = new Coach("John", "Smith");
Group group = new Group("Morning Fitness", Age.ADULT, 60);

TrainingSession session = new TrainingSession(
    DayOfWeek.MONDAY,
    new TimeOfDay(10, 0),
    coach,
    group
);

timetable.addNewTrainingSession(session);
