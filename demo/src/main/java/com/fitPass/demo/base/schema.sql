DROP SCHEMA IF EXISTS fitpass_db;
CREATE SCHEMA fitpass_db DEFAULT CHARACTER SET utf8;
USE fitpass_db;

CREATE TABLE user(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    createdAt DATE NOT NULL,
    phoneNumber VARCHAR(50) NOT NULL,
    birthday DATE NOT NULL,
    address VARCHAR(50) NOT NULL,
    city VARCHAR(50) NOT NULL,
    zipCode VARCHAR(50) NOT NULL
);

CREATE TABLE facility(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description VARCHAR(255) NOT NULL,
    createdAt DATE NOT NULL,
    address VARCHAR(50) NOT NULL,
    city VARCHAR(50) NOT NULL,
    totalRating DOUBLE(10,2) NOT NULL,
    active BOOLEAN
);

CREATE TABLE review(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    createdAt DATETIME NOT NULL,
    exerciseCount INT NOT NULL,
    hidden BOOLEAN
);

CREATE TABLE accountRequest(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    address VARCHAR(50) NOT NULL,
    status ENUM('PENDING','ACCEPTED','REJECTED'),
    rejectonReason VARCHAR(255) NOT NULL,
    createdAt DATE
);

CREATE TABLE manages(
    idUser BIGINT,
    idFacility BIGINT,
    PRIMARY KEY (idUser,idFacility),

    starDate DATE NOT NULL,
    endDate DATE NOT NULL,

    FOREIGN KEY (idUser) REFERENCES user(id),
    FOREIGN KEY (idFacility) REFERENCES facility(id)
);

CREATE TABLE exercise(
    idUser BIGINT,
    idFacility BIGINT,
    PRIMARY KEY (idUser,idFacility),

    timeFrom DATETIME NOT NULL,
    timeUntil DATETIME NOT NULL,

    FOREIGN KEY (idUser) REFERENCES user(id),
    FOREIGN KEY (idFacility) REFERENCES facility(id)
);

