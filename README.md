# Assignment 1: Student Management System

This project is a simple Student Management System in Java. It shows basic OOP ideas: encapsulation in `Student`, composition with a `Student[]` array in `Course`, and static helper methods in `Main`.

## Classes

- `Student`: stores `name`, `id`, `major`, `gpa` and `credits` as private fields, checks values in setters and methods, and has `addCredits()`, `updateGPA()`, `isHonors()` and `toString()`.
- `Course`: holds course info and an array of students (`Student[]`), adds students by index with `addStudent()`, calculates average GPA with `courseAverageGPA()` and finds the student with the most credits with `highestCreditStudent()`.
- `Main`: creates 5 students, adds them to a course and calls `getTopStudent()`, `countHonors()` and `totalCredits()`.

## How to run

From the project folder:

```bash
javac src/*.java -d out
java -cp out Main
