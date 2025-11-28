# 🍕 Dominoz Pizza Delivery Simulation

A Java Core project simulating a basic delivery management system using JDBC to connect to a MySQL database. It applies key business rules to determine delivery feasibility and promotional eligibility.

## ✨ Core Features

1.  **Data Extraction:** Fetches Dish, Location, and Order data from a MySQL database using JDBC.
2.  **Delivery Feasibility Check:** Calculates all viable delivery locations for each dish based on a **30-minute total time constraint** (Time to Cook + Time to Travel $\le 30$).
3.  **Free Delivery Logic:** Identifies orders eligible for a promotion: **Total Cost > 200** AND **Distance < 10** (units).

---

## 🛠️ Setup and Prerequisites

### 1. Database Configuration
The project is configured to use the following MySQL settings. You must create the database and tables first.

* **Database URL:** `jdbc:mysql://localhost:3306/delievrymanagementdb`
* **Username:** `root`
* **Password:** `root`

### 2. Required SQL Schema

Create the following tables in your `delievrymanagementdb`:

```sql
CREATE TABLE dish (
    dishId INT PRIMARY KEY,
    dishName VARCHAR(100) NOT NULL,
    cost DOUBLE NOT NULL,
    timeToCook DOUBLE NOT NULL
);

CREATE TABLE location (
    locationCode INT PRIMARY KEY,
    locationDistance INT NOT NULL,
    locationTime DOUBLE NOT NULL
);

CREATE TABLE orders (
    orderId INT PRIMARY KEY,
    dishId INT,
    locationCode INT,
    totalCost DOUBLE NOT NULL
);