--------------------------------------------------------
--  File created - Thursday-October-01-2020   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Trigger PATIENT_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "AWAMSS"."PATIENT_TRG" 
  BEFORE INSERT
  ON PATIENT
  FOR EACH ROW
  DECLARE
   V_L1 NUMBER(10);
   V_L2 NUMBER(10);
  BEGIN
    SELECT MAX(PATIENT_ID) INTO V_L1 FROM PATIENT;
    SELECT SEQ_PATIENT.CURRVAL INTO V_L2 FROM DUAL;
     IF V_L2<V_L1 THEN
        WHILE V_L2<=V_L1 LOOP
             :NEW.PATIENT_ID:=SEQ_PATIENT.NEXTVAL;
             V_L2:=V_L2+1;
        END LOOP;
     END IF;
       EXCEPTION WHEN OTHERS THEN
       DBMS_OUTPUT.PUT_LINE(SQLERRM);
  END;
/
ALTER TRIGGER "AWAMSS"."PATIENT_TRG" ENABLE;
