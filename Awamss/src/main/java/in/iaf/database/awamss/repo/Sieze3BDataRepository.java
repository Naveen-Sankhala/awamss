package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.Sieze3bdata;

@Repository
public interface Sieze3BDataRepository extends JpaRepository<Sieze3bdata, Long>{
	
	@Query(value="select A.sieze_id, A.AME_DATE, A.NAME,r.rank_name,u.unit_name,t.bt_name, c.category_name,rel.relation_name from SIEZE_3BDATA A "
			+ "inner join mas_rank r on A.rank=r.rank_id "
			+ "inner join category c on A.FINAL_CATEGORY=c.category_id "
			+ "inner join mas_unit u on A.UNITORSHIP=u.unit_id "
			+ "inner join mas_branch_trade t on A.branch_trade=t.bt_id "
			+ "inner join mas_relation rel on A.relation_id=rel.relation_id "
			+ "inner join appointment_register ar on ar.appointment_id=A.appointment_id "
			+ "inner join patient p on ar.patient_id=p.patient_id and p.patient_id=:PatientId",nativeQuery = true) 
	public List<Object[]> getSieze3bdataByPatientId(Long PatientId);

	public Sieze3bdata findByAppointmentId(Long appointmentId);	
	
}
