-- V1__init_schema.sql
CREATE TABLE departments (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    team        VARCHAR(50)  NOT NULL,
    created_at  TIMESTAMP    NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE employees (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    name           VARCHAR(50)  NOT NULL,
    email          VARCHAR(255) NOT NULL,
    department_id  BIGINT       NULL,
    created_at     TIMESTAMP    NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_employees_email (email),
    KEY idx_employees_department_id (department_id),
    CONSTRAINT fk_employees_department
        FOREIGN KEY (department_id) REFERENCES departments (id)
);

CREATE TABLE projects (
    id     BIGINT      NOT NULL AUTO_INCREMENT,
    title  VARCHAR(50) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE project_members (
    id           BIGINT      NOT NULL AUTO_INCREMENT,
    employee_id  BIGINT      NOT NULL,
    project_id   BIGINT      NOT NULL,
    role         VARCHAR(20) NOT NULL,
    created_at   TIMESTAMP   NOT NULL,
    PRIMARY KEY (id),
    KEY idx_project_members_employee_id (employee_id),
    KEY idx_project_members_project_id (project_id),
    CONSTRAINT fk_project_members_employee
        FOREIGN KEY (employee_id) REFERENCES employees (id),
    CONSTRAINT fk_project_members_project
        FOREIGN KEY (project_id) REFERENCES projects (id)
);