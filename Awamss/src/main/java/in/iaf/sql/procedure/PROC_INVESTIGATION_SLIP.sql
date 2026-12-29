/**
 * @author Shubham Gupta
 *
 */
create or replace PROCEDURE "PROC_INVESTIGATION_SLIP" (L_AAPID IN NUMBER,CUR OUT SYS_REFCURSOR/*,CUR2 IN OUT SYS_REFCURSOR*/)
AS
L_Investigations Varchar2(1000); 
BEGIN
         FOR REC IN(select B.SHORT_NAME AS L_NAME from INVESTIGATION_HEADER A
                    INNER JOIN MAS_INVESTIGATION B ON A.INVESTIGATION_ID=B.INVESTIGATION_ID AND A.INVESTIGATION_TYPE='offLine'
                    WHERE A.APPOINTMENT_ID=L_AAPID) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC.L_NAME;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC.L_NAME;
                             END IF;
                        END;
          END LOOP;

OPEN CUR FOR
SELECT A.PATIENT_NAME AS PATIENT_NAME,  A.PATIENT_SERVICENO AS PATIENT_SERVICENO ,B.RANK_NAME AS RANK_NAME,C.UNIT_NAME AS UNIT_NAME,
                        (D.Service_Name ||'/'|| TRUNC(TO_NUMBER(SYSDATE - TO_DATE(A.PATIENT_DOC)) / 365.25) || ' Yrs' ) AS Service,
                        ' ' Trad, 
                        (A.PATIENT_DOB || '/Age: ' || TRUNC(TO_NUMBER(SYSDATE - TO_DATE(A.PATIENT_DOB)) / 365.25) || ' Yrs') AS DOB,
                        L_Investigations As Investigations,
                        (CASE WHEN E.APPOINTMENT_TYPE='ME' THEN 'Medical Exam' WHEN E.APPOINTMENT_TYPE='MB' THEN 'Medical Board' END) As type,
                        F.OCCATION_NAME
                     FROM PATIENT A
                     INNER JOIN MAS_RANK B ON A.RANK_ID=B.RANK_ID
                     INNER JOIN MAS_UNIT C ON C.UNIT_ID=A.UNIT_ID
                     INNER JOIN Mas_Service D ON D.SERVICE_ID=A.SERVICE_ID
                     INNER JOIN APPOINTMENT_REGISTER E ON E.PATIENT_ID=A.PATIENT_ID
                     INNER JOIN MAS_OCCATION F ON F.OCCATION_ID=E.OCCATION_ID
                     WHERE E.APPOINTMENT_ID=L_AAPID;


 EXCEPTION WHEN OTHERS THEN
 DBMS_OUTPUT.PUT_LINE(SQLERRM);
END;   