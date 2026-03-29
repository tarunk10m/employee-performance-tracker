Scaling the system to support 500 concurrent managers running reports during performance season:
We can achieve this by horizontally scaling the system.
1. We can use load balancer and deploy multiple instances behind it to distribute the requests.
2. We can use database connection pooling like hikariCP.
3. We can use read replicas for db to offload read-heavy queries
4. Cloud technologies can be used to auto scale the system.
5. Message queues can be used for tasks which can be processed asynchronously.

If GET /cycles/{id}/summary query starts getting slow at 100k+ reviews:
1. Indexes will be created on foreign keys, filtering columns.
2. Aggregate functions will be used at DB level only.
3. We can use pagination
4. We will try to avoid real time computation by storing pre-compute metrics in a separate table.

Where would you add caching, and what would you cache:
1. We will cache the result of cycle summary since object contains aggregated data and this endpoint is read-heavy. We can use redis or in memory cache with
   short ttl to avoid repeated heavy calculations.
2. We can cache static data like departments, roles or review cycle definitions. These are not changed frequently but used in many queries, so caching will
   avoid repeated DB hits.
3. We can cache results of heavy aggregated queries which are frequently accessed by managers. Cache will reduce DB query time

--------------------------------------------------------------------------------------------------------------------------------------------------------------
Steps to use the Endpoints:
1. Clone the repository in local.
2. Start the service. It will listen on 8080 port by default.
3. Login to h2 database
   JDBC url: jdbc:h2:mem:employeedb
   username: employee
   password: employee
4. Import the postman collection attached in email.
5. Run all the endpoints.
6. (Optional) Execute below queries after creating employee and submitting review
   INSERT INTO goal (employee_id, cycle_id, title, status)
   VALUES (1, 1, 'Improve DB latency', 'COMPLETED');

   INSERT INTO goal (employee_id, cycle_id, title, status)
   VALUES (1, 1, 'Write unit tests', 'MISSED');
   
