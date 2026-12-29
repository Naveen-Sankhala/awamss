-----------------------------------------------------------------------
--*********************************************************************

-- Name of the script           : Script.Sql
-- Date of script creation      : 28-Jul-2020
-- Author of the script         : Shubham Gupta
-- Modification history         : 10-Oct-2020
-- Description                  : Run This Script One By One statement
-- Version                      : 1.3

--**********************************************************************
------------------------------------------------------------------------
-- DROP SEQUENCE
Drop SEQUENCE SEQ_MAS_STATUS;
drop SEQUENCE SEQ_MAS_HOSPITAL;
Drop SEQUENCE SEQ_MAS_UNIT;
Drop SEQUENCE SEQ_PATIENT;
drop SEQUENCE SEQ_MAS_ROLE;
drop SEQUENCE SEQ_USERS;
drop SEQUENCE SEQ_USER_HOSPITALS;
drop SEQUENCE SEQ_USER_ROLES;
Drop SEQUENCE SEQ_APPOINTMENT_REGISTER;
Drop SEQUENCE SEQ_DENTAL_DETAILS;
Drop SEQUENCE SEQ_DENTAL_MISSING_TEETH_DTL;
Drop SEQUENCE SEQ_DENTAL_UNSAVE_TEETH_DTL;
Drop SEQUENCE SEQ_MAS_INVESTIGATION;
Drop SEQUENCE SEQ_INVESTIGATION_HEADER;
Drop SEQUENCE SEQ_INVESTIGATION_DETAILS;
Drop SEQUENCE SEQ_SYS_EXAM;
Drop SEQUENCE SEQ_EYEENT;
Drop SEQUENCE SEQ_Immunization;
Drop SEQUENCE SEQ_LIFESTYLEFACTORS;
Drop SEQUENCE SEQ_INVESTIGATION_SETTING;
Drop SEQUENCE SEQ_InvTemplate_Header;
Drop SEQUENCE SEQ_InvTemplate_Detail;
Drop SEQUENCE SEQ_Approver3B_Setting;
Drop SEQUENCE SEQ_MENUS;
Drop SEQUENCE SEQ_ROLE_MENUS;
Drop SEQUENCE SEQ_AppReg_Trail;

-- DROP CONSTRAINTS

ALTER TABLE AppReg_Trail Drop CONSTRAINT AppRegTrail_pk;
ALTER TABLE AppReg_Trail Drop CONSTRAINT AppRegTrailApp_fk;
ALTER TABLE AppReg_Trail Drop CONSTRAINT AppRegTrail_uk;
ALTER TABLE Role_Menus Drop CONSTRAINT RoleMenus_fk;
ALTER TABLE Role_Menus Drop CONSTRAINT RoleMenusRole_fk;
ALTER TABLE Role_Menus Drop CONSTRAINT RoleMenus_pk;
ALTER TABLE Menus Drop CONSTRAINT Menus_pk;
ALTER TABLE Approver3B_Setting Drop CONSTRAINT Approver3BHospital_fk;
ALTER TABLE Approver3B_Setting Drop CONSTRAINT Approver3B_pk;
ALTER TABLE InvTemplate_Detail Drop CONSTRAINT InvTemplateDI_fk;
ALTER TABLE InvTemplate_Detail Drop CONSTRAINT InvTemplateDH_fk;
ALTER TABLE InvTemplate_Detail Drop CONSTRAINT InvTemplateD_pk;
ALTER TABLE InvTemplate_Header Drop CONSTRAINT InvTemplate_fk;
ALTER TABLE InvTemplate_Header Drop CONSTRAINT InvTemplate_pk;
ALTER TABLE investigation_setting Drop CONSTRAINT InvestigationSettingStatus_fk;
ALTER TABLE investigation_setting Drop CONSTRAINT InvestigationSetting_fk;
ALTER TABLE investigation_setting Drop CONSTRAINT InvestigationSetting_pk;
ALTER TABLE LifeStyleFactors Drop CONSTRAINT LifeStyleFactorsAppointment_uk;
ALTER TABLE LifeStyleFactors Drop CONSTRAINT LifeStyleFactorsAppointment_fk;
ALTER TABLE LifeStyleFactors Drop CONSTRAINT LifeStyleFactors_pk;
ALTER TABLE PATIENT_IMMUNIZATION_DETAILS Drop CONSTRAINT PATIENT_IMMUNIZATION_pk;
ALTER TABLE PATIENT_IMMUNIZATION_DETAILS Drop CONSTRAINT ImmunizationPatient_fk;
ALTER TABLE PATIENT_IMMUNIZATION_DETAILS Drop CONSTRAINT ImmunizationId_fk;
ALTER TABLE MAS_IMMUNIZATION Drop CONSTRAINT masImmu_pk;
ALTER TABLE EYEENT Drop CONSTRAINT EyeEntAppointment_uk;
ALTER TABLE EYEENT Drop CONSTRAINT EyeEntAppointment_fk;
ALTER TABLE EYEENT Drop CONSTRAINT EyeEnt_pk;
ALTER TABLE SYS_EXAM  Drop CONSTRAINT SysExamAppointment_uk;
ALTER TABLE SYS_EXAM  Drop CONSTRAINT SysExamAppointment_fk;
ALTER TABLE SYS_EXAM  Drop CONSTRAINT SysExam_pk;
ALTER TABLE INVESTIGATION_DETAILS Drop CONSTRAINT INV_DETAILS_PK;
ALTER TABLE INVESTIGATION_DETAILS Drop CONSTRAINT INV_DETAILHEADER_FK;
ALTER TABLE INVESTIGATION_DETAILS Drop CONSTRAINT INV_DETAILINVID_FK;
ALTER TABLE INVESTIGATION_DETAILS Drop CONSTRAINT INV_DETAILSTATUS_FK;
ALTER TABLE INVESTIGATION_HEADER Drop CONSTRAINT INV_HEADER_PK;
ALTER TABLE INVESTIGATION_HEADER Drop CONSTRAINT Inv_HEADERPATIENT_FK;
ALTER TABLE INVESTIGATION_HEADER Drop CONSTRAINT INV_HEADERAPPOINTMENT_FK;
ALTER TABLE INVESTIGATION_HEADER Drop CONSTRAINT Inv_HEADERAppointment_uk;
ALTER TABLE INVESTIGATION_HEADER Drop CONSTRAINT INV_HEADERSTATUS_FK;
ALTER TABLE MAS_INVESTIGATION Drop CONSTRAINT MASINVESTIGATION_PK;
ALTER TABLE Dental_Unsaveable_Teeth_Dtl Drop CONSTRAINT DentalUnsaveableTeeth_pk;
ALTER TABLE Dental_Unsaveable_Teeth_Dtl Drop CONSTRAINT DentalUnsaveableTeeth_uk;
ALTER TABLE Dental_Unsaveable_Teeth_Dtl Drop CONSTRAINT DentalUnsaveableTeeth_fk;
ALTER TABLE DENTAL_MISSING_TEETH_DTL Drop CONSTRAINT DentalMissingTeeth_fk;
ALTER TABLE DENTAL_MISSING_TEETH_DTL Drop CONSTRAINT DentalMissingTeeth_uk;
ALTER TABLE DENTAL_MISSING_TEETH_DTL Drop CONSTRAINT DentalMissingTeeth_pk;
ALTER TABLE DENTAL_DETAILS  Drop CONSTRAINT DENTALSTATUS_FK ;
ALTER TABLE DENTAL_DETAILS  Drop CONSTRAINT DENTAL_PK   ;
ALTER TABLE DENTAL_DETAILS  Drop CONSTRAINT DENTALPATIENT_FK  ;
ALTER TABLE DENTAL_DETAILS  Drop CONSTRAINT DENTALAPPOINTMENT_FK    ;
ALTER TABLE DENTAL_DETAILS  Drop CONSTRAINT DentalAppointment_uk;
ALTER TABLE APPOINTMENT_REGISTER    Drop CONSTRAINT AppointmentHospital_fk;
ALTER TABLE APPOINTMENT_REGISTER    Drop CONSTRAINT APPOINTMENTOCCATION_FK  ;
ALTER TABLE APPOINTMENT_REGISTER    Drop CONSTRAINT APPOINTMENTSTATUS_FK    ;
ALTER TABLE APPOINTMENT_REGISTER    Drop CONSTRAINT AppointmentPatient_fk ;
ALTER TABLE APPOINTMENT_REGISTER    Drop CONSTRAINT APPOINTMENT_PK  ;
ALTER TABLE MAS_OCCATION    Drop CONSTRAINT OCCATION_PK ;
ALTER TABLE USER_ROLES  Drop CONSTRAINT USERROLESHOSPITAL_FK    ;
ALTER TABLE USER_ROLES  Drop CONSTRAINT USERROLES_PK    ;
ALTER TABLE USER_ROLES  Drop CONSTRAINT USERROLESROLE_FK    ;
ALTER TABLE USER_ROLES  Drop CONSTRAINT USERROLESUSER_FK    ;
ALTER TABLE USER_HOSPITALS  Drop CONSTRAINT USERHOSPITALHOSPITAL_FK ;
ALTER TABLE USER_HOSPITALS  Drop CONSTRAINT USERHOSPITALUSER_FK ;
ALTER TABLE USER_HOSPITALS  Drop CONSTRAINT USERHOSPITALS_PK    ;
ALTER TABLE USERS    Drop CONSTRAINT USERRANK_FK ;
ALTER TABLE USERS    Drop CONSTRAINT USER_PK ;
ALTER TABLE MAS_ROLE    Drop CONSTRAINT ROLE_PK ;
ALTER TABLE Mas_Service Drop CONSTRAINT ServiceCode_uk;
ALTER TABLE Mas_Service Drop CONSTRAINT Service_pk;
ALTER TABLE PATIENT Drop CONSTRAINT PATIENT_UK;
ALTER TABLE PATIENT Drop CONSTRAINT PatientService_fk;
ALTER TABLE PATIENT Drop CONSTRAINT PATIENTUNIT_FK;
ALTER TABLE PATIENT Drop CONSTRAINT  PATIENTRELATION_FK;
ALTER TABLE PATIENT Drop CONSTRAINT PATIENTRANK_FK  ;
ALTER TABLE PATIENT Drop CONSTRAINT PATIENT_PK  ;
ALTER TABLE Mas_Unit Drop CONSTRAINT UNITHOSPITAL_FK;
ALTER TABLE Mas_Unit Drop CONSTRAINT UNIT_PK;
ALTER TABLE MAS_HOSPITAL    Drop CONSTRAINT HOSPITAL_PK ;
ALTER TABLE MAS_RELATION    Drop CONSTRAINT RELATION_PK ;
ALTER TABLE MAS_RANK    Drop CONSTRAINT RANK_PK ;
ALTER TABLE MAS_STATUS  Drop CONSTRAINT STATUS_PK   ;

