package in.iaf.mednet.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.database.mednet.entity.IafacCovidData;
import in.iaf.mednet.bo.IafacCovidDataBo;
import in.iaf.mednet.dao.IMednetDao;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class MednetService implements IMednetService {

	@Autowired
	private IMednetDao iMednetDao;

	@Override
	public boolean saveIafacData(List<IafacCovidDataBo> iafacCovidDataBo) {
		List<IafacCovidData> iafacCovidDataList = new ArrayList<IafacCovidData>();
		
		for (IafacCovidDataBo temp : iafacCovidDataBo) {
			IafacCovidData iafacCovidData=iMednetDao.getCovidData(temp.getId());
			log.info("Process IAFAC Covid Data For Id :: "+temp.getId()+" ::"+iafacCovidData==null?"(New)":"(Old)");
			if(iafacCovidData==null) {
				iafacCovidData=new IafacCovidData();
				iafacCovidData.setId(temp.getId());
			}
			
			iafacCovidData.setAdharNo(temp.getAdharNo());
			iafacCovidData.setAge(temp.getAge());
			iafacCovidData.setBeneficiaryType(temp.getBeneficiaryType());
			if(temp.getCmd()!=null) {
				iafacCovidData.setCommandCode(temp.getCmd().getCommandCode());
				iafacCovidData.setCommandName(temp.getCmd().getCommandName());
			}
			iafacCovidData.setComorbidities(temp.getComorbidities());
			iafacCovidData.setDataAsOn(temp.getDataAsOn());
			iafacCovidData.setDependentName(temp.getDependentName());
			iafacCovidData.setFullName(temp.getFullName());
			
			iafacCovidData.setMobileNo(temp.getMobileNo());
			if(temp.getServiceNo()!=null) {
				iafacCovidData.setServiceNo(temp.getServiceNo().getSerno());
				iafacCovidData.setRank(temp.getServiceNo().getRank().getRank());
			}
			if(temp.getRelationId()!=null) {
				iafacCovidData.setRelCode(temp.getRelationId().getRelCode());
				iafacCovidData.setRelName(temp.getRelationId().getRelName());
			}
			if(temp.getStn()!=null) {
				iafacCovidData.setStnUnitCode(temp.getStn().getUnitCode());
				iafacCovidData.setStnUnitName(temp.getStn().getUnitName());
			}
			if(temp.getUnit()!=null) {
				iafacCovidData.setUnitCode(temp.getUnit().getUnitCode());
				iafacCovidData.setUnitName(temp.getUnit().getUnitName());
			}
			iafacCovidData.setVacc1AdminDate(temp.getAdminDate1Vacc());
			if(temp.getBatchNo1Vacc()!=null) {
				iafacCovidData.setVacc1BatchNo(temp.getBatchNo1Vacc().getBatchNo());
				iafacCovidData.setVacc1DoesType(temp.getBatchNo1Vacc().getVaccDoseType());
				iafacCovidData.setVacc1Manufacturer(temp.getBatchNo1Vacc().getManufacturer());
			}
			if(temp.getSmc1()!=null) {
				iafacCovidData.setVacc1SmcCode(temp.getSmc1().getSmcCode());
				iafacCovidData.setVacc1SmcUnitName(temp.getSmc1().getSmcUnitName());
			}
			iafacCovidData.setVacc2AdminDate(temp.getAdminDate2Vacc());
			
			if(temp.getBatchNo2Vacc()!=null) {
				iafacCovidData.setVacc2BatchNo(temp.getBatchNo2Vacc().getBatchNo());
				iafacCovidData.setVacc2DoesType(temp.getBatchNo2Vacc().getVaccDoseType());
				iafacCovidData.setVacc2Manufacturer(temp.getBatchNo2Vacc().getManufacturer());
			}
			if(temp.getSmc2()!=null) {
				iafacCovidData.setVacc2SmcCode(temp.getSmc2().getSmcCode());
				iafacCovidData.setVacc2SmcUnitName(temp.getSmc2().getSmcUnitName());
			}
			
			iafacCovidDataList.add(iafacCovidData);
		}
		
		return iMednetDao.saveIafacData(iafacCovidDataList);
	}


}
