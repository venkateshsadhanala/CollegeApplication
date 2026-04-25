package com.college.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.college.dao.VsmEntity;
import com.college.repo.VsmRepo;

@Service
public class VsmServiceImpl implements VsmService {

	@Autowired
	private VsmRepo vsmrepo;

	private VsmServiceImpl(VsmRepo vsmrepo) {
		this.vsmrepo = vsmrepo;
	}

	@Override
	public VsmEntity createData(VsmEntity vsm) {
		VsmEntity vsmEntity = vsmrepo.save(vsm);
		return vsmEntity;
	}

	@Override
	public VsmEntity getById(Integer id) {
		Optional<VsmEntity> byId = vsmrepo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data is not created");
		}
		VsmEntity vsmEntity = byId.get();
		return vsmEntity;
	}

	@Override
	public List<VsmEntity> getAll() {
		List<VsmEntity> all = vsmrepo.findAll();
		return all;
	}

	@Override
	public VsmEntity creditFees(VsmEntity vsm, Integer id, Double fees) {
		Optional<VsmEntity> byId = vsmrepo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data is not created");
		}
		VsmEntity vsmEntity = byId.get();
		Double fees2 = vsmEntity.getFees() + fees;
		vsmEntity.setFees(fees2);
		vsmrepo.save(vsmEntity);
		return vsmEntity;
	}

	@Override
	public VsmEntity withdraw(VsmEntity vsm, Integer id, Double fees) {
		Optional<VsmEntity> byId = vsmrepo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data is not created");
		}
		VsmEntity vsmEntity = byId.get();
		Double fees2 = vsmEntity.getFees() - fees;
		vsmEntity.setFees(fees2);
		vsmrepo.save(vsmEntity);
		return vsmEntity;
	}

	@Override
	public void deleteData(Integer id) {
		vsmrepo.deleteById(id);
	}

}
