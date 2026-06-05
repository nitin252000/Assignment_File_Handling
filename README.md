Technical Assignment

Question 1
Objective

Read a text file containing visa applicants and generate a CSV file containing only valid applicants categorized as Kid or Adult.

Business Rules
Invalid email addresses are rejected.
Applicants not residing in India are rejected.
Applicants with missing addresses are rejected.
Applicants with missing ages are rejected.
Original order of records is maintained.
Output CSV contains header and data rows.
Category Rules
Age >= 18 → Adult
Age < 18 → Kid
Sample Output

Name,Category

Helen,Kid

Toshi,Adult

Technologies Used
Java 17
Maven
Question 2
SQL Query

SELECT
e1.name AS employee1,
e2.name AS employee2
FROM employee e1
JOIN employee e2
ON e1.salary < e2.salary
ORDER BY e1.id, e2.salary;

Time Complexity

O(n²) due to employee pair comparison.

How to Run

mvn clean install

Run VisaProcessor.java

Output file will be generated as output.csv.