-- DROP TABLES
Drop Table MAS_STATUS PURGE;
Drop Table MAS_RANK PURGE;
Drop Table MAS_RELATION PURGE;
Drop Table MAS_HOSPITAL PURGE;
Drop Table Mas_Unit PURGE;
Drop Table Mas_Service;
Drop Table Patient PURGE;
Drop Table MAS_ROLE PURGE;
Drop Table USERS PURGE;
Drop Table USER_HOSPITALS PURGE;
Drop Table USER_ROLES PURGE;
Drop Table MAS_OCCATION PURGE;
Drop Table APPOINTMENT_REGISTER PURGE;
Drop Table DENTAL_DETAILS PURGE;
Drop Table Dental_Missing_Teeth_Dtl PURGE;
Drop Table Dental_Unsaveable_Teeth_Dtl PURGE;
Drop Table MAS_INVESTIGATION PURGE;
Drop Table INVESTIGATION_HEADER PURGE;
Drop Table INVESTIGATION_DETAILS PURGE;
Drop Table SYS_EXAM PURGE;
Drop Table EYEENT PURGE;
Drop Table PATIENT_IMMUNIZATION_DETAILS PURGE;
Drop Table LifeStyleFactors PURGE;
Drop Table investigation_setting PURGE;
Drop Table InvTemplate_Header PURGE;
Drop Table InvTemplate_Detail PURGE;
Drop Table Approver3B_Setting PURGE;
Drop Table Menus PURGE;
Drop Table Role_Menus PURGE;
Drop Table AppReg_Trail PURGE;
Drop Table MAS_IMMUNIZATION PURGE;
------------------------------------------------------------------------

------------------------------------------------------------------------
CREATE SEQUENCE SEQ_MAS_STATUS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table Mas_Status(
                Status_Id       number(10)      NOT NULL,
                Status_Name     Varchar2(40)    NOT NULL,
                Status_Code     Varchar2(5)     NOT NULL,
                Status_Table    Varchar2(40)    NOT NULL,
                CONSTRAINT Status_pk PRIMARY KEY (Status_Id),
		CONSTRAINT MasStatus_uk unique(Status_Code,Status_Table)
                );
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'InActive','N','common');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Active','Y','common');          
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Initiated','I','Appointment_Register');  
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Inv-Dental Pending','ID','Appointment_Register'); 
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Investigation Pending','IP','Appointment_Register'); 
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Dental Pending','DP','Appointment_Register'); 
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'3B Pending','3B','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Case Sheet Pending','CSP','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Form 15 Pending','15','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From MO','MO','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From SMO','SMO','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From Commond IC','CIME','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From Commond Approver','CIMEA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From Commond IC','ICMB','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From Commond Approver','ICMBA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AHQ IC','HQMEI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AHQ IC','HQMBI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AHQ Peruse','HQMEA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AHQ Peruse','HQMBA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Complete','MEC','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Initiated','I','DENTAL_DETAILS');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending','P','DENTAL_DETAILS');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Approved','A','DENTAL_DETAILS');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending','P','INVESTIGATION_HEADER');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Complete','C','INVESTIGATION_HEADER');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending','P','INVESTIGATION_DETAILS');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Complete','C','INVESTIGATION_DETAILS');
insert into mas_status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From MO-1','MOMB1','Appointment_Register');
insert into mas_status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From MO-2','MOMB2','Appointment_Register');
insert into mas_status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From Presiding Officer','POMB','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AFRO IC','AFICMB','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Pending From AFRO Peruse','AFMBAA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'Complete','MBC','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'ME Observation under MA','MEOUMA','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'ME Observation under MO','MEOUMO','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'ME Observation under SMO','MEOUSMO','Appointment_Register');

Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'ME Observation under Command IC','MEOUCI','Appointment_Register');
Insert Into Mas_Status values(SEQ_MAS_STATUS.NEXTVAL,'ME Observation under Command Approver','MEOUCA','Appointment_Register');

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

