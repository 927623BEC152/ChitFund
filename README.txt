# Chit Fund Management System

## Project Overview
The Chit Fund Management System is a Java-based console application that manages members participating in a chit fund. All members contribute an equal amount every month, and one member is selected as the winner each month to receive the total collected amount.

The system ensures that a member cannot win more than once and displays the monthly winner along with the remaining members.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner Class
- Collections Framework

## Features
- Create a chit fund with a unique Chit Fund ID.
- Add multiple members to the chit fund.
- Store member details using ArrayList.
- Select one winner per month.
- Prevent members from winning more than once.
- Display previous winners.
- Display members who are yet to win.

## Project Structure

```text
ChitFundManagement/
│
├── ChitFund.java
├── ChitFundMembers.java
├── ChitFundManager.java
├── Main.java
└── README.md
```

## Class Description

### 1. ChitFund
Maintains the overall chit fund information.

**Properties:**
- chitFundId
- totalMembers
- totalAmount
- monthlyAmount

### 2. ChitFundMembers
Stores individual member information.

**Properties:**
- membersId
- membersName
- monthlyAmount
- hasWon

### 3. ChitFundManager
Handles the chit fund operations.

**Methods:**
- selectWinner() – Selects a member who has not won previously.
- displayWinners() – Displays all selected winners.
- displayRemainingMembers() – Displays members who are yet to win.

### 4. Main
Acts as the entry point of the application. Accepts user input, creates objects, and invokes the required methods.

## Business Rules
1. All members must contribute an equal amount every month.
2. The total monthly collection is calculated based on the number of members and monthly contribution.
3. Only one winner is selected per month.
4. A member cannot win more than once.
5. The process continues until all members have won.

