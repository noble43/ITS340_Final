-- Drop database if it exists
DROP DATABASE IF EXISTS Cardiac_Records;

-- Recreate database
CREATE DATABASE Cardiac_Records;

-- Use it
USE Cardiac_Records;

-- =========================
-- Shortness Of Breath Table
-- =========================
CREATE TABLE ShortnessOfBreath (
    SOBID INT AUTO_INCREMENT PRIMARY KEY,
    PatientID INT,
    SOBDate DATE,
    SOBTime TIME,
    ShortnessOfBreath BOOLEAN,
    SeverityLevel VARCHAR(10),
    MoreShortThanYesterday BOOLEAN,
    Deleted BOOLEAN DEFAULT 0
);

-- =========================
-- Activity Tolerance Table
-- =========================
CREATE TABLE ActivityTolerance (
    ActivityToleranceID INT AUTO_INCREMENT PRIMARY KEY,
    PatientID INT,
    ATDate DATE,
    ATTime TIME,
    Activity NVARCHAR(100),
    DecreasedTolerance BOOLEAN,
    ActivityQty INT,
    Deleted BOOLEAN DEFAULT 0
);

-- =========================
-- Patient Table
-- =========================
CREATE TABLE patienttable (
    PatientID INT AUTO_INCREMENT PRIMARY KEY,
    
    PtLastName VARCHAR(128),
    PtPreviousLastName VARCHAR(128),
    PtFirstName VARCHAR(128),

    HomeAddress1 VARCHAR(128),
    HomeCity VARCHAR(128),
    HomeState VARCHAR(50),
    HomeZip VARCHAR(15),

    Country VARCHAR(75),
    Citizenship VARCHAR(75),

    PtMobilePhone VARCHAR(14),
    EmergencyPhoneNumber VARCHAR(14),

    EmailAddress VARCHAR(128),
    PtSSN VARCHAR(12),

    DOB DATETIME,
    Gender VARCHAR(50),
    EthnicAssociation VARCHAR(75),
    MaritalStatus VARCHAR(25),

    CurrentPrimaryHCP VARCHAR(128),
    Comments VARCHAR(254),

    NextOfKin VARCHAR(128),
    NextOfKinRelationshipToPatient VARCHAR(50),
    
    Deleted BOOLEAN DEFAULT 0,

    INDEX I_PtLastFirstName (PtLastName, PtFirstName),
    INDEX I_SSN (PtSSN)
);