Commit;
-------------------------------------------------------
// imported from mednet
CREATE TABLE MAS_RANK(
                Rank_Id         Number(10)      NOT NULL,
                Rank_Name       Varchar2(50)    NOT NULL,
                Rank_Code       Varchar2(20),
                Periority	Number(10),
                Status      	Varchar2(1)      NOT NULL,
		IafAc_RankId	varchar2(5),
                CONSTRAINT rank_pk PRIMARY KEY (Rank_Id)
                );
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (1,'Air Chif Mar','ACM',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (2,'CEO','MIAF',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (3,'CTO','AVM',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (4,'Director','AC',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (5,'MD','GC',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (6,'Product Manager','WGC',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (7,'Project Manager','Sqn Ldr',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (8,'Implementation Head','Flt Lt',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (9,'QA Head','Sub-Lt',3,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (10,'QC Head','MWO',2,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (11,'Marketing Head','WO',2,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (12,'Test 1','HFO',2,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (13,'Test 2','HFL',2,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (14,'Accountent','JWO',2,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (15,'Team Lead','SGT',1,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (16,'Senior Programmer','CPL',1,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (17,'Programmer','LA',1,'Y');
Insert into MAS_RANK (RANK_ID,RANK_NAME,RANK_CODE,PERIORITY,Status) values (18,'Junior Programmer','A',1,'Y');

Commit;
------------------------------------------------------
// imported from mednet
CREATE TABLE MAS_RELATION(
                Relation_Id     Number(10)      NOT NULL,
                Relation_Name   Varchar2(50)    NOT NULL,
                Relation_Code   Varchar2(20),
                Status       	Varchar2(1)     NOT NULL,
                CONSTRAINT relation_pk PRIMARY KEY (Relation_Id),
		CONSTRAINT MASRELATION_uk unique(Relation_Code)
                );
Insert Into MAS_RELATION Values(1,'Self','S','Y');
Insert Into MAS_RELATION Values(2,'Mother','M','Y');
Insert Into MAS_RELATION Values(3,'Father','F','Y');
Insert Into MAS_RELATION Values(4,'Wife','W','Y');
Insert Into MAS_RELATION Values(5,'Son 1','S1','Y');
Insert Into MAS_RELATION Values(6,'Daughter 1','D1','Y');
Insert Into MAS_RELATION Values(7,'Son 2','S2','Y');
Insert Into MAS_RELATION Values(8,'Daughter 2','D2','Y');
Commit;
------------------------------------------------------

CREATE SEQUENCE SEQ_MAS_HOSPITAL MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Mas_Hospital(
                Hospital_Id     Number(10)      NOT NULL,
                Hospital_Name   Varchar2(100)   NOT NULL,
                Hospital_Code	Varchar2(20),
                Hospital_Address VARCHAR2(100),
                Hospital_type	Char(2)			NOT NULL,
                Status       	Varchar2(1)      NOT NULL,
                Parent_Id       Number(10),
                Created_By      Number(10),
                Created_Date    Date default sysdate,
                Last_Chg_By     Number(10),
                Last_Chg_Date   Date default sysdate,
                CONSTRAINT hospital_pk PRIMARY KEY (Hospital_Id),
		CONSTRAINT mashospital_uk unique(Hospital_Name)
                );

Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Head Office','AHQ','Delhi','S ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Data Center','AFRO','Delhi','A ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Central Branch','CAC','Allahabad, Uttar Pradesh','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Eastern Branch','EAC','Shillong, Meghalaya','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Southern Branch','SAC','Thiruvananthapuram, Kerala','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'South Western Branch','SWAC','Gandhinagar, Gujarat','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Western Branch','WAC','New Delhi','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Training Branch','TC','Bangalore, Karnataka','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Maintenance Branch','MC','Nagpur, Maharashtra','C ',2,0,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Vedanta',null,'New Delhi','H ',2,7,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'AIIMS',null,'New Delhi','H ',2,7,1,sysdate,1,sysdate);
Insert into MAS_HOSPITAL (HOSPITAL_ID,HOSPITAL_NAME,HOSPITAL_CODE,HOSPITAL_ADDRESS,HOSPITAL_TYPE,Status,PARENT_ID,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_HOSPITAL.NEXTVAL,'Forits',null,'New Delhi','H ',2,7,1,sysdate,1,sysdate);
COMMIT;
-----------------------------------------------------------
// imported from iafac and mednet
CREATE SEQUENCE SEQ_MAS_UNIT MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Mas_Unit(
                Unit_Id			Number(10)      NOT NULL,
                Unit_Name           	Varchar2(100)   NOT NULL,
                Unit_Address		Varchar2(50),
		Hospital_Id		Number(10),
                Status           	Varchar2(1)     NOT NULL,
                Created_By          	Number(10),
                Created_Date        	Date default sysdate,
                Last_Chg_By         	Number(10),
                Last_Chg_Date       	Date default sysdate,
		IAFAC_Unit_Id 	    	varchar2(15),
		Unit_Code 	    	varchar2(15),
		MEDNET_UNIT_ID 		number(10,0),
		HIS_UNIT_ID 		number(10,0)
                CONSTRAINT unit_pk PRIMARY KEY (Unit_Id),
		CONSTRAINT unitHospital_fk FOREIGN KEY (Hospital_Id) REFERENCES Mas_Hospital(Hospital_Id)
                );
Insert Into Mas_Unit values(SEQ_MAS_UNIT.NEXTVAL,'Test Unit','Delhi','Y',1,sysdate,1,sysdate);
Commit;
-----------------------------------------------------------
// imported from mednet
Create Table Mas_Service(
				Service_Id			number(10)      NOT NULL,
				Service_Name		varchar2(20)    Not null,
				Service_Code		char(2)    		Not null,
				Status				varchar2(1)		Not null,
				CONSTRAINT Service_pk PRIMARY KEY (Service_Id),
				CONSTRAINT ServiceCode_uk UNIQUE (Service_Code)
				);
Insert Into Mas_Service values(1,'Air Force','01','Y');
Insert Into Mas_Service values(2,'Army','02','Y');
Insert Into Mas_Service values(3,'Navy','03','Y');
Commit;
-----------------------------------------------------------
// imported from mednet
 CREATE TABLE MAS_SERVICE_TYPE
   (	SERVICE_STATUS_ID NUMBER(*,0), 
	SERVICE_STATUS_CODE VARCHAR2(8 BYTE), 
	SERVICE_STATUS_NAME VARCHAR2(30 BYTE), 
	STATUS VARCHAR2(1 BYTE), 
	LAST_CHG_BY VARCHAR2(12 BYTE), 
	LAST_CHG_DATE DATE, 
	LAST_CHG_TIME VARCHAR2(10 BYTE),
	CONSTRAINT MAS_SERVICE_TYPE_pk PRIMARY KEY (SERVICE_STATUS_ID)
   );
Insert into MAS_SERVICE_TYPE (SERVICE_STATUS_ID,SERVICE_STATUS_CODE,SERVICE_STATUS_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME) values (1,'01','Serving','y','admin',to_date('14-02-11','DD-MM-RR'),'15:39:34');
Insert into MAS_SERVICE_TYPE (SERVICE_STATUS_ID,SERVICE_STATUS_CODE,SERVICE_STATUS_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME) values (2,'02','Ex Service','y','admin',to_date('14-02-11','DD-MM-RR'),'15:39:37');
Commit;
-----------------------------------------------------------
CREATE TABLE MAS_BRANCH_TRADE(
    	BT_ID               NUMBER(10,0),
	BT_CODE             VARCHAR2(15 BYTE), 
	BT_NAME             VARCHAR2(100 BYTE), 
    	AviationStatus      VARCHAR2(1 BYTE),
    	Stream              VARCHAR2(20 BYTE),
    	TradeGroup          VARCHAR2(1 BYTE),
    	TradeType           VARCHAR2(2 BYTE),
    	STATUS              VARCHAR2(1 BYTE),
	LAST_CHG_BY         NUMBER(10,0), 
	LAST_CHG_DATE       DATE,
    	IAFAC_TradeId       VARCHAR2(20 BYTE), 
	HIS_ID               NUMBER(10,0),
	MEDNET_ID               NUMBER(10,0),
	CONSTRAINT MAS_BRANCH_TRADE_pk PRIMARY KEY (BT_ID)
   );
-----------------------------------------------------------
CREATE SEQUENCE SEQ_PATIENT MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table Patient(
                Patient_Id          number(10)      NOT NULL,
                Patient_Name        varchar2(100)    Not null,
                Patient_HINNO       Varchar2(20)    Not Null,
                Patient_ServiceNo   varchar2(20)    Not null,
                Rank_Id         	number(10)      Not Null,
                Unit_Id      		number(10)      Not Null,
                Relation_Id     	number(10)      Not Null,
                Service_Id	    number(10)         Not Null,
                BT_ID    		Number(10)      Not Null,
                Patient_DOB         Date            Not Null,
                Patient_Gender      Char(2)         Not Null,
                SERVICE_STATUS_ID   number(10)    Not Null,
                Patient_DOC         date            Not Null,
                Patient_Address     varchar2(100),
                Patient_ContactNo   VARCHAR2(20),
                Status		       	VARCHAR2(1)		Not Null,
                Created_Date    	Date default sysdate,
                CONSTRAINT Patient_pk PRIMARY KEY (Patient_Id),
                CONSTRAINT PatientRank_fk FOREIGN KEY (Rank_Id) REFERENCES MAS_RANK(Rank_Id),
                CONSTRAINT PatientRelation_fk FOREIGN KEY (Relation_Id) REFERENCES MAS_RELATION(Relation_Id),
		CONSTRAINT PatientUnit_fk FOREIGN KEY (Unit_Id) REFERENCES Mas_Unit(Unit_Id),
		CONSTRAINT PatientService_fk FOREIGN KEY (Service_Id) REFERENCES Mas_Service(Service_Id),
		CONSTRAINT PatientService1_fk FOREIGN KEY (SERVICE_STATUS_ID) REFERENCES MAS_SERVICE_TYPE(SERVICE_STATUS_ID),
		CONSTRAINT PatientService2_fk FOREIGN KEY (BT_ID) REFERENCES MAS_BRANCH_TRADE(BT_ID),
                CONSTRAINT Patient_uk UNIQUE (Patient_HINNO)
                );
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'JKT','0205121520','12345',1,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'IAF','0205121521','67890',2,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'Shubham','1111111111','11111',3,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'Naveen','2222222222','22222',4,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'Narendra','3333333333','33333',5,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'Pramod','4444444444','44444',6,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
Insert into Patient VALUES(SEQ_PATIENT.NEXTVAL,'Pawan','5555555555','55555',7,1,1,'01',1,'03-Jul-1995','M','PERMANENT','01-Sep-2019','Rath','8896123286','Y',sysdate);
COMMIT;

-----------------------------------------------------------
CREATE SEQUENCE SEQ_MAS_ROLE MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Mas_Role(
                Role_Id         Number(10)      NOT NULL,
                Role_Name       Varchar2(100)   NOT NULL,
                Role_Code       Varchar2(20),
                Status       	Varchar2(1)      NOT NULL,
                Created_By      Number(10),
                Created_Date    Date default sysdate,
                Last_Chg_By     Number(10),
                Last_Chg_Date   Date default sysdate,
                CONSTRAINT role_pk PRIMARY KEY (Role_Id)
                );
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Medical Assistent','MA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Medical Officer','MO','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Dental Assistent','DA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Dental Officer','DO','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Commond ICME','CICME','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'HQ ICME','HICME','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'AFRO ICME','AICME','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Commond ME Approver','CMEA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'HQ ME Approver','HMEA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'AFRO ME Approver','AMEA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'SMO','SMO','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Super Admin','SA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Local Admin','LA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'PRESIDING OFFICER','PO','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'APPROVING AUTHORITY','AA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'PERUSING AUTHORITY','PA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Command IC Medical Board','CICMB','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Command AA Medical Board','CMBAA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'AFRO IC Medical Board','AFICMB','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'AFRO AA Medical Board','AFMBAA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'HQ IC Medical Board','HQICMB','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'HQ AA Medical Board','HQMBAA','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Medical Officer','MOMB1','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Medical Officer','MOMB2','Y',1,sysdate,1,sysdate);
Insert into MAS_ROLE (ROLE_ID,ROLE_NAME,ROLE_CODE,STATUS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) values (SEQ_MAS_ROLE.NEXTVAL,'Presiding Officer','POMB','Y',1,sysdate,1,sysdate);

COMMIT;
------------------------------------------------------------
CREATE SEQUENCE SEQ_USERS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE USERS(
                User_Id         Number(10)      NOT NULL,
                User_Name       Varchar2(50)    NOT NULL,
                Login_Name      Varchar2(20)    NOT NULL,
                Status		    Varchar2(1)      NOT NULL,
                email_address   Varchar2(30),
                PATIENT_ID NUMBER(10,0) NOT NULL,
                Created_By      Number(10),
                Created_Date    Date default sysdate,
                Last_Chg_By     Number(10),
                Last_Chg_Date   Date default sysdate,
                CONSTRAINT user_pk PRIMARY KEY (User_Id),
                CONSTRAINT user_fk FOREIGN KEY (PATIENT_ID) REFERENCES PATIENT(PATIENT_ID),
                CONSTRAINT userName_uk UNIQUE (User_Name)
                );
Insert into USERS (USER_ID,USER_NAME,LOGIN_NAME,Status,PATIENT_ID,EMAIL_ADDRESS,CREATED_BY,CREATED_DATE,LAST_CHG_BY,LAST_CHG_DATE) 
values (SEQ_USERS.nextval,'JKT','JKT','Y',1,'jktuser@jkt.com',1,sysdate,1,sysdate);
COMMIT;
--------------------------------------------------------------
CREATE SEQUENCE SEQ_USER_LOG MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE USER_LOG(
                UserLog_Id     		Number(10)      NOT NULL,
                User_Id             Number(10)      NOT NULL,
                Ip_Address         	Varchar2(15)    NOT NULL,
                isLoggedIn          char(1) default 'N'    	NOT NULL,
                Refresh_Token		CLOB,
                Logged_InTime       Date default sysdate,
                Logged_OutTime      Date default sysdate,
                CONSTRAINT userLog_pk PRIMARY KEY (UserLog_Id),
                CONSTRAINT userLog_fk FOREIGN KEY (User_Id) REFERENCES USERS(User_Id),
                CONSTRAINT userLog_uk UNIQUE (User_Id)
                );
--------------------------------------------------------------
CREATE SEQUENCE SEQ_USER_HOSPITALS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE User_Hospitals(
                UserHospital_Id     Number(10)      NOT NULL,
                User_Id             Number(10)      NOT NULL,
                Hospital_Id         Number(10)      NOT NULL,
                Status           	Varchar2(1)     NOT NULL,
                Created_By          Number(10),
                Created_Date        Date default sysdate,
                Last_Chg_By         Number(10),
                Last_Chg_Date       Date default sysdate,
                CONSTRAINT userHospitals_pk PRIMARY KEY (UserHospital_Id),
                CONSTRAINT userHospitalUser_fk FOREIGN KEY (User_Id) REFERENCES USERS(User_Id),
                CONSTRAINT userHospitalHospital_fk FOREIGN KEY (Hospital_Id) REFERENCES Mas_Hospital(Hospital_Id)
                );
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,3,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,4,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,5,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,6,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,8,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,9,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,1,12,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,2,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,3,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,4,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,5,10,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,9,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,10,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,11,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,12,7,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,13,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,14,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,15,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,16,2,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,17,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,18,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,19,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals 
VALUES(SEQ_USER_HOSPITALS.NEXTVAL,20,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,21,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,25,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,26,10,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,31,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,32,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,33,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,34,7,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,35,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,36,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,37,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,38,2,'Y',1,sysdate,1,sysdate);

Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,39,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,40,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,41,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Hospitals VALUES(SEQ_USER_HOSPITALS.NEXTVAL,42,1,'Y',1,sysdate,1,sysdate);
COMMIT;
----------------------------------------------------------------
CREATE SEQUENCE SEQ_USER_ROLES MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE User_Roles(
                UserRole_Id         Number(10)  NOT NULL,
                User_Id             Number(10)  NOT NULL,
                Role_Id             Number(10)  NOT NULL,
                Hospital_Id         Number(10)  NOT NULL,
                Status           	Varchar2(1) NOT NULL,
                Created_By          Number(10),
                Created_Date        Date default sysdate,
                Last_Chg_By         Number(10),
                Last_Chg_Date       Date default sysdate,
                CONSTRAINT userRoles_pk PRIMARY KEY (UserRole_Id),
                CONSTRAINT userRolesUser_fk FOREIGN KEY (User_Id) REFERENCES USERS(User_Id),
                CONSTRAINT userRolesRole_fk FOREIGN KEY (Role_Id) REFERENCES Mas_Role(Role_Id),
                CONSTRAINT userRolesHospital_fk FOREIGN KEY (Hospital_Id) REFERENCES Mas_Hospital(Hospital_Id)
                );
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,1,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,2,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,3,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,4,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,5,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,6,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,7,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,8,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,9,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,10,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,11,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,12,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,13,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,14,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,15,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,16,10,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,1,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,2,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,3,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,4,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,5,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,6,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,7,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,8,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,9,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,10,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,11,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,12,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,13,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,14,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,15,11,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,16,11,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,1,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,2,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,3,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,4,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,5,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,6,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,7,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,8,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,9,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,10,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,11,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,12,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,13,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,14,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,15,12,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,1,16,12,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,2,1,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,3,2,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,4,3,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,5,4,10,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,9,6,7,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,13,6,2,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,17,6,1,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,10,15,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,11,15,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,12,15,7,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,14,15,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,15,15,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,16,15,2,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,18,15,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,19,15,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles
VALUES(SEQ_USER_ROLES.NEXTVAL,20,15,1,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,21,17,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,25,18,10,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,26,19,10,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,31,20,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,32,21,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,33,21,7,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,34,21,7,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,35,22,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,36,23,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,37,23,2,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,38,23,2,'Y',1,sysdate,1,sysdate);

Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,39,24,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,40,24,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,41,24,1,'Y',1,sysdate,1,sysdate);
Insert Into User_Roles VALUES(SEQ_USER_ROLES.NEXTVAL,42,24,1,'Y',1,sysdate,1,sysdate);

COMMIT;
-------------------------------------------------------------------
CREATE TABLE Mas_Occation(
                Occation_Id         Number(10)      NOT NULL,
                Occation_Name       VARCHAR2(20)    NOT NULL,
                Occation_Code       Char(2)         NOT NULL,
                Occation_Type       Char(2)         NOT NULL,
                Periority			Number(10)		NOT NULL,
                Status           	VARCHAR2(1)      NOT NULL,
                CONSTRAINT Occation_pk PRIMARY KEY (Occation_Id)
                );
Insert Into Mas_Occation Values(1,'Annual','A','ME',1,'Y');
Insert Into Mas_Occation Values(2,'Half Yearly','HY','MB',2,'Y');
Insert Into Mas_Occation Values(3,'Annual','A','MB',3,'Y');
Insert Into Mas_Occation Values(4,'Half Yearly','HY','ME',4,'Y');
COMMIT;
-------------------------------------------------------------------
CREATE SEQUENCE SEQ_APPOINTMENT_REGISTER MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Appointment_Register(
                Appointment_Id          Number(10)      NOT NULL,
		Patient_Id				Number(10)      NOT NULL,
                Appointment_Type        Char(2)         NOT NULL,
                Occation_Id             Number(10)      NOT NULL,
                Appointment_Date        Date            Not NULL,
                Approved_Date           Date,
                Approved_By             Varchar2(20),
                Status_Id               Number(10)      Not Null,
                Hospital_Id             Number(10)      NOT NULL,
                Is_Opinion		Char(1)	default 0	not null,
		CATEGORY_ID             NUMBER(10,0),
		IsPermanent 		char(1) default 0,
		Dis_Period_In_Weeks 	Number(10),
                Created_Date            Date default sysdate,
                Created_By              Number(10),
		PERUSING_DATE		Date ,
                CONSTRAINT Appointment_pk PRIMARY KEY (Appointment_Id),
                CONSTRAINT AppointmentOccation_fk FOREIGN KEY (Occation_Id) REFERENCES Mas_Occation(Occation_Id),
                CONSTRAINT AppointmentStatus_fk FOREIGN KEY (Status_Id) REFERENCES Mas_Status(Status_Id),
                CONSTRAINT AppointmentPatient_fk FOREIGN KEY (Patient_Id) REFERENCES PATIENT(Patient_Id),
                CONSTRAINT AppointmentHospital_fk FOREIGN KEY (Hospital_Id) REFERENCES Mas_Hospital(Hospital_Id),
		CONSTRAINT Appointment1_FK FOREIGN KEY (CATEGORY_ID) REFERENCES CATEGORY(CATEGORY_ID)
                );

---------------------------------------------------------------------
CREATE SEQUENCE SEQ_DENTAL_DETAILS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE DENTAL_DETAILS(
                DENTAL_ID                       NUMBER(10,0)    NOT NULL,
                Appointment_Id                  NUMBER(10)      NOT NULL,
                Patient_Id                      NUMBER(10)      NOT NULL,
                Total_No_of_Teeth               NUMBER(10),
                Total_No_of_Defective_Teeth     NUMBER(10),
                Total_No_of_Dental_Points       NUMBER(10),
                Total_Missing                   NUMBER(10),
                Total_Unsaveable                NUMBER(10),
                Condition_of_Gums               Varchar2(50),
                Remarks                         Varchar2(50),
                MEDICAL_OFFICERID               Number(10),
				dental_hospital_id 		NUMBER(10),
                Status_Id                       number(10)      NOT NULL,
                Created_By                      Number(10),
                Created_Date                    Date default sysdate,
                Last_Chg_By                     Number(10),
                Last_Chg_Date                   Date default sysdate,
                CONSTRAINT Dental_pk PRIMARY KEY (DENTAL_ID),
                CONSTRAINT DentalAppointment_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
                CONSTRAINT DentalStatus_fk FOREIGN KEY (Status_Id) REFERENCES Mas_Status(Status_Id),
                CONSTRAINT DENTALPATIENT_FK FOREIGN KEY (Patient_Id) REFERENCES PATIENT(Patient_Id),
				CONSTRAINT DENTALHospital_FK FOREIGN KEY (dental_hospital_id) REFERENCES mas_hospital(hospital_id),
                CONSTRAINT DentalAppointment_uk UNIQUE (Appointment_Id)
                );
---------------------------------------------------------------------
CREATE SEQUENCE SEQ_DENTAL_MISSING_TEETH_DTL MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Dental_Missing_Teeth_Dtl (
   MT_ID        NUMBER(10,0)    NOT NULL,
   DENTAL_ID    NUMBER(10,0)    NOT NULL,
   UR_1         Char(1) default 'N',
   UR_2         Char(1) default 'N',
   UR_3         Char(1) default 'N',
   UR_4         Char(1) default 'N',
   UR_5         Char(1) default 'N',
   UR_6         Char(1) default 'N',
   UR_7         Char(1) default 'N',
   UR_8         Char(1) default 'N',
   
   UL_1         Char(1) default 'N',
   UL_2         Char(1) default 'N',
   UL_3         Char(1) default 'N',
   UL_4         Char(1) default 'N',
   UL_5         Char(1) default 'N',
   UL_6         Char(1) default 'N',
   UL_7         Char(1) default 'N',
   UL_8         Char(1) default 'N',
   
   LL_1         Char(1) default 'N',
   LL_2         Char(1) default 'N',
   LL_3         Char(1) default 'N',
   LL_4         Char(1) default 'N',
   LL_5         Char(1) default 'N',
   LL_6         Char(1) default 'N',
   LL_7         Char(1) default 'N',
   LL_8         Char(1) default 'N',
   
   LR_1         Char(1) default 'N',
   LR_2         Char(1) default 'N',
   LR_3         Char(1) default 'N',
   LR_4         Char(1) default 'N',
   LR_5         Char(1) default 'N',
   LR_6         Char(1) default 'N',
   LR_7         Char(1) default 'N',
   LR_8         Char(1) default 'N',
   CONSTRAINT DentalMissingTeeth_pk PRIMARY KEY (MT_ID),
   CONSTRAINT DentalMissingTeeth_fk FOREIGN KEY (DENTAL_ID) REFERENCES dental_details (DENTAL_ID),
   CONSTRAINT DentalMissingTeeth_uk UNIQUE (DENTAL_ID)
    );
    
---------------------------------------------------------------------
CREATE SEQUENCE SEQ_DENTAL_UNSAVE_TEETH_DTL MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Dental_Unsaveable_Teeth_Dtl (
   UT_ID        NUMBER(10,0)    NOT NULL,
   DENTAL_ID    NUMBER(10,0)    NOT NULL,
   UR_1         Char(1) default 'N',
   UR_2         Char(1) default 'N',
   UR_3         Char(1) default 'N',
   UR_4         Char(1) default 'N',
   UR_5         Char(1) default 'N',
   UR_6         Char(1) default 'N',
   UR_7         Char(1) default 'N',
   UR_8         Char(1) default 'N',
   
   UL_1         Char(1) default 'N',
   UL_2         Char(1) default 'N',
   UL_3         Char(1) default 'N',
   UL_4         Char(1) default 'N',
   UL_5         Char(1) default 'N',
   UL_6         Char(1) default 'N',
   UL_7         Char(1) default 'N',
   UL_8         Char(1) default 'N',
   
   LL_1         Char(1) default 'N',
   LL_2         Char(1) default 'N',
   LL_3         Char(1) default 'N',
   LL_4         Char(1) default 'N',
   LL_5         Char(1) default 'N',
   LL_6         Char(1) default 'N',
   LL_7         Char(1) default 'N',
   LL_8         Char(1) default 'N',
   
   LR_1         Char(1) default 'N',
   LR_2         Char(1) default 'N',
   LR_3         Char(1) default 'N',
   LR_4         Char(1) default 'N',
   LR_5         Char(1) default 'N',
   LR_6         Char(1) default 'N',
   LR_7         Char(1) default 'N',
   LR_8         Char(1) default 'N',
   CONSTRAINT DentalUnsaveableTeeth_pk PRIMARY KEY (UT_ID),
   CONSTRAINT DentalUnsaveableTeeth_fk FOREIGN KEY (DENTAL_ID) REFERENCES dental_details (DENTAL_ID),
   CONSTRAINT DentalUnsaveableTeeth_uk UNIQUE (DENTAL_ID)
    );
---------------------------------------------------------------------
CREATE SEQUENCE SEQ_MAS_INVESTIGATION MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE MAS_INVESTIGATION (
    INVESTIGATION_ID NUMBER(10,0) NOT NULL ENABLE, 
    INVESTIGATION_NAME VARCHAR2(100 BYTE), 
    STATUS VARCHAR2(1 CHAR), 
    UOM_ID NUMBER(10,0), 
    CONFIDENTIAL VARCHAR2(1 CHAR), 
    APPEAR_IN_DISCHARGE_SUMMARY VARCHAR2(1 CHAR), 
    INVESTIGATION_TYPE VARCHAR2(1 CHAR), 
    MULTIPLE_RESULTS VARCHAR2(1 CHAR), 
    QUANTITY VARCHAR2(10 CHAR), 
    CHARGE_CODE_ID NUMBER(10,0), 
    SAMPLE_ID NUMBER(10,0), 
    NORMAL_VALUE VARCHAR2(20 CHAR), 
    LAST_CHG_BY VARCHAR2(12 CHAR), 
    LAST_CHG_DATE DATE default sysdate, 
    LAST_CHG_TIME VARCHAR2(10 CHAR), 
    MAIN_CHARGECODE_ID NUMBER(10,0), 
    SUB_CHARGECODE_ID NUMBER(10,0), 
    APPOINTMENT_REQUIRED VARCHAR2(1 CHAR), 
    EQUIPMENT_ID NUMBER(10,0), 
    MIN_NORMAL_VALUE VARCHAR2(10 CHAR), 
    MAX_NORMAL_VALUE VARCHAR2(10 CHAR), 
    COLLECTION_ID NUMBER(10,0), 
    TEST_ORDER_NO NUMBER(10,0), 
    Number_OR_STRING VARCHAR2(1 CHAR), 
    BLOOD_BANK_SCREEN_TEST VARCHAR2(1 CHAR), 
    BLOOD_REACTION_TEST VARCHAR2(1 CHAR), 
    INSTRUCTIONS VARCHAR2(1500 CHAR), 
    REPORT_TYPE_ID VARCHAR2(6 CHAR), 
    SUMMARY_TYPE_ID VARCHAR2(6 CHAR), 
    BLD_BANK_GROUPING_TEST VARCHAR2(10 BYTE), 
    CRITICAL_MAX_VALUE VARCHAR2(10 CHAR), 
    CRITICAL_MIN_VALUE VARCHAR2(10 CHAR), 
    SHORT_NAME VARCHAR2(100 BYTE), 
    TEST_SEQUENCE NUMBER(*,0), 
    CONSTRAINT masInvestigation_pk PRIMARY KEY (INVESTIGATION_ID)
   );

Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR-BL (Hexokinase Method)','y',14,'n','n','s',null,' ',742,1,null,'admin',to_date('10-SEP-11','DD-MON-RR'),' ',2,1,null,null,'90','140',14,1120,'N','n','n',' ','B02',null,null,null,null,'Sugar -BL',4);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR-AL (Hexokinase Method)','y',14,'n','n','s',null,' ',743,1,null,'admin',to_date('10-SEP-11','DD-MON-RR'),' ',2,1,null,null,'90','140',14,1121,'N','n','n',' ','B02',null,null,null,null,'Sugar -AL',5);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR-BD (Hexokinase Method)','y',14,'n','n','s',null,' ',744,1,null,'admin',to_date('10-SEP-11','DD-MON-RR'),' ',2,1,null,null,'90','140',14,1122,'N','n','n',' ','B02',null,null,null,null,'Sugar -BD',6);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR-AD (Hexokinase Method)','y',14,'n','n','s',null,' ',745,1,null,'admin',to_date('10-SEP-11','DD-MON-RR'),' ',2,1,null,null,'90','140',14,1123,'N','n','n',' ','B02',null,null,null,null,'Sugar -AD',7);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'URINE MICROALBUMIN(PETINIA)','y',8,'n','n','s','n',' ',754,2,null,null,to_date('08-MAY-19','DD-MON-RR'),'08:36:05',2,1,null,null,'2','20',3,91,'S','n','n',' ',null,null,'n',null,null,'Urine Micro Albumin',43);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Pleural Fluid - Bio Chemistry','n',null,'n',' ','m','y','1',766,8,null,' ',to_date('15-JUN-12','DD-MON-RR'),'15:30:29',2,1,null,null,null,null,2,1136,'S','n','n',' ',null,null,null,null,null,'Pleural Fluid Bio',null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Ascitic Fluid - Biochemistry','n',null,'n','n','m','y','1',767,8,null,'admin',to_date('04-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1137,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CAPD Fluid - Biochemistry','n',null,'n',' ','m','y','1',768,8,null,' ',to_date('07-JAN-12','DD-MON-RR'),'11:30:56',2,1,null,null,null,null,2,1138,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Peritoneal Fluid-Biochemistry','n',null,'n','n','m','y','1',769,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1139,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Synovial Fluid - Biochemistry','n',null,'n','n','m','y','1',770,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1140,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Pericardial Fluid - Biochem','n',null,'n','n','m','y','1',771,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1141,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CAPD Urea - Sugar','n',7,'n',' ','m','y','1',772,8,null,' ',to_date('07-JAN-12','DD-MON-RR'),'11:40:15',2,1,null,null,null,null,2,1142,'S','n','n',' ',null,null,null,null,null,'CAPD Urea Sugar',55);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Drain Fluid Amylase','n',11,'n',' ','m','y','1',773,8,null,' ',to_date('07-JAN-12','DD-MON-RR'),'11:44:59',2,1,null,null,null,null,2,1143,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine 24 Hrs Protien Excretion','n',14,'n','n','m','y','1',774,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'08:43:30',2,1,null,null,null,null,2,1114,'S','n','n',' ',null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Electrolytes','y',null,'n','n','m','y','1',775,2,null,null,to_date('21-NOV-17','DD-MON-RR'),'09:42:42',2,1,null,null,null,null,2,1113,'S','n','n',' ',null,null,null,null,null,'Spot Urine Electrolytes',35);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Amylase (CNP-G3)','y',34,'n','n','s','y','1',776,2,null,null,to_date('05-DEC-18','DD-MON-RR'),'12:45:36',2,1,null,null,'17','590',2,1112,'S','n','n',' ',null,null,'n',null,null,'Spot Urine Amylase',36);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Calcium -Arsenaso-3','y',14,'n','n','s','y','1',777,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'09:08:40',2,1,null,null,'0.9','37',2,1111,'N','n','n',' ',null,null,'n',null,null,'Spot Urine Cal-Arsenaso',37);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CSF - ADA','n',11,'n','n','m','y','1',778,12,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1144,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Ascitic fluid ADA','n',null,'n','n','m','y','1',779,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1145,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Pleural fluid ADA','n',null,'n','n','m','y','1',780,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1146,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Peritoneal fluid ADA','n',null,'n','n','m','y','1',781,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1147,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Synovial fluid ADA','n',null,'n','n','m','y','1',782,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1148,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Pericardial fluid ADA','n',11,'n','n','m','y','1',783,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1149,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'BAL ADA','y',null,'n','n','m','y','1',784,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1150,'S','n','n',' ',null,null,null,null,null,'BAL ADA',56);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'BAL Biochemistry','y',null,'n','n','m','y','1',785,8,null,'admin',to_date('07-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1151,'S','n','n',' ',null,null,null,null,null,'BAL Biochemistry',57);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Protein Creat ratio','y',null,'n','n','m','y','1',792,2,null,null,to_date('20-NOV-17','DD-MON-RR'),'16:25:40',2,1,null,null,null,null,3,1425,'S','n','n',' ',null,'HB01','n',null,null,'Spot Urine Protein Creat Ration',39);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'ORAL GTT','n',null,'n','n','m','y','1',793,null,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:29:56',2,1,null,null,null,null,14,1426,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Peritoneal Fluid Amylase','n',11,'n','n','m','y','1',795,null,null,'admin',to_date('23-JAN-12','DD-MON-RR'),' ',2,1,null,null,null,null,2,1428,'N','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CRP Quantative','n',8,'n',' ','s',null,'1',796,1,null,' ',to_date('28-MAR-16','DD-MON-RR'),'13:05:22',2,1,null,null,'0','10',2,1429,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'RA Factor Quantitative','n',6,'n','n','s',null,'1',797,1,null,'admin',to_date('31-JAN-12','DD-MON-RR'),' ',2,1,null,null,'0','20',2,1430,'S','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'ASO Quantitative','n',23,'n','n','s',null,'1',798,1,null,'admin',to_date('08-FEB-12','DD-MON-RR'),' ',2,1,null,null,'0','200',2,1431,'N','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR F (Hexokinase Method)','y',14,'n','n','s',null,' ',178,22,null,'039011',to_date('10-MAR-20','DD-MON-RR'),'08:00:35',2,1,null,null,'70','100',14,1,'N','n','n',null,'B01','HB01','n',null,null,'Sugar F',1);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR PP (Hexokinase Method)','y',14,'n','n','s',null,' ',179,22,null,null,to_date('15-FEB-19','DD-MON-RR'),'08:07:36',2,1,null,null,'90','140',14,2,'N','n','n',null,'B01',null,'n',null,null,'Sugar PP',2);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SUGAR R (Hexokinase Method)','y',14,'n','n','s',null,null,180,22,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:50:41',2,1,null,null,'90','140',14,3,'N','n','n',null,'B01',null,'n',null,null,'Sugar R',3);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'BUN (Urease GLDH Kinetic)','y',7,'n','n','s',null,' ',181,10,null,null,to_date('17-SEP-19','DD-MON-RR'),'13:49:55',2,1,null,null,'8','23',7,4,'N','n','n',' ','B01','HB01','n',null,null,'BUN',28);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CREATININE (Jaffes Kinetic)','y',7,'n','n','m','y',' ',182,10,null,null,to_date('04-FEB-19','DD-MON-RR'),'12:59:06',2,1,null,null,null,null,7,5,'N','n','n',' ','B01','HB01','n',null,null,'Creatinine',29);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SODIUM (ISE Method)','y',39,'n','n','s',null,' ',183,10,null,null,to_date('21-FEB-18','DD-MON-RR'),'09:06:19',2,1,null,null,'136','142',7,6,'N','n','n',' ','B01','HB01','n',null,null,'Sodium',30);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'POTASSIUM (ISE Method)','y',39,'n','n','m','y',' ',184,10,null,null,to_date('05-FEB-19','DD-MON-RR'),'12:22:31',2,1,null,null,null,null,7,7,'N','n','n',null,'B01','HB01','n',null,null,'Potasium',31);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CHLORIDE (ISE Method)','y',39,'n','n','s',null,' ',185,10,null,null,to_date('21-FEB-18','DD-MON-RR'),'09:07:25',2,1,null,null,'95','103',7,8,'N','n','n',null,'B01','HB01','n',null,null,'Chloride',32);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'TOTAL CHOLESTEROL(Est-Oxidase)','y',7,'n','n','s',null,' ',186,10,null,'33131',to_date('16-NOV-19','DD-MON-RR'),'09:43:18',2,1,null,null,'150','200',7,10,'N','n','n',' ','B01',null,'n',null,null,'Total Cholesterol',10);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'URIC ACID (Uricase Method)','y',7,'n','n','m','y',' ',187,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:58:38',2,1,null,null,null,null,7,15,'N','n','n',null,'B01',null,'n',null,null,'Uric Acid',33);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'BILIRUBIN TOTAL (Diazo Method)','y',7,'n','n','s',null,' ',188,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:32:48',2,1,null,null,'0.1','1.2',7,16,'N','n','n',' ','B01','HB01','n',null,null,'Bil. Total',15);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'BILIRUBIN DIRECT(Diazo Method)','y',7,'n','n','s',null,' ',189,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:33:17',2,1,null,null,'0.0','0.3',7,17,'N','n','n',' ','B01','HB01','n',null,null,'Bil. Direct',16);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'PROTEINS (Biuret Method)','y',15,'n','n','s',null,' ',190,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:38:56',2,1,null,null,'6','7.8',7,18,'S','n','n',null,'B01',null,'n',null,null,'Proteins',17);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'ALBUMIN (BCP Method)','y',15,'n','n','s',null,' ',191,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:28:11',2,1,null,null,'3.2','5.6',7,19,'S','n','n',null,'B01',null,'n',null,null,'Albumin',18);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'GLOBULIN','y',10,'n','n','m','y',' ',192,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:40:16',2,1,null,null,null,null,7,20,'S','n','n',null,'B01',null,'n',null,null,'Globulin',19);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'AG RATIO','y',null,'n','n','s',null,' ',193,10,null,'039011',to_date('05-MAR-20','DD-MON-RR'),'10:20:26',2,1,null,null,null,null,7,21,'S','n','n',null,null,null,'n',null,null,'AG Ratio',20);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SGOT (IFCC Method)','y',11,'n','n','s',null,' ',194,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:10:46',2,1,null,null,'5','40',7,22,'N','n','n',null,'B01','HB01','n',null,null,'SGOT',21);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'SGPT (IFCC Method)','y',11,'n','n','s',null,' ',195,10,null,null,to_date('07-FEB-19','DD-MON-RR'),'12:25:54',2,1,null,null,'16','63',7,23,'N','n','n',null,'B01','HB01','n',null,null,'SGPT',22);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'ALKALINE PHOSPHATASE (IFCC)','y',11,'n','n','s',null,' ',196,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:38:17',2,1,null,null,'44','147',7,24,'S','n','n',' ','B01',null,'n',null,null,'Alk Phosp',23);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'TOTAL CHOLESTEROL','n',11,'n',' ','s',null,' ',186,10,null,null,to_date('29-DEC-17','DD-MON-RR'),'13:52:12',2,1,null,null,'0','5',7,25,'N','n','n',' ',null,null,null,null,null,'Total Cholesterol',null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'AMYLASE (CNP-G3 Method)','y',11,'n','n','s',null,' ',198,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:29:16',2,1,null,null,'30','220',7,27,'S','n','n',' ','B01',null,'n',null,null,'Amylase',26);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'LIPASE','y',11,'n',' ','s',null,' ',199,10,null,' ',to_date('23-FEB-09','DD-MON-RR'),'08:52:00',2,1,null,null,'0','200',7,28,'N',null,null,null,'B01',null,null,null,null,'Lipase',27);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CALCIUM (OCPC Method)','y',14,'n','n','s',null,' ',200,10,null,null,to_date('21-FEB-18','DD-MON-RR'),'09:08:50',2,1,null,null,'9.2','11.0',7,9,'N','n','n',' ','B01',null,'n',null,null,'Calcium',44);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'INORGANIC PHOSPHATE','y',7,'n','n','s',null,' ',201,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:27:02',2,1,null,null,'2.5','4.5',7,29,'N','n','n',null,'B01',null,'n',null,null,'Inorganic Phosp',46);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'IRON-Chromophore Ferene Method','y',12,'n','n','m','y',' ',202,10,null,null,to_date('02-JAN-18','DD-MON-RR'),'11:52:03',2,1,null,null,null,null,7,30,'N','n','n',' ','B01',null,'n',null,null,'Iron ',49);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'TIBC','y',12,'n','n','s',null,' ',203,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:56:24',2,1,null,null,'250','410',7,31,'S','n','n',' ','B01',null,'n',null,null,'TIBC',50);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'LDH','y',11,'n','n','m','y',' ',204,10,null,null,to_date('02-JAN-18','DD-MON-RR'),'11:52:35',2,1,null,null,null,null,7,32,'N','n','n',null,'B01',null,'n',null,null,'LDH',24);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CPK (IFCC Method)','y',11,'n','n','m','y',' ',205,10,null,null,to_date('02-JAN-18','DD-MON-RR'),'11:53:24',2,1,null,null,null,null,7,33,'N','n','n',null,'B01',null,'n',null,null,'CPK',52);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CK-MB (CK-MB Immunoinhibition)','y',11,'n','n','s',null,' ',206,10,null,'33131',to_date('11-NOV-19','DD-MON-RR'),'12:44:45',2,1,null,null,'7','25',7,34,'S','n','n',' ','B01',null,'n',null,null,'CK-MB',53);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'GCT','y',14,'n',' ','s',null,' ',207,22,null,' ',to_date('13-APR-09','DD-MON-RR'),'16:29:59',2,1,null,null,'15','85',14,36,'N',null,null,null,'B02',null,null,null,null,'GCT',54);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'MAGNESIUM','y',7,'n','n','s',null,' ',208,10,null,null,to_date('30-DEC-17','DD-MON-RR'),'10:10:00',2,1,null,null,'1.3','2.1',7,35,'N','n','n',null,'B01',null,'n',null,null,'Magnesium',48);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CHOLESTEROL(Chol Est-Chol Oxi)','y',7,'n',' ','s',null,' ',186,10,null,null,to_date('19-NOV-19','DD-MON-RR'),'10:55:56',2,1,null,null,'110','200',7,12,'N','n','n',' ',null,null,null,null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'TRIGLYCERIDE (LPL-GK-POD)','y',14,'n','n','s',null,' ',210,10,null,'33131',to_date('16-NOV-19','DD-MON-RR'),'09:27:49',2,1,null,null,'26','150',7,11,'N','n','n',null,'B01',null,'n',null,null,'Triglyceride',11);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'HDL (PEG-Chol Est Chol Oxi)','y',7,'n','n','s',null,' ',211,10,null,'33131',to_date('16-NOV-19','DD-MON-RR'),'09:59:24',2,1,null,null,'35','70',7,43,'N','n','n',null,'B01',null,'n',null,null,'HDL',12);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'LDL (Calculated)','y',7,'n','n','s',null,' ',212,10,null,'33131',to_date('19-NOV-19','DD-MON-RR'),'10:52:50',2,1,null,null,'20','100',7,14,'N','n','n',' ','B01',null,'n',null,null,'LDL',13);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'CSF Biochemistry','y',null,'n','n','m','y',' ',213,12,null,null,to_date('29-JAN-18','DD-MON-RR'),'11:09:15',2,1,null,null,null,null,2,42,'S','n','n',' ',null,null,'n',null,null,'CSF Biochemistry',58);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine 24 Hrs Bio-Chemistry','y',14,'n','n','m','y',' ',214,2,null,null,to_date('08-OCT-18','DD-MON-RR'),'10:30:29',2,1,null,null,'0','1',3,41,'N','n','n',null,null,null,'n',null,null,'Urine 24 H Bio',41);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine Biochemistry','n',null,'n','n','s','y',' ',215,2,null,null,to_date('03-FEB-17','DD-MON-RR'),'12:32:14',2,1,null,null,null,null,null,40,'N','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Body fluid Biochemistry','y',null,'n',' ','m','y',' ',216,8,null,null,to_date('29-JAN-18','DD-MON-RR'),'11:04:26',2,1,null,null,null,null,2,39,'N',null,null,null,null,null,null,null,null,'Body Fluid Bio',59);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'VLDL','y',14,'n',' ','s',null,' ',217,10,null,' ',to_date('05-NOV-11','DD-MON-RR'),'08:26:36',2,1,null,null,'5','34',7,13,'N','n','n',' ','B01',null,null,null,null,'VLDL',14);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'GGT (IFCC Method)','y',11,'n','n','s',null,' ',218,10,null,null,to_date('07-FEB-19','DD-MON-RR'),'12:26:07',2,1,null,null,'18','60',7,26,'N','n','n',' ','B01',null,'n',null,null,'GGT',25);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'OGTT','y',14,'n','n','m','y',' ',219,1,null,null,to_date('07-AUG-17','DD-MON-RR'),'09:47:47',2,1,null,null,null,null,null,38,'S','n','n',null,'B02',null,'n',null,null,'OGTT',8);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Hb A1C (HPLC-ION Exchange)','y',17,'n','n','s',null,' ',220,4,null,null,to_date('30-DEC-17','DD-MON-RR'),'09:51:35',2,1,null,null,'4.0','5.6',1,37,'N','n','n',null,null,null,'n',null,null,'Hb A1C',9);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Ionised Calcium','y',39,'n','n','s',null,' ',221,10,null,null,to_date('21-FEB-18','DD-MON-RR'),'13:05:11',2,1,null,null,'1.0','1.2',2,1347,'S','n','n',' ',null,null,'n',null,null,'Ionised Calcium',45);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine 24 Hrs Electrolytes-ISE','n',null,'n','n','m','y','1',1221,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'08:32:29',2,1,null,null,null,null,3,1921,'S','n','n',null,null,null,'n',null,null,'Urine 24H Electrolyte',null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine-creatinine','n',14,'n','n','s',null,'1',1242,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'09:15:20',2,1,null,null,'20','390',3,1942,'S','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'LITHIUM (ISE Method)','y',39,'n','n','m','y',null,1233,10,null,null,to_date('21-FEB-18','DD-MON-RR'),'09:07:42',2,1,null,null,null,null,7,1933,'S','n','n',null,null,null,'n',null,null,'Lithium ',47);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Uric Acid','y',14,'n','n','s',null,'1',1239,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'09:13:08',2,1,null,null,'6','114',3,1939,'S','n','n',null,null,null,'n',null,null,'Spot Urine Uric Acid',38);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'LDL DIRECT','n',14,'n','n','s',null,'2',1329,1,null,'712335',to_date('08-NOV-19','DD-MON-RR'),null,2,1,null,null,'0','120',2,2029,'N','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Phosp(UV Molybdate)','y',14,'n','n','s',null,'1',1240,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'09:13:26',2,1,null,null,'6','189',3,1940,'N','n','n',null,null,null,'n',null,null,'Spot Urine Phosp',40);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'UIBC (Chromogen Ferrozine)','y',2,'n','n','s',null,'1',916,10,null,'admin',to_date('15-FEB-17','DD-MON-RR'),null,2,1,null,null,null,null,null,1616,'S','n','n',null,null,null,'n',null,null,'UIBC',51);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'UREA','y',null,'n','n','s',null,'1',901,10,null,null,to_date('07-SEP-19','DD-MON-RR'),'22:23:02',2,1,null,null,'10','42',null,1601,'N','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine Calcium (ISE Method)','n',14,'n','n','s',null,'1',1241,2,null,'admin',to_date('25-JAN-18','DD-MON-RR'),null,2,1,null,null,null,null,3,1941,'S','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Urine 24 hrs protein excretion','y',null,'n','n','m','y','1',1310,2,null,'admin',to_date('26-NOV-18','DD-MON-RR'),null,2,1,null,null,null,null,3,2010,'S','n','n',null,null,null,'n',null,null,'Urine 24 H Protien',42);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'HDL DIRECT','n',14,'n','n','s',null,'2',1330,1,null,'712335',to_date('08-NOV-19','DD-MON-RR'),null,2,1,null,null,'0','80',2,2030,'N','n','n',null,null,null,'n',null,null,null,null);
Insert into MAS_INVESTIGATION (INVESTIGATION_ID,INVESTIGATION_NAME,STATUS,UOM_ID,CONFIDENTIAL,APPEAR_IN_DISCHARGE_SUMMARY,INVESTIGATION_TYPE,MULTIPLE_RESULTS,QUANTITY,CHARGE_CODE_ID,SAMPLE_ID,NORMAL_VALUE,LAST_CHG_BY,LAST_CHG_DATE,LAST_CHG_TIME,MAIN_CHARGECODE_ID,SUB_CHARGECODE_ID,APPOINTMENT_REQUIRED,EQUIPMENT_ID,MIN_NORMAL_VALUE,MAX_NORMAL_VALUE,COLLECTION_ID,TEST_ORDER_NO,Number_OR_STRING,BLOOD_BANK_SCREEN_TEST,BLOOD_REACTION_TEST,INSTRUCTIONS,REPORT_TYPE_ID,SUMMARY_TYPE_ID,BLD_BANK_GROUPING_TEST,CRITICAL_MAX_VALUE,CRITICAL_MIN_VALUE,SHORT_NAME,TEST_SEQUENCE) values (SEQ_MAS_INVESTIGATION.NEXTVAL,'Spot Urine Creatinine','y',14,'n','n','m','y','1',1311,2,null,null,to_date('26-NOV-18','DD-MON-RR'),'09:31:25',2,1,null,null,null,null,3,2011,'S','n','n',null,null,null,'n',null,null,'Spot Urine Creatinine',34);
Commit;
---------------------------------------------------------------------------------
CREATE SEQUENCE SEQ_INVESTIGATION_HEADER MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE INVESTIGATION_HEADER(
                HEADER_ID                       NUMBER(10,0)    NOT NULL,
                Appointment_Id                  NUMBER(10)      NOT NULL,
                Patient_Id						NUMBER(10)      NOT NULL,
                INVESTIGATION_ID                NUMBER(10)      NOT NULL,
                INVESTIGATION_TYPE				VARCHAR2(10)	NOT NULL,
                INVESTIGATION_BY_APPLICATION 	VARCHAR2(10),
                Status_Id                       number(10)      NOT NULL,
                Created_By                      Number(10),
                Created_Date                    Date default sysdate,
                Approved_By                     Number(10),
                Approved_Date                   Date default sysdate,
                CONSTRAINT Inv_HEADER_pk PRIMARY KEY (HEADER_ID),
                CONSTRAINT Inv_HEADER_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
                CONSTRAINT Inv_HEADER1_fk FOREIGN KEY (Patient_Id) REFERENCES PATIENT(Patient_Id),
                CONSTRAINT Inv_HEADER2_fk FOREIGN KEY (Status_Id) REFERENCES Mas_Status(Status_Id),
                CONSTRAINT Inv_HEADER3_fk FOREIGN KEY (INVESTIGATION_ID) REFERENCES MAS_INVESTIGATION(INVESTIGATION_ID),
                CONSTRAINT Inv_HEADER_uk UNIQUE (Appointment_Id,Patient_Id,INVESTIGATION_ID)
                );
