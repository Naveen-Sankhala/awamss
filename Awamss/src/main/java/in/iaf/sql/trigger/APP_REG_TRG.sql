--------------------------------------------------------
--  File created - Monday-September-21-2020   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Trigger APP_REG_SEQ
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "AWAMSS"."APP_REG_TRG" 
  BEFORE INSERT
  ON APPOINTMENT_REGISTER
  FOR EACH ROW
  DECLARE
   V_L1 NUMBER(10);
   V_L2 NUMBER(10);
  BEGIN
    SELECT MAX(APPOINTMENT_ID) INTO V_L1 FROM APPOINTMENT_REGISTER;
    SELECT SEQ_APPOINTMENT_REGISTER.CURRVAL INTO V_L2 FROM DUAL;
     IF V_L2<V_L1 THEN
        WHILE V_L2<=V_L1 LOOP
             :NEW.APPOINTMENT_ID:=SEQ_APPOINTMENT_REGISTER.NEXTVAL;
             V_L2:=V_L2+1;
        END LOOP;
     END IF;
       EXCEPTION WHEN OTHERS THEN
       DBMS_OUTPUT.PUT_LINE(SQLERRM);
  END;
/
ALTER TRIGGER "AWAMSS"."APP_REG_TRG" ENABLE;
