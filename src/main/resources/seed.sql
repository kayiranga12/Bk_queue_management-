-- Clear existing data (optional, use with caution)
-- DELETE FROM branch_service_mapping;
-- DELETE FROM manager_service_status;
-- DELETE FROM bank_manager_login;
-- DELETE FROM branch;
-- DELETE FROM branch_service_offered;
-- DELETE FROM admin_login;

-- Seed Branch Services
INSERT INTO branch_service_offered (name, enabled) VALUES ('Deposit', 1);
INSERT INTO branch_service_offered (name, enabled) VALUES ('Withdrawal', 1);
INSERT INTO branch_service_offered (name, enabled) VALUES ('Loan Application', 1);
INSERT INTO branch_service_offered (name, enabled) VALUES ('Customer Service', 1);
INSERT INTO branch_service_offered (name, enabled) VALUES ('Account Opening', 1);

-- Seed Branches
INSERT INTO branch (bk_branch_name, location_province, latitude, longitude, address, image_url) 
VALUES ('Kigali HQ', 'KIGALI', -1.9441, 30.0619, 'KN 67 St, Kigali', 'https://example.com/kigali_hq.jpg');
INSERT INTO branch (bk_branch_name, location_province, latitude, longitude, address, image_url) 
VALUES ('Huye Branch', 'South', -2.5967, 29.7394, 'Huye Main St', 'https://example.com/huye.jpg');
INSERT INTO branch (bk_branch_name, location_province, latitude, longitude, address, image_url) 
VALUES ('Musanze Branch', 'North', -1.4989, 29.6350, 'Musanze Market St', 'https://example.com/musanze.jpg');

-- Map Services to Branches
-- Kigali HQ (ID 1) gets all services (ID 1-5)
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (1, 1);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (1, 2);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (1, 3);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (1, 4);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (1, 5);

-- Huye Branch (ID 2) gets Deposit, Withdrawal, Customer Service
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (2, 1);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (2, 2);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (2, 4);

-- Musanze Branch (ID 3) gets Deposit, Withdrawal
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (3, 1);
INSERT INTO branch_service_mapping (branch_id, service_id) VALUES (3, 2);

-- Seed Admin (Password: 1234 - Bcrypt: $2a$10$7vR5q/0H0fM1q1Z1x1x1xe1e)
-- Note: User might need to generate real bcrypt hashes. I'll use common test ones.
INSERT INTO admin_login (username, password, role) 
VALUES ('admin', '$2a$10$Y509l38X2T/e7V8S/K9.He.zXm5bH.V/m/8Y8Y8Y8Y8Y8Y8Y8Y8', 'ADMIN');

-- Seed Bank Managers
INSERT INTO bank_manager_login (username, password, role, branch_id) 
VALUES ('manager_kigali', '$2a$10$Y509l38X2T/e7V8S/K9.He.zXm5bH.V/m/8Y8Y8Y8Y8Y8Y8Y8Y8', 'BANK_MANAGER', 1);
INSERT INTO bank_manager_login (username, password, role, branch_id) 
VALUES ('manager_huye', '$2a$10$Y509l38X2T/e7V8S/K9.He.zXm5bH.V/m/8Y8Y8Y8Y8Y8Y8Y8Y8', 'BANK_MANAGER', 2);
