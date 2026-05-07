USE cardiac_records;

DELIMITER $$

-- =========================
-- Insert/Update/Delete SOB
-- =========================
DROP PROCEDURE IF EXISTS ManageSOB;
CREATE PROCEDURE ManageSOB (
    IN p_action VARCHAR(10),   -- 'INSERT', 'UPDATE', 'DELETE'
    IN p_SOBID INT,
    IN p_PatientID INT,
    IN p_SOBDate DATE,
    IN p_SOBTime TIME,
    IN p_ShortnessOfBreath BOOLEAN,
    IN p_SeverityLevel VARCHAR(10),
    IN p_MoreShortThanYesterday BOOLEAN
)
BEGIN

    IF p_action = 'INSERT' THEN

        INSERT INTO ShortnessOfBreath 
        (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday, Deleted)
        VALUES 
        (p_PatientID, p_SOBDate, p_SOBTime, p_ShortnessOfBreath, p_SeverityLevel, p_MoreShortThanYesterday, FALSE);

        SELECT LAST_INSERT_ID() AS SOBID;

    ELSEIF p_action = 'UPDATE' THEN

        UPDATE ShortnessOfBreath
        SET 
			PatientID = p_PatientID,
            SOBDate = p_SOBDate,
            SOBTime = p_SOBTime,
            ShortnessOfBreath = p_ShortnessOfBreath,
            SeverityLevel = p_SeverityLevel,
            MoreShortThanYesterday = p_MoreShortThanYesterday
        WHERE SOBID = p_SOBID;

    ELSEIF p_action = 'DELETE' THEN

        UPDATE ShortnessOfBreath
        SET Deleted = TRUE
        WHERE SOBID = p_SOBID;

    END IF;

END$$

-- =========================
-- Insert Activity
-- =========================
DROP PROCEDURE IF EXISTS ManageActivity;
CREATE PROCEDURE ManageActivity (
    IN p_action VARCHAR(10),   -- 'INSERT', 'UPDATE', 'DELETE'
    IN p_ID INT,
    IN p_PatientID INT,
    IN p_ATDate DATE,
    IN p_ATTime TIME,
    IN p_Activity NVARCHAR(100),
    IN p_DecreasedTolerance BOOLEAN,
    IN p_ActivityQty INT
)
BEGIN

    IF p_action = 'INSERT' THEN

        INSERT INTO ActivityTolerance
        (PatientID, ATDate, ATTime, Deleted)
        VALUES
        (p_PatientID, p_ATDate, p_ATTime, FALSE);

    ELSEIF p_action = 'UPDATE' THEN

        UPDATE ActivityTolerance
        SET 
            Activity = p_Activity,
            DecreasedTolerance = p_DecreasedTolerance,
            ActivityQty = p_ActivityQty
        WHERE ActivityToleranceID = p_ID;

    ELSEIF p_action = 'DELETE' THEN

        UPDATE ActivityTolerance
        SET Deleted = TRUE
        WHERE ActivityToleranceID = p_ID;

    END IF;

END$$

-- =========================
-- Insert/Update/Delete Patient
-- =========================
DROP PROCEDURE IF EXISTS ManagePatient$$
CREATE PROCEDURE ManagePatient (
    IN p_action VARCHAR(10),   -- 'INSERT', 'UPDATE', 'DELETE'
    IN p_patientID INT,
    IN p_lastName VARCHAR(100),
    IN p_firstName VARCHAR(100),
    IN p_dob DATE
)
BEGIN
    IF p_action = 'INSERT' THEN
        INSERT INTO patienttable (PtLastName, PtFirstName, DOB, Deleted)
        VALUES (p_lastName, p_firstName, p_dob, FALSE);

    ELSEIF p_action = 'UPDATE' THEN
        UPDATE patienttable
        SET PtLastName = p_lastName,
            PtFirstName = p_firstName,
            DOB = p_dob
        WHERE PatientID = p_patientID;

    ELSEIF p_action = 'DELETE' THEN
        UPDATE patienttable
        SET Deleted = TRUE
        WHERE PatientID = p_patientID;

    END IF;
END$$

DELIMITER ;