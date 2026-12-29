/**
 * @author Shubham Gupta
 *
 */
create or replace PROCEDURE PROC_GET_LATEST_INV_DETAILS(V_PATIENT_ID IN NUMBER/*,CUR1  OUT SYS_REFCURSOR*/,CUR2  OUT SYS_REFCURSOR)
AS

      /* SELECT  B.investigation_id,B.detail_id,B.header_id,B.result,B.investigation_type,B.investigation_by_application,B.status_id,
       B.last_chg_date FROM INVESTIGATION_HEADER A INNER JOIN INVESTIGATION_DETAILS B
       ON A.HEADER_ID=B.HEADER_ID
       WHERE A.STATUS_ID =(SELECT STATUS_ID FROM MAS_STATUS WHERE STATUS_CODE='C' AND STATUS_TABLE='INVESTIGATION_HEADER')
       AND B.STATUS_ID=(SELECT STATUS_ID FROM MAS_STATUS WHERE STATUS_CODE='C' AND STATUS_TABLE='INVESTIGATION_DETAILS')
       AND A.PATIENT_ID=V_PATIENT_ID ORDER BY 1,8;
      */

begin   
--DELETE FROM PROC_L_INV_DET;
      open CUR2 for 
      SELECT  A.*
      FROM INVESTIGATION_HEADER A 
WHERE A.INVESTIGATION_ID IN(
                select DISTINCT A.INVESTIGATION_ID from INVESTIGATION_HEADER A 
                INNER JOIN MAS_STATUS B on A.STATUS_ID=B.STATUS_ID AND B.STATUS_CODE='C'
                INNER JOIN INVESTIGATION_DETAILS C ON A.HEADER_ID=C.HEADER_ID
                INNER JOIN MAS_STATUS D on C.STATUS_ID=D.STATUS_ID AND D.STATUS_CODE='C'
                where PATIENT_ID=V_PATIENT_ID
        )AND A.PATIENT_ID=V_PATIENT_ID AND --A.APPROVED_DATE IN(SELECT APPROVED_DATE FROM(
                                                           --SELECT INVESTIGATION_ID,MAX(APPROVED_DATE) FROM INVESTIGATION_HEADER A,MAS_STATUS B
                                                           --WHERE A.STATUS_ID=B.STATUS_ID AND STATUS_TABLE='INVESTIGATION_HEADER' AND STATUS_CODE='C' 

                                      --GROUP BY INVESTIGATION_ID)) AND 
                                      A.HEADER_ID IN(SELECT HEADER_ID FROM(
                                                           SELECT INVESTIGATION_ID,MAX(HEADER_ID) as HEADER_ID FROM INVESTIGATION_HEADER A,MAS_STATUS B
                                                           WHERE A.STATUS_ID=B.STATUS_ID AND STATUS_TABLE='INVESTIGATION_HEADER' AND STATUS_CODE='C' 
                                                           and A.PATIENT_ID=V_PATIENT_ID
                                      GROUP BY INVESTIGATION_ID))
                                      AND A.PATIENT_ID=V_PATIENT_ID;


/*  PRAGMA AUTONOMOUS_TRANSACTION;  
  L_INV NUMBER(10);
  L_DATE DATE;
  A NUMBER(10):=0;
  B NUMBER(10):=0;
BEGIN
   DELETE FROM PROC_L_INV_DET;
  FOR REC IN CUR LOOP

     IF A=0 THEN
        INSERT INTO PROC_L_INV_DET VALUES(REC.DETAIL_ID,REC.HEADER_ID,REC.INVESTIGATION_ID,REC.RESULT,REC.INVESTIGATION_TYPE,
                                    REC.INVESTIGATION_BY_APPLICATION,REC.STATUS_ID,REC.LAST_CHG_DATE);
     END IF;
     A:=A+1;
        IF B>=1 THEN
                  SELECT COUNT(INVESTIGATION_ID) INTO L_INV  FROM
                  PROC_L_INV_DET WHERE INVESTIGATION_ID=REC.INVESTIGATION_ID;
                  BEGIN
                      SELECT LAST_CHG_DATE INTO L_DATE FROM PROC_L_INV_DET WHERE INVESTIGATION_ID=REC.INVESTIGATION_ID;
                      EXCEPTION WHEN NO_DATA_FOUND THEN
                      L_DATE :=NULL;
                  END;  
               IF L_DATE<REC.LAST_CHG_DATE AND L_INV>0 THEN
                        UPDATE  PROC_L_INV_DET SET   detail_id=REC.detail_id,
                                        header_id=REC.header_id,
                                        investigation_id=REC.investigation_id,
                                        result=REC.RESULT,
                                        investigation_type=REC.investigation_type,
                                        investigation_by_application=REC.investigation_by_application,
                                        status_id=REC.status_id,
                                        last_chg_date=REC.last_chg_date
                                        WHERE investigation_id=REC.investigation_id;
                                        DBMS_OUTPUT.PUT_LINE(1);
                ELSE
                INSERT INTO PROC_L_INV_DET VALUES(REC.DETAIL_ID,REC.HEADER_ID,REC.INVESTIGATION_ID,REC.RESULT,REC.INVESTIGATION_TYPE,
                                            REC.INVESTIGATION_BY_APPLICATION,REC.STATUS_ID,REC.LAST_CHG_DATE);
                                            DBMS_OUTPUT.PUT_LINE(2);
                END IF;
                L_INV:=0;
                L_DATE:=NULL;
        END IF;
        B:=B+1;
    COMMIT;                            
  END LOOP;
*/
    /*OPEN CUR1 FOR SELECT
    Patient_Id,
    Patient_Name,
    Patient_HINNO,
    Patient_ServiceNo,
    Rank_Id,
    Unit_Id,
    Relation_Id,
    Service_Code,
    Patient_BranchId,
    Patient_DOB,
    Patient_Gender,
    Patient_CommType,
    Patient_DOC,
    Patient_Address,
    Patient_ContactNo,
    Status,
    Created_Date
FROM
    Patient where Patient_Id=V_PATIENT_ID;*/

/*     OPEN CUR2 FOR SELECT detail_id,header_id,investigation_id,result,investigation_type,
                          investigation_by_application,status_id,last_chg_date
                          FROM PROC_L_INV_DET;
*/                          
    EXCEPTION WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE(SQLERRM);
END;