/**
 * @author Shubham Gupta
 *
 */

create or replace PROCEDURE "PROC_GET_MBWAITINGLIST" ( l_hospitalid IN NUMBER,
                                                     l_type IN VARCHAR2,
                                                     l_userid IN NUMBER,
                                                     CUR1 OUT SYS_REFCURSOR)
AS 
BEGIN
IF ( l_type = 'ALL' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code <> 'MBC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'MB'
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'MOMB1' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'MB' AND h.MOMB1_ID= l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'MOMB2' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'MB' AND h.MOMB2_ID= l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'POMB' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'MB' AND h.POMB_ID= l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'ICMB' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion,
                      (c.PATIENT_DOB || ' Age: ' || TRUNC(TO_NUMBER(SYSDATE - TO_DATE(c.PATIENT_DOB)) / 365.25) || ' Yrs') AS DOB,
                      h.PHYCAP_HEIGHT       AS phyCapHeight,
                      h.PHYCAP_WEIGHT       AS phyCapWeight,
                      h.PHYCAP_WHR          AS phyCapWHR,
                      h.PHYCAP_BMI          AS phyCapBMI,
                      h.PHYCAP_IDEAL_WEIGHT AS phyCapIdealWeight,
                      h.PHYCAP_OVER_WEIGHT  AS phyCapOverWeight,
                      h.CARDIO_PULSE        AS cardioPulse,
                      h.CARDIO_BP           AS cardioBP,
                      i.Category_Name       AS Category_Name
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON i.Category_Id  =a.Category_Id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'MB'
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'HQMBI' OR l_type = 'AFICMB') THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion,
                      (c.PATIENT_DOB || ' Age: ' || TRUNC(TO_NUMBER(SYSDATE - TO_DATE(c.PATIENT_DOB)) / 365.25) || ' Yrs') AS DOB,
                      h.PHYCAP_HEIGHT       AS phyCapHeight,
                      h.PHYCAP_WEIGHT       AS phyCapWeight,
                      h.PHYCAP_WHR          AS phyCapWHR,
                      h.PHYCAP_BMI          AS phyCapBMI,
                      h.PHYCAP_IDEAL_WEIGHT AS phyCapIdealWeight,
                      h.PHYCAP_OVER_WEIGHT  AS phyCapOverWeight,
                      h.CARDIO_PULSE        AS cardioPulse,
                      h.CARDIO_BP           AS cardioBP,
                      i.Category_Name       AS Category_Name
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON i.Category_Id  =a.Category_Id
                  WHERE
                     a.appointment_type = 'MB'
                  ORDER BY
                      a.created_date DESC;                   

ELSIF( l_type = 'ICMBA') THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in( l_type,'MBOUCA')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'MB' and h.comm_approver_id=l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'HQMBA' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.appointment_type = 'MB' and h.ahq_approver_id=l_userid
                  ORDER BY
                      a.created_date DESC;                      

ELSIF( l_type = 'AFMBAA' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                     a.appointment_type = 'MB' and h.afro_approver_id=l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'AHQC' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = 'MEC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id And d.periority=3
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                       a.appointment_type = 'ME' 
                  ORDER BY
                      a.created_date DESC;                      

ELSIF( l_type = 'AFROC' ) THEN
    OPEN cur1 FOR SELECT
                      a.appointment_id,
                      a.appointment_date    AS appointmentdate,
                      c.patient_name        AS patientname,
                      c.patient_serviceno   AS patientserviceno,
                      d.rank_name           AS rankname,
                      e.unit_name           AS patientunitname,
                      f.relation_name       AS patientrealation,
                      g.occation_name       AS occationname,
                      b.status_code         AS statuscode,
                      b.status_name         AS appointmentstatus,
                      c.PATIENT_HINNO       AS patientHINNO,
                      c.patient_id          AS patientId,
                      a.IS_OPINION          AS Opinion
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = 'MEC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id And d.periority<3
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                      a.appointment_type = 'ME' 
                  ORDER BY
                      a.created_date DESC;    



END IF;
EXCEPTION
    WHEN OTHERS THEN
        dbms_output.put_line(sqlerrm);
END;