---------------------------------------------------------------------------------
CREATE SEQUENCE SEQ_INVESTIGATION_DETAILS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE INVESTIGATION_DETAILS(
                DETAIL_ID                       NUMBER(10,0)    NOT NULL,
                HEADER_ID                       NUMBER(10)      NOT NULL,
                INVESTIGATION_ID                NUMBER(10)      NOT NULL,
                Sub_Investigation_Id            NUMBER(10)	NOT NULL,
                RESULT                          VARCHAR2(50),
                Status_Id                       number(10)      NOT NULL,
                Last_Chg_Date                   Date default sysdate,
                CONSTRAINT Inv_DETAILS_pk PRIMARY KEY (DETAIL_ID),
                CONSTRAINT Inv_DETAILS_fk FOREIGN KEY (HEADER_ID) REFERENCES INVESTIGATION_HEADER(HEADER_ID),
                CONSTRAINT Inv_DETAILS1_fk FOREIGN KEY (INVESTIGATION_ID) REFERENCES MAS_INVESTIGATION(INVESTIGATION_ID),
                CONSTRAINT Inv_DETAILS2_fk FOREIGN KEY (Sub_Investigation_Id) REFERENCES MAS_SUB_INVESTIGATION(Sub_Investigation_Id),
                CONSTRAINT Inv_DETAILS3_fk FOREIGN KEY (Status_Id) REFERENCES Mas_Status(Status_Id),
		CONSTRAINT Inv_DETAILS_uk UNIQUE (HEADER_ID,INVESTIGATION_ID,Sub_Investigation_Id)
                );         
                
