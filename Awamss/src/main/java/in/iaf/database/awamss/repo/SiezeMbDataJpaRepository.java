package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.SiezeMbData;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface SiezeMbDataJpaRepository extends JpaRepository<SiezeMbData, Long> {

	@Query(value="select A.sieze_id, AR.PERUSING_DATE, A.NAME,r.rank_name,u.unit_name,t.bt_name, A.FINAL_CATEGORY,rel.relation_name from SIEZE_MBDATA A "
			+ "			inner join mas_rank r on A.rank_id=r.rank_id "
			+ "			inner join mas_unit u on A.UNIT_id=u.unit_id "
			+ "			inner join mas_branch_trade t on A.BT_ID=t.bt_id "
			+ "			inner join appointment_register ar on ar.appointment_id=A.appointment_id "
			+ "			inner join patient p on ar.patient_id=p.patient_id and p.patient_id=:PatientId"
			+ "         inner join mas_relation rel on p.relation_id=rel.relation_id ",nativeQuery = true) 
	public List<Object[]> getSiezeForm15dDataByPatientId(Long PatientId);

}
