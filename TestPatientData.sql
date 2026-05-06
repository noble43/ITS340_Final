USE cardiac_records;

INSERT INTO patienttable 
(PtLastName, PtPreviousLastName, PtFirstName, HomeAddress1, HomeCity, HomeState, HomeZip,
 Country, Citizenship, PtMobilePhone, EmergencyPhoneNumber, EmailAddress, PtSSN,
 DOB, Gender, EthnicAssociation, MaritalStatus, CurrentPrimaryHCP, Comments,
 NextOfKin, NextOfKinRelationshipToPatient)
VALUES
('Smith', NULL, 'John', '123 Main St', 'Chicago', 'IL', '60601',
 'USA', 'USA', '3125551234', '3125555678', 'john.smith@email.com', '123-45-6789',
 '1985-06-15', 'Male', 'Caucasian', 'Single', 'Dr. Adams', 'No known allergies',
 'Jane Smith', 'Sister');
 
 INSERT INTO patienttable 
(PtLastName, PtPreviousLastName, PtFirstName, HomeAddress1, HomeCity, HomeState, HomeZip,
 Country, Citizenship, PtMobilePhone, EmergencyPhoneNumber, EmailAddress, PtSSN,
 DOB, Gender, EthnicAssociation, MaritalStatus, CurrentPrimaryHCP, Comments,
 NextOfKin, NextOfKinRelationshipToPatient)
VALUES
('Garcia', NULL, 'Maria', '456 Oak Ave', 'Houston', 'TX', '77001',
 'USA', 'USA', '7135554321', '7135558765', 'maria.garcia@email.com', '987-65-4321',
 '1990-03-22', 'Female', 'Hispanic', 'Married', 'Dr. Lopez', 'Asthma history',
 'Carlos Garcia', 'Husband');
 
 INSERT INTO patienttable 
(PtLastName, PtPreviousLastName, PtFirstName, HomeAddress1, HomeCity, HomeState, HomeZip,
 Country, Citizenship, PtMobilePhone, EmergencyPhoneNumber, EmailAddress, PtSSN,
 DOB, Gender, EthnicAssociation, MaritalStatus, CurrentPrimaryHCP, Comments,
 NextOfKin, NextOfKinRelationshipToPatient)
VALUES
('Patel', NULL, 'Ravi', '789 Pine Rd', 'Edison', 'NJ', '08817',
 'USA', 'USA', '7325551111', '7325552222', 'ravi.patel@email.com', '555-11-2222',
 '1978-11-05', 'Male', 'Asian', 'Married', 'Dr. Shah', 'Diabetic',
 'Anita Patel', 'Wife');
 
 INSERT INTO patienttable 
(PtLastName, PtPreviousLastName, PtFirstName, HomeAddress1, HomeCity, HomeState, HomeZip,
 Country, Citizenship, PtMobilePhone, EmergencyPhoneNumber, EmailAddress, PtSSN,
 DOB, Gender, EthnicAssociation, MaritalStatus, CurrentPrimaryHCP, Comments,
 NextOfKin, NextOfKinRelationshipToPatient)
VALUES
('Johnson', 'Williams', 'Emily', '321 Birch Ln', 'Seattle', 'WA', '98101',
 'USA', 'USA', '2065553333', '2065554444', 'emily.johnson@email.com', '222-33-4444',
 '1995-09-10', 'Female', 'African American', 'Single', 'Dr. Brown', 'No major issues',
 'Michael Johnson', 'Brother');
 
 -- Patient 1
INSERT INTO shortnessofbreath (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday)
VALUES (1, '2026-05-01', '09:15:00', 1 , 2, 0);

-- Patient 2
INSERT INTO shortnessofbreath (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday)
VALUES (2, '2026-05-02', '22:30:00', 1 , 4, 1);

-- Patient 3
INSERT INTO shortnessofbreath (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday)
VALUES (3, '2026-05-03', '14:45:00', 1 , 3, 0);

-- Patient 4
INSERT INTO shortnessofbreath (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday)
VALUES (4, '2026-05-04', '07:10:00', 1 , 5, 1);

-- Patient 1
INSERT INTO ActivityTolerance (PatientID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty, Deleted)
VALUES (1, '2026-05-01', '09:15:00', 'Walking around house', 0, 10, 0);

-- Patient 2
INSERT INTO ActivityTolerance (PatientID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty, Deleted)
VALUES (2, '2026-05-02', '10:30:00', 'Climbing stairs', 1, 3, 0);

-- Patient 3
INSERT INTO ActivityTolerance (PatientID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty, Deleted)
VALUES (3, '2026-05-03', '14:45:00', 'Eating', 0, 0, 0);

-- Patient 4
INSERT INTO ActivityTolerance (PatientID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty, Deleted)
VALUES (4, '2026-05-04', '07:10:00', 'Getting dressed', 1, 1, 0);