-------------------------------------------------------------------------------------
CREATE SEQUENCE SEQ_SYS_EXAM MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table SYS_EXAM(
	SysExam_Id							NUMBER(10,0) NOT NULL,
	PhyCap_Height						NUMBER(5,2),
	PhyCap_Weight						NUMBER(5,2),
	PhyCap_Ideal_Weight					NUMBER(5,0),
	PhyCap_Over_Weight					NUMBER(5,0),
	PhyCap_BMI							NUMBER(5,2),
	PhyCap_Waist						NUMBER(5,2),
	PhyCap_Hip							NUMBER(5,2),
	PhyCap_WHR							NUMBER(5,2),
	PhyCap_Chest_full_expiration		NUMBER(5,2),
	PhyCap_Range_of_Expansion			NUMBER(5,2),
	PhyCap_Sportsman					Char(2),--Physical Capacity End
	Cardio_Pulse						NUMBER(5,0),
	Cardio_BP							VARCHAR2(7),
	Cardio_Peripheral_Pulsation 		VARCHAR2(30),
	Cardio_Heart_Size					VARCHAR2(30),
	Cardio_Sounds 						VARCHAR2(30),
	Cardio_Rhythm						VARCHAR2(30),
	Respiratory_System					VARCHAR2(30),--Cardio Vascular System End
	Gastro_Liver						VARCHAR2(50),
	Gastro_Spleen						VARCHAR2(50),--Gastro Intestinal System End
	Central_Higher_Mental_Function		VARCHAR2(50),
	Central_Speech						VARCHAR2(50),
	Central_Reflexes					VARCHAR2(50),
	Central_Tremors						VARCHAR2(15),
	Central_Self_Balancing 				VARCHAR2(20),--Central Nervous System End --17 End
	Locomotor_System					VARCHAR2(50),
	Spine								VARCHAR2(50),
	Hernia								VARCHAR2(50),
	Hydrocele							VARCHAR2(50),
	Hemorrhoids							VARCHAR2(50),
	Breast								VARCHAR2(50),--18 End
	Gynecology_Menstrual_History		VARCHAR2(50),
	Gynecology_LMP						Date,
	Gynecology_No_of_pregnancy			NUMBER(2,0),
	Gynecology_No_of_Abortions			NUMBER(2,0),
	Gynecology_No_of_children			NUMBER(2,0),
	Gynecology_Last_Confinement_on		Date,
	Gynecology_Vaginal_Discharge		VARCHAR2(50),
	Gynecology_Prolapse					VARCHAR2(50),
	Gynecology_USG_Abdomen				VARCHAR2(200),-- Gynecology Exam End-- 21 End
	Appointment_Id                  	NUMBER(10)      NOT NULL,
	Status                       		VARCHAR2(1)      NOT NULL,
	CONSTRAINT SysExam_pk PRIMARY KEY (SysExam_Id),
	CONSTRAINT SysExamAppointment_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
	CONSTRAINT SysExamAppointment_uk UNIQUE (Appointment_Id)
    );
    
