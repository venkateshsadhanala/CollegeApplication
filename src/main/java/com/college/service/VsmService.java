package com.college.service;

import java.util.List;

import com.college.dao.VsmEntity;

public interface VsmService {

	public VsmEntity createData (VsmEntity vsm);
	
	public VsmEntity getById (Integer id);
	
	public List<VsmEntity> getAll();
	
	public VsmEntity creditFees (VsmEntity vsm,Integer id,Double fees);
	
	public VsmEntity withdraw (VsmEntity vsm,Integer id,Double fees);
	
	public void deleteData (Integer id);
}
