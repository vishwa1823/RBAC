public class sqlfile {
//    create database iam;
//    use iam;
//    CREATE TABLE users (
//            id INT PRIMARY KEY AUTO_INCREMENT,
//            username VARCHAR(50)
//);
//
//    CREATE TABLE roles (
//            id INT PRIMARY KEY AUTO_INCREMENT,
//            role_name VARCHAR(50)
//);
//
//    CREATE TABLE permissions (
//            id INT PRIMARY KEY AUTO_INCREMENT,
//            permission_name VARCHAR(50)
//);
//
//    CREATE TABLE user_roles (
//            user_id INT,
//            role_id INT
//    );
//
//    CREATE TABLE role_permissions (
//            role_id INT,
//            permission_id INT
//    );

//    INSERT INTO users (username) VALUES ('Vishwa');
//    INSERT INTO roles (role_name) VALUES
//('STUDENT'),
//        ('TEACHER'),
//        ('PRINCIPAL');
//    INSERT INTO permissions (permission_name) VALUES
//('READ_MARKS'),
//        ('EDIT_MARKS'),
//        ('DELETE_STUDENT');
//
//    INSERT INTO user_roles VALUES (1, 2);
//    INSERT INTO role_permissions VALUES
//            (1, 1), -- STUDENT → READ_MARKS
//            (2, 1), -- TEACHER → READ_MARKS
//            (2, 2), -- TEACHER → EDIT_MARKS
//            (3, 1), -- PRINCIPAL → READ_MARKS
//            (3, 2), -- PRINCIPAL → EDIT_MARKS
//            (3, 3); -- PRINCIPAL → DELETE_STUDENT
}