---------------------------------------------------------------
CREATE SEQUENCE SEQ_EYEENT MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table EYEENT(
		EyeEnt_Id									NUMBER(10,0) NOT NULL,
		Vision_Dist_Vsn_without_Gls_R				VARCHAR2(20),
		Vision_Dist_Vsn_without_Gls_L				VARCHAR2(20),
		Vision_Dist_Vsn_with_Gls_R					VARCHAR2(20),
		Vision_Dist_Vsn_with_Gls_L					VARCHAR2(20),
		Vision_Near_Vsn_Without_Gls_R				VARCHAR2(20),
		Vision_Near_Vsn_Without_Gls_L				VARCHAR2(20),
		Vision_Near_Vsn_With_Gls_R					VARCHAR2(20),
		Vision_Near_Vsn_With_Gls_L					VARCHAR2(20),
		VISION_COLOUR_PERCAPTION					VARCHAR2(20), --Vision End --19
		Hearing_FWR									NUMBER(5,0),
		Hearing_FWL									NUMBER(5,0),
		Hearing_FW_Both								NUMBER(5,0),
		Hearing_RCV									NUMBER(5,0),
		Hearing_LCV									NUMBER(5,0),
		Hearing_CV_Both								NUMBER(5,0),
		Hearing_Tymp_Membrane_Left					VARCHAR2(20),
		Hearing_Tymp_Membrane_Right					VARCHAR2(20),
		Hearing_Mobility_R							VARCHAR2(20),
		Hearing_Mobility_L							VARCHAR2(20),
		Hearing_Nose_Throat_Sinuses					VARCHAR2(20),
		Hearing_Audiometry_Record					VARCHAR2(20), --Hearing eND --20
		Appointment_Id                  			NUMBER(10)      NOT NULL,
		Status                       				VARCHAR2(1)      NOT NULL,
		CONSTRAINT EyeEnt_pk PRIMARY KEY (EyeEnt_Id),
		CONSTRAINT EyeEntAppointment_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
		CONSTRAINT EyeEntAppointment_uk UNIQUE (Appointment_Id)
		);
