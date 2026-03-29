
-- EMPLOYEE
CREATE TABLE employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    department VARCHAR(100) NOT NULL,
    role VARCHAR(100) NOT NULL,
    joining_date DATE NOT NULL
);

-- REVIEW CYCLE
CREATE TABLE review_cycle (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    CONSTRAINT uk_review_cycle_name UNIQUE (name),
    CONSTRAINT chk_cycle_dates CHECK (end_date >= start_date)
);

-- PERFORMANCE REVIEW
CREATE TABLE performance_review (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    cycle_id BIGINT NOT NULL,
    rating INT NOT NULL,
    reviewer_notes VARCHAR(1000),
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_review_employee
        FOREIGN KEY (employee_id)
        REFERENCES employee(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_review_cycle
        FOREIGN KEY (cycle_id)
        REFERENCES review_cycle(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_rating
        CHECK (rating BETWEEN 1 AND 5)
);

-- GOALS
CREATE TABLE goal (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    cycle_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_goal_employee
        FOREIGN KEY (employee_id)
        REFERENCES employee(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_goal_cycle
        FOREIGN KEY (cycle_id)
        REFERENCES review_cycle(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_goal_status
        CHECK (status IN ('PENDING','COMPLETED','MISSED'))
);

-- INDEXES (FOR PERFORMANCE)
-- reviews by employee
CREATE INDEX idx_review_employee
ON performance_review(employee_id);

-- reviews by cycle
CREATE INDEX idx_review_cycle
ON performance_review(cycle_id);

-- goals by cycle
CREATE INDEX idx_goal_cycle
ON goal(cycle_id);

-- employee filtering
CREATE INDEX idx_employee_department
ON employee(department);

-- aggregation optimization
CREATE INDEX idx_review_cycle_rating
ON performance_review(cycle_id, rating);

INSERT INTO review_cycle (name, start_date, end_date)
VALUES ('Q1 2026', '2026-01-01', '2026-03-31');