create or replace PROCEDURE "PROC_MEDICAL_EXAM_RPT" (L_SIEZE_ID IN NUMBER,CUR OUT SYS_REFCURSOR)
AS
L_Investigations Varchar2(1000); 
BEGIN
        FOR REC IN(select '<b>'||B.SUB_INVESTIGATION_NAME||'</b> : <b>'||A.RESULT||'</b> Dated : '||A.LAST_CHG_DATE AS L_NAME 
                    from SIEZE_INVESTIGATION_DETAILS A
                    INNER JOIN MAS_SUB_INVESTIGATION B ON A.SUB_INVESTIGATION_ID=B.SUB_INVESTIGATION_ID
                    WHERE A.SIEZE_ID=L_SIEZE_ID order by B.SUB_CHARGECODE_ID,B.INVESTIGATION_ID) LOOP
                        BEGIN
                             IF L_Investigations IS NULL THEN
                                L_Investigations:=REC.L_NAME;
                             ELSE   
                                L_Investigations:=L_Investigations||', '||REC.L_NAME;
                             END IF;
                        END;
          END LOOP;

OPEN CUR FOR
            SELECT s.sieze_id,    s.appointment_id,    s.blood_group_id,    s.service_no,    s.rank,    s.name,    s.unitorship,    s.service,    s.branch_trade,    s.dob,    s.age,
            s.sex,    s.type_of_commission,    s.date_of,    s.total_service,    s.past_medical_his,    s.present_medical_categ,    s.last_ame_carried_out,    s.ame_date,
            s.total_no_of_teeth,    s.total_no_of_defective_teeth,    s.total_no_of_dental_points,    s.total_missing,    s.total_unsaveable,    s.condition_of_gums,    s.remarks,
            s.last_chg_date,    s.medical_officerid,    s.ur_1_mis,    s.ur_2_mis,    s.ur_3_mis,    s.ur_4_mis,    s.ur_5_mis,    s.ur_6_mis,    s.ur_7_mis,    s.ur_8_mis,
            s.ul_1_mis,    s.ul_2_mis,    s.ul_3_mis,    s.ul_4_mis,    s.ul_5_mis,    s.ul_6_mis,    s.ul_7_mis,    s.ul_8_mis,    s.ll_1_mis,    s.ll_2_mis,    s.ll_3_mis,
            s.ll_4_mis,    s.ll_5_mis,    s.ll_6_mis,    s.ll_7_mis,    s.ll_8_mis,    s.lr_1_mis,    s.lr_2_mis,    s.lr_3_mis,    s.lr_4_mis,    s.lr_5_mis,    s.lr_6_mis,
            s.lr_7_mis,    s.lr_8_mis,    s.ur_1_unsv,    s.ur_2_unsv,    s.ur_3_unsv,    s.ur_4_unsv,    s.ur_5_unsv,    s.ur_6_unsv,    s.ur_7_unsv,    s.ur_8_unsv,    s.ul_1_unsv,
            s.ul_2_unsv,    s.ul_3_unsv,    s.ul_4_unsv,    s.ul_5_unsv,    s.ul_6_unsv,    s.ul_7_unsv,    s.ul_8_unsv,    s.ll_1_unsv,    s.ll_2_unsv,    s.ll_3_unsv,    s.ll_4_unsv,
            s.ll_5_unsv,    s.ll_6_unsv,    s.ll_7_unsv,    s.ll_8_unsv,    s.lr_1_unsv,    s.lr_2_unsv,    s.lr_3_unsv,    s.lr_4_unsv,    s.lr_5_unsv,    s.lr_6_unsv,    s.lr_7_unsv,
            s.lr_8_unsv,    s.phycap_height,    s.phycap_weight,    s.phycap_ideal_weight,    s.phycap_over_weight,    s.phycap_bmi,    s.phycap_waist,    s.phycap_hip,    s.phycap_whr,
            s.phycap_chest_full_expiration,    s.phycap_range_of_expansion,    s.phycap_sportsman,    s.cardio_pulse,    s.cardio_bp,    s.cardio_peripheral_pulsation,    s.cardio_heart_size,
            s.cardio_sounds,    s.cardio_rhythm,    s.respiratory_system,    s.gastro_liver,    s.gastro_spleen,    s.central_higher_mental_function,    s.central_speech,    s.central_reflexes,
            s.central_tremors,    s.central_self_balancing,    s.locomotor_system,    s.spine,    s.hernia,    s.hydrocele,    s.hemorrhoids,    s.breast,    s.gynecology_menstrual_history,
            s.gynecology_lmp,    s.gynecology_no_of_pregnancy,    s.gynecology_no_of_abortions,    s.gynecology_no_of_children,    s.gynecology_last_confinement_on,   s.gynecology_vaginal_discharge,
            s.gynecology_prolapse,    s.gynecology_usg_abdomen,    s.vision_dist_vsn_without_gls_r,    s.vision_dist_vsn_without_gls_l,    s.vision_dist_vsn_with_gls_r,  s.vision_dist_vsn_with_gls_l,
            s.vision_near_vsn_without_gls_r,    s.vision_near_vsn_without_gls_l,    s.vision_near_vsn_with_gls_r,    s.vision_near_vsn_with_gls_l,    s.vision_colour_percaption,    s.hearing_fwr,
            s.hearing_fwl,    s.hearing_fw_both,    s.hearing_rcv,    s.hearing_lcv,    s.hearing_cv_both,    s.hearing_tymp_membrane_left,    s.hearing_tymp_membrane_right,    s.hearing_mobility_r,
            s.hearing_mobility_l,    s.hearing_nose_throat_sinuses,    s.hearing_audiometry_record,    s.coronary_risk_factors,    s.malignancy,    s.allergies,    s.final_category,
            s.exam_hospital_id_name,    s.observation,    s.relation_id,    s.sign_of_ind_date,
            u.LOGIN_NAME as MEDICAL_OFFICER,dental.LOGIN_NAME as Dental_OFFICER,cat.CATEGORY_NAME, r.RANK_NAME, ser.SERVICE_NAME, t.BT_NAME, h.HOSPITAL_NAME, bg.BLOOD_GROUP_NAME,unt.UNIT_NAME,L_Investigations As Investigations
            from SIEZE_3BDATA s
            inner join USERS u on u.USER_ID=s.MEDICAL_OFFICERID
            inner join USERS dental on dental.USER_ID=s.DENTAL_OFFICERID
            inner join CATEGORY cat on cat.CATEGORY_ID=s.FINAL_CATEGORY
            inner join MAS_RANK r on r.RANK_ID=s.RANK
            inner join MAS_SERVICE ser on ser.SERVICE_ID=s.SERVICE
            inner join MAS_BRANCH_TRADE t on t.BT_ID=s.BRANCH_TRADE
            inner join MAS_HOSPITAL h on h.HOSPITAL_ID=s.LAST_AME_CARRIED_OUT 
            left outer join MAS_BLOOD_GROUP bg on bg.BLOOD_GROUP_ID=s.BLOOD_GROUP_ID
            inner join MAS_UNIT unt on unt.UNIT_ID=s.UNITORSHIP
            where s.sieze_id=L_SIEZE_ID;

 EXCEPTION WHEN OTHERS THEN
 DBMS_OUTPUT.PUT_LINE(SQLERRM);
END;