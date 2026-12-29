/**
 * @author Shubham Gupta
 *
 */
 
create or replace PROCEDURE "PROC_GET_OVERDUELIST" (
    l_hospitalid   IN NUMBER,
    l_type         IN VARCHAR2,
    l_hospitalType IN VARCHAR2,
    l_asondate     IN VARCHAR2,
    cur            OUT SYS_REFCURSOR
)
    AS
    L_Investigations Varchar2(1000); 
BEGIN
-----------------------------------------------------------Medical Exam----------------------------------------------------------
    IF
        ( l_type = 'ME' AND  l_hospitalType = 'Q' )
    THEN
---------------------------------------------------------------------------------    
  FOR REC IN (SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(5,4,3)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------   
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(5,4,3)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20;

    ELSIF ( l_type = 'ME' AND  l_hospitalType = 'A' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN (SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(1,2)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------       
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(1,2)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20;

    ELSIF ( l_type = 'ME' AND  l_hospitalType = 'C' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN (SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID in(SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------     
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID in(SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20;

    ELSIF ( l_type = 'ME' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN (SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID =l_hospitalid
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------      
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
            (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    (TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365) As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(A.PERUSING_DATE,'dd-MM-yy')+365)) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID =l_hospitalid
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MEC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(A.PERUSING_DATE,'dd-MM-yy'))>365 
                    AND A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='ME' AND STATUS_ID=20 GROUP BY PATIENT_ID) 
                    AND A.OCCATION_ID=5 
                    ORDER BY dueOnDate DESC
            ) A
            LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='ME' AND I.OCCATION_ID=5 AND I.STATUS_ID<>20;

-------------------------------------------------------------Medical Board----------------------------------------------------------------

    ELSIF ( l_type = 'MB' AND  l_hospitalType = 'Q' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN ( SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(5,4,3)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID 
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------      
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(5,4,3)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID 
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33;


    ELSIF ( l_type = 'MB' AND  l_hospitalType = 'A' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN ( SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(1,2)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID 
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------     
        OPEN cur FOR
            SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID AND D.PERIORITY in(1,2)
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID 
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33;


    ELSIF ( l_type = 'MB' AND  l_hospitalType = 'C' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN ( SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID in(SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------      
        OPEN cur FOR
            SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID in(SELECT HOSPITAL_ID FROM MAS_HOSPITAL WHERE PARENT_ID=l_hospitalid)
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33;


    ELSIF ( l_type = 'MB' ) THEN
---------------------------------------------------------------------------------    
  FOR REC IN (SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID =l_hospitalid
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33) LOOP

          FOR REC1 IN(SELECT USER_DEFINED_ICD FROM PATIENT_DISABILITIES WHERE APPOINTMENT_ID =(SELECT MAX(APPOINTMENT_ID ) FROM   APPOINTMENT_REGISTER 
                     WHERE APPOINTMENT_TYPE='MB' AND PATIENT_ID =REC.PATIENT_ID)) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC1.USER_DEFINED_ICD;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC1.USER_DEFINED_ICD;
                             END IF;
                        END;
          END LOOP;
   END LOOP;      
---------------------------------------------------------------------------------         
        OPEN cur FOR
             SELECT A.*,(SELECT STATUS_NAME FROM MAS_STATUS WHERE STATUS_ID=I.STATUS_ID) As CurrentStatus FROM 
                (select C.RELATION_NAME,B.PATIENT_SERVICENO,D.RANK_NAME,B.PATIENT_NAME,E.UNIT_NAME,A.PATIENT_ID,A.PERUSING_DATE,
                    F.DATE_OF_NEXT_BOARD As dueOnDate,
                    (TO_DATE(l_asondate,'dd-MM-yy')-(TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))) As dayDiffrence,H.CATEGORY_NAME,L_Investigations As diagnosis
                    FROM APPOINTMENT_REGISTER A 
                    INNER JOIN PATIENT B ON A.PATIENT_ID=B.PATIENT_ID 
                    INNER JOIN MAS_RELATION C ON C.RELATION_ID=B.RELATION_ID 
                    INNER JOIN MAS_RANK D ON D.RANK_ID=B.RANK_ID 
                    INNER JOIN MAS_UNIT E ON E.UNIT_ID=B.UNIT_ID  AND E.HOSPITAL_ID =l_hospitalid
                    INNER JOIN MEDICAL_BOARD_DETAILS F ON F.APPOINTMENT_ID=A.APPOINTMENT_ID AND (TO_DATE(l_asondate,'dd-MM-yy')-TO_DATE(F.DATE_OF_NEXT_BOARD,'dd-MM-yy'))>0 
                    INNER JOIN MAS_STATUS G ON G.STATUS_ID=A.STATUS_ID AND G.STATUS_CODE='MBC' 
                    LEFT JOIN CATEGORY H ON H.CATEGORY_ID=A.CATEGORY_ID 
                    WHERE A.APPOINTMENT_ID IN(SELECT MAX(APPOINTMENT_ID) FROM APPOINTMENT_REGISTER WHERE APPOINTMENT_TYPE='MB' AND STATUS_ID=33 GROUP BY PATIENT_ID) 
                    ORDER BY dueOnDate DESC
                 ) A
                LEFT JOIN APPOINTMENT_REGISTER I ON I.PATIENT_ID=A.PATIENT_ID AND I.APPOINTMENT_TYPE='MB'  AND I.STATUS_ID<>33;

    END IF;
EXCEPTION
    WHEN OTHERS THEN
        dbms_output.put_line(sqlerrm);
END;