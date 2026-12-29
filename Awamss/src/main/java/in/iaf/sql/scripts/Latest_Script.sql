-----------------------------------------------------------------------------------------------------------------
-----------------------------------------------13-08-2021--------------------------------------------------------
-----------------------------------------------------------------------------------------------------------------

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under MA','MBOUMA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under MO1','MBOUMO1','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under MO2','MBOUMO2','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under PO','MBOUPO','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under Command IC','MBOUCI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under Command Approver','MBOUCA','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under AFRO IC','MBOUAI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under AFRO Approver','MBOUAA','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under AHQ IC','MBOUHI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'MB Observation under AHQ Approver','MBOUHA','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved By Command to SMC','CS','AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved By SMC to Command','SC'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved By AHQ to Command','HC'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved By Command to SMC from Air HQ','CSFH','AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by command to Air HQ','CH'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by SMC to CMD from HQ','SCFH','AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by Air HQ to SMC','HS'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by SMC to Air HQ','SH'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by AFRO to Command','AC'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Command to SMC from AFRO','CSFA','AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Command to AFRO','CA'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'AFRO to SMC','AS'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by SMC to AFRO','SA'	,'AR_OBSERVATION');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Saved by SMC to CMD from AFRO','SCFA','AR_OBSERVATION');

---------------------------------------------
alter table AR_OBSERVATION add Action_Id number(10,0);
alter table AR_OBSERVATION add CONSTRAINT AR_OBSERVATION3_fk FOREIGN KEY (Action_Id) REFERENCES Mas_Status(Status_Id);

alter table Ar_Observation_Trail add Action_Id number(10,0);
alter table Ar_Observation_Trail add CONSTRAINT Ar_Observation_Trail4_fk FOREIGN KEY (Action_Id) REFERENCES Mas_Status(Status_Id);

-- Run AR_OBSERVATION_TRG.sql file


---------------------------
ALTER TABLE PATIENT ADD PATIENT_PANCARD_NO VARCHAR2(12) DEFAULT NULL;
ALTER TABLE PATIENT ADD PATIENT_AADHARNO NUMBER(12,0) DEFAULT NULL;
ALTER TABLE PATIENT ADD PATIENT_RESIDENCE_ADDRESS VARCHAR2(250) DEFAULT NULL;
ALTER TABLE PATIENT ADD PATIENT_CHKSUFFIX VARCHAR(5) DEFAULT NULL;
