# Project README: Binary to H2 Database Persistence

This project implements a Java application designed to parse geometric data from binary files and persist it into an **H2 relational database**.

---

## 🛠 Project Components

The system bridges low-level binary data storage with SQL-based persistence using JDBC.

### 1. Database Schema

* **Table**: `circles`
* **Columns**:
* `x` (INT): X-coordinate
* `y` (INT): Y-coordinate
* `r` (INT): Red color component
* `g` (INT): Green color component
* `b` (INT): Blue color component



### 2. Data Processing Layer (`Dao.java`)

* **Binary Decoding**: Utilizes `PositionAndColor.decode(val)` to extract coordinate arrays and color codes from raw data.
* **Color Conversion**: Transforms byte values into standard `Color` objects via `PositionAndColor.byteToColor(res[2])`.
* **Batch Insertion**: Employs `PreparedStatement.addBatch()` and `executeBatch()` to efficiently write large datasets into the database in a single transaction.

### 3. Connection Management

* **JDBC Driver**: Configured for `com.h2database:h2:2.2.224`.
* **Resource Safety**: Implements **try-with-resources** blocks to ensure that database connections and statements are automatically closed, preventing memory leaks.

---

## 🚀 How to Use

### Setup & Configuration

1. **Dependency**: Add the H2 database implementation to your `build.gradle.kts` file and synchronize the project.
2. **Storage**: Create a root directory named `dbRes` to house the physical database files.
3. **H2 Console**:
* Configure a new Data Source from Path in IntelliJ pointing to your `dbRes` folder.
* Run the SQL command `CREATE TABLE circles (x INT, y INT, r INT, g INT, b INT);` to initialize the schema.



### Execution

1. **Database URL**: Copy the database URL from the H2 configuration window and paste it into the `DriverManager.getConnection()` call within your code.
2. **Run Program**: Execute the main method to read the binary data, decode it, and populate the H2 table.
3. **Verification**: Use the query console to verify that the `circles` table now contains the decoded records.
