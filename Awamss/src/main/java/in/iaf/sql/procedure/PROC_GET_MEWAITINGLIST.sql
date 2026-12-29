/**
 * @author Shubham Gupta
 *
 */
create or replace PROCEDURE "PROC_GET_MEWAITINGLIST" ( l_hospitalid IN NUMBER,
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
                      c.patient_id          AS patientId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code <> 'MEC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'ME'
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'MO' ) THEN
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
                      c.patient_id          AS patientId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in (l_type,'MEOUMO')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'ME'
                  ORDER BY
                      a.created_date DESC;

 ELSIF(l_type = 'SMO' ) THEN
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
                      c.patient_id          AS patientId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in (l_type,'MEOUSMO')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                  WHERE
                      a.hospital_id = l_hospitalid
                      AND a.appointment_type = 'ME'
                  ORDER BY
                      a.created_date DESC;

ELSIF(l_type = 'HQMEI' OR l_type = 'AFMEI' ) THEN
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
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON I.Category_Id  =A.Category_Id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'ME'
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'CIME' ) THEN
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
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in(l_type,'MEOUCI')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON I.Category_Id  =A.Category_Id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'ME'
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'CIMEA') THEN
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
                      c.patient_id          AS patientId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in (l_type,'MEOUCA')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'ME' and h.comm_approver_id=l_userid
                  ORDER BY
                      a.created_date DESC;

ELSIF( l_type = 'HQMEA' ) THEN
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
                      c.patient_id          AS patientId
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
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'ME' and h.ahq_approver_id=l_userid
                  ORDER BY
                      a.created_date DESC;                      

ELSIF( l_type = 'AFMEA' ) THEN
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
                      c.patient_id          AS patientId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id AND b.status_code = l_type
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id  AND D.periority in(1,2)
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN appreg_trail           h ON h.appointment_id=a.appointment_id
                  WHERE
                      a.hospital_id in (SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                      AND a.appointment_type = 'ME' and h.ahq_approver_id=l_userid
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
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = 'MEC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id And d.periority=3
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON I.Category_Id  =A.Category_Id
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
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code = 'MEC'
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id And d.periority<3
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN sys_exam               h ON h.APPOINTMENT_ID = a.APPOINTMENT_ID
                      INNER JOIN Category               i ON I.Category_Id  =A.Category_Id
                  WHERE
                      a.appointment_type = 'ME' 
                  ORDER BY
                      a.created_date DESC;    

ELSIF( l_type = 'DA' ) THEN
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
                      h.dental_id           AS dentalId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in ('ID','DP')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN dental_details         h ON h.appointment_id=a.appointment_id and 
                                                             h.status_id=(select status_id from mas_status where status_table='DENTAL_DETAILS' and status_code='I')
                  WHERE h.dental_hospital_id = l_hospitalid and
                      a.appointment_type = 'ME' 
                  ORDER BY
                      a.created_date DESC;   

ELSIF( l_type = 'DO' ) THEN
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
                      h.dental_id           AS dentalId
                  FROM
                      appointment_register   a
                      INNER JOIN mas_status             b ON a.status_id = b.status_id
                                                 AND b.status_code in ('ID','DP')
                      INNER JOIN patient                c ON c.patient_id = a.patient_id
                      INNER JOIN mas_rank               d ON d.rank_id = c.rank_id
                      INNER JOIN mas_unit               e ON e.unit_id = c.unit_id
                      INNER JOIN mas_relation           f ON f.relation_id = c.relation_id
                      INNER JOIN mas_occation           g ON g.occation_id = a.occation_id
                      INNER JOIN dental_details         h ON h.appointment_id=a.appointment_id and 
                                                             h.status_id=(select status_id from mas_status where status_table='DENTAL_DETAILS' and status_code='P')
                  WHERE h.dental_hospital_id = l_hospitalid and
                      a.appointment_type = 'ME' 
                  ORDER BY
                      a.created_date DESC;   

END IF;
EXCEPTION
    WHEN OTHERS THEN
        dbms_output.put_line(sqlerrm);
END;