------------------------------------------------------------------------

CREATE TABLE MAS_IMMUNIZATION(
	IMMUNIZATION_ID 		NUMBER(10,0) NOT NULL, 
	IMMUNIZATION_CODE 		VARCHAR2(10 BYTE) NOT NULL, 
	IMMUNIZATION_NAME 		VARCHAR2(50 BYTE) NOT NULL, 
	STATUS 					VARCHAR2(1 BYTE), 
	LAST_CHG_BY 			NUMBER(10,0), 
	LAST_CHG_DATE 			DATE, 
	AGE 					VARCHAR2(30 BYTE),
	CONSTRAINT masImmu_pk PRIMARY KEY (IMMUNIZATION_ID)
   );
Insert into MAS_IMMUNIZATION (IMMUNIZATION_ID,IMMUNIZATION_CODE,IMMUNIZATION_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,AGE) values (1,'BCG','BCG','Y',1,sysdate,'Birth');
Insert into MAS_IMMUNIZATION (IMMUNIZATION_ID,IMMUNIZATION_CODE,IMMUNIZATION_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,AGE) values (2,'OPV','OPV 0','Y',1,sysdate,'Birth');
Insert into MAS_IMMUNIZATION (IMMUNIZATION_ID,IMMUNIZATION_CODE,IMMUNIZATION_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,AGE) values (3,'OPV 1','OPV 1','Y',1,sysdate,'6 Weeks');
Insert into MAS_IMMUNIZATION (IMMUNIZATION_ID,IMMUNIZATION_CODE,IMMUNIZATION_NAME,STATUS,LAST_CHG_BY,LAST_CHG_DATE,AGE) values (4,'P V 1','Pentavalent Vaccine 1','Y',1,sysdate,'6 Weeks');
Commit;
-------------------------------------------------------------------------------------
CREATE SEQUENCE SEQ_Immunization MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE PATIENT_IMMUNIZATION_DETAILS (
	PATIENT_IMM_DETAIL_ID 		NUMBER(10,0), 
	Patient_Id 					NUMBER(10,0), 
	IMMUNIZATION_ID 			NUMBER(10,0), 
	IMMUNIZATION_DATE 			DATE, 
	REMARKS 					VARCHAR2(50 BYTE), 
	LAST_CHG_BY 				NUMBER(10,0), 
	LAST_CHG_DATE 				DATE, 
	HOSPITAL_ID 				NUMBER(10,0), 
	DOSE 						VARCHAR2(10 BYTE), 
	ROUTE 						VARCHAR2(20 BYTE), 
	BATCH_NO 					VARCHAR2(20 BYTE), 
	DOM 						DATE, 
	DOE 						DATE, 
	DUE_DATE 					DATE, 
	STATUS 						VARCHAR2(1 BYTE),
	CONSTRAINT PATIENT_IMMUNIZATION_pk PRIMARY KEY (PATIENT_IMM_DETAIL_ID),
	CONSTRAINT ImmunizationPatient_fk FOREIGN KEY (Patient_Id) REFERENCES PATIENT(Patient_Id),
	CONSTRAINT ImmunizationId_fk FOREIGN KEY (IMMUNIZATION_ID) REFERENCES MAS_IMMUNIZATION(IMMUNIZATION_ID)
   ) ;

------------------------------------------------------------
CREATE SEQUENCE SEQ_LIFESTYLEFACTORS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table LifeStyleFactors(
		LifeStyleFactors_Id				NUMBER(10,0) NOT NULL,
		Coronary_Risk_Factors			VARCHAR2(50),
		Allergies				VARCHAR2(50),
		Alcohol					VARCHAR2(20),
		isSmoker				CHAR(1) default 'N',
		gt10Smoker				CHAR(1) default 'N',
		isAdvice				CHAR(1) default 'N',
		Observation				Varchar2(10) NOT NULL,
		Appointment_Id              		NUMBER(10)      NOT NULL,
		Status                  		VARCHAR2(1)      NOT NULL,
		CONSTRAINT LifeStyleFactors_pk PRIMARY KEY (LifeStyleFactors_Id),
		CONSTRAINT LifeStyleFactorsAppointment_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
		CONSTRAINT LifeStyleFactorsAppointment_uk UNIQUE (Appointment_Id)
		);
------------------------------------------------------------
CREATE SEQUENCE SEQ_Family_History MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Family_History(
                Id                  Number(10)  NOT NULL,
                Lifestylefactors_Id Number(10)  NOT NULL,
                FamilyHistory_Id    Number(10)  NOT NULL,
                CONSTRAINT FamilyHistory_pk PRIMARY KEY (Id),
                CONSTRAINT FamilyHistory_fk FOREIGN KEY (Lifestylefactors_Id) REFERENCES LIFESTYLEFACTORS(Lifestylefactors_Id),
                CONSTRAINT FamilyHistory1_fk FOREIGN KEY (FamilyHistory_Id) REFERENCES MAS_FAMILY_HISTORY(Id),
                CONSTRAINT FamilyHistory_uk UNIQUE (Lifestylefactors_Id,FamilyHistory_Id) 
                );
-------------------------------------------------------------
CREATE SEQUENCE SEQ_INVESTIGATION_SETTING MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Investigation_Setting(
   InveSetting_Id       NUMBER(10,0)    NOT NULL,
   Investigated_By    	VARCHAR2(10)    NOT NULL,
   hospital_Id        	NUMBER(10,0) 	NOT NULL, 
   Status_Id            NUMBER(10)      NOT NULL,
   Created_By           Number(10),
   Created_Date         Date default sysdate,
   Last_Chg_By          Number(10),
   Last_Chg_Date        Date default sysdate,
   CONSTRAINT InvestigationSetting_pk PRIMARY KEY(InveSetting_Id),
   CONSTRAINT InvestigationSetting_fk FOREIGN KEY (hospital_Id) REFERENCES mas_hospital(hospital_Id),
   CONSTRAINT InvestigationSettingStatus_fk FOREIGN KEY (Status_Id) REFERENCES Mas_Status(Status_Id)
    );
    
---------------------------------------------------------------
CREATE SEQUENCE SEQ_InvTemplate_Header MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE InvTemplate_Header(
   Header_Id       		NUMBER(10,0)    NOT NULL,
   Template_Name    	VARCHAR2(50)    NOT NULL,
   hospital_Id        	NUMBER(10,0) 	NOT NULL, 
   Status            	VARCHAR2(1)      NOT NULL,
   Created_By           Number(10),
   Created_Date         Date default sysdate,
   Last_Chg_By          Number(10),
   Last_Chg_Date        Date default sysdate,
   CONSTRAINT InvTemplate_pk PRIMARY KEY(Header_Id),
   CONSTRAINT InvTemplate_fk FOREIGN KEY (hospital_Id) REFERENCES mas_hospital(hospital_Id)
    );
 
Insert into InvTemplate_Header values(SEQ_InvTemplate_Header.NEXTVAL,'Sugar Template',10,'Y',1,sysdate,1,sysdate);
Insert into InvTemplate_Header values(SEQ_InvTemplate_Header.NEXTVAL,'Sugar Template',11,'Y',1,sysdate,1,sysdate);
Insert into InvTemplate_Header values(SEQ_InvTemplate_Header.NEXTVAL,'Sugar Template',12,'Y',1,sysdate,1,sysdate);
Commit;
--------------------------------------------------------------------
CREATE SEQUENCE SEQ_InvTemplate_Detail MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE InvTemplate_Detail(
   Detail_Id       		NUMBER(10,0)    NOT NULL,
   Header_Id    		NUMBER(10)    	NOT NULL,
   INVESTIGATION_ID     NUMBER(10,0) 	NOT NULL, 
   Status            	VARCHAR2(1)     NOT NULL,
   Last_Chg_Date        Date ,
   CONSTRAINT InvTemplateD_pk PRIMARY KEY(Detail_Id),
   CONSTRAINT InvTemplateDH_fk FOREIGN KEY (Header_Id) REFERENCES InvTemplate_Header(Header_Id),
   CONSTRAINT InvTemplateDI_fk FOREIGN KEY (INVESTIGATION_ID) REFERENCES MAS_INVESTIGATION(INVESTIGATION_ID)
    );

Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,1,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,2,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,3,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,4,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,32,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,33,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,1,34,'Y');

Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,1,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,2,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,3,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,4,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,32,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,33,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,2,34,'Y');

Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,1,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,2,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,3,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,4,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,32,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,33,'Y');
Insert into InvTemplate_Detail values(SEQ_InvTemplate_Detail.NEXTVAL,3,34,'Y');
Commit;
-------------------------------------------------------------------
CREATE SEQUENCE SEQ_Approver3B_Setting MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Approver3B_Setting(
   Approver3B_Id        NUMBER(10,0)    NOT NULL,
   is3BApprover         Char(1)         NOT NULL,
   hospital_Id        	NUMBER(10,0) 	NOT NULL, 
   Created_By           Number(10),
   Created_Date         Date default sysdate,
   Last_Chg_By          Number(10),
   Last_Chg_Date        Date default sysdate,
   CONSTRAINT Approver3B_pk PRIMARY KEY(Approver3B_Id),
   CONSTRAINT Approver3BHospital_fk FOREIGN KEY (hospital_Id) REFERENCES mas_hospital(hospital_Id)
);

-------------------------------------------------------------------
CREATE SEQUENCE SEQ_MENUS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
Create Table Menus(
        Id              number(10)      NOT NULL,
        Title           Varchar2(40)    NOT NULL,
        RouterLink      Varchar2(100)    ,
        href            Varchar2(100)    ,
        Icon            Varchar2(50)    NOT NULL,
        Target          Varchar2(50)    ,
        HasSubMenu      char(1)         NOT NULL,
        ParentId        number(10)      NOT NULL,
        Status       	Varchar2(1)     NOT NULL,
        Menu_Order		number(10)      NOT NULL,
        CONSTRAINT Menus_pk PRIMARY KEY (id)
        );
        
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Dashboard', '/', null, 'dashboard', null, 0, 0,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Medical Exam',null,null,'computer',null,1,0,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Instant Appointment','medical-exam/medical-assistant/instant-appointment',null,'list',null,0,2,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Waiting List','medical-exam/medical-assistant/waiting-list',null,'access_time',null,0,2,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Dental',null,null,'assignment',null,1,0,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Dental Waiting List','dental/dental-waiting-list',null,'access_time',null,0,5,'Y',0);
Insert Into Menus VALUES(SEQ_MENUS.NextVal,'Dental Waiting List','medical-exam/dental-assistant/dental-waiting-list',null,'access_time',null,0,2,'Y',0);
Commit;
-----------------------------------------------------------------------
CREATE SEQUENCE SEQ_ROLE_MENUS MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE Role_Menus(
                Id                  Number(10)  NOT NULL,
                Role_Id             Number(10)  NOT NULL,
                Menu_Id             Number(10)  NOT NULL,
                Status           	Varchar2(1)  NOT NULL,
                Created_By          Number(10),
                Created_Date        Date default sysdate,
                CONSTRAINT RoleMenus_pk PRIMARY KEY (Id),
                CONSTRAINT RoleMenusRole_fk FOREIGN KEY (Role_Id) REFERENCES Mas_Role(Role_Id),
                CONSTRAINT RoleMenus_fk FOREIGN KEY (Menu_Id) REFERENCES Menus(Id)
                );
insert into Role_Menus values(SEQ_ROLE_MENUS.nextval,(select role_id from mas_role where role_code='MA'),1,'Y',1,sysdate);
insert into Role_Menus values(SEQ_ROLE_MENUS.nextval,(select role_id from mas_role where role_code='MA'),2,'Y',1,sysdate);
insert into Role_Menus values(SEQ_ROLE_MENUS.nextval,(select role_id from mas_role where role_code='MA'),3,'Y',1,sysdate);
insert into Role_Menus values(SEQ_ROLE_MENUS.nextval,(select role_id from mas_role where role_code='MA'),4,'Y',1,sysdate);
Commit;

-------------------------------------------------------------------------

CREATE SEQUENCE SEQ_AppReg_Trail MINVALUE 0 START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE TABLE AppReg_Trail(
                Id              Number(10)      NOT NULL,
                Appointment_Id  Number(10)    NOT NULL,
                MA_Id           Number(10),
                MA_ApproveDate	Date,
                MO_Id           Number(10),
                MO_ApproveDate	Date,
                MOMB1_ID  		Number(10),
                MOMB1_DATE 		Date,
                MOMB2_ID  		Number(10),
                MOMB2_DATE 		Date,
                POMB_ID  		Number(10),
                POMB_DATE 		Date,
                SMO_Id          Number(10),
                SMO_ApproveDate	Date,
                CI_Id           Number(10),
                CI_ApproveDate	Date,
                COMM_APPROVER_Id           Number(10),
                COMM_APPROVER_ApproveDate	Date,
                AFROIC_Id           Number(10),
                AFROIC_ApproveDate	Date,
                AFRO_APPROVER_Id           Number(10),
                AFRO_APPROVER_ApproveDate	Date,
                AHQIC_Id           Number(10),
                AHQIC_ApproveDate	Date,
                AHQ_APPROVER_Id           Number(10),
                AHQ_APPROVER_ApproveDate	Date,
                CONSTRAINT AppRegTrail_pk PRIMARY KEY (Id),
                CONSTRAINT AppRegTrailApp_fk FOREIGN KEY (Appointment_Id) REFERENCES Appointment_Register(Appointment_Id),
                CONSTRAINT AppRegTrail_uk UNIQUE(Appointment_Id)
                );
-------------------------------------------------------------------------