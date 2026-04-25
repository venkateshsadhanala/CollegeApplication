package com.college.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.dao.VsmEntity;
import com.college.service.VsmServiceImpl;

@RestController
@RequestMapping("/vsm")
public class VsmController {

	private VsmServiceImpl service;

	private VsmController(VsmServiceImpl service) {
		super();
		this.service = service;
	}

	@PostMapping("/Posting")
	public ResponseEntity<VsmEntity> createData(@RequestBody VsmEntity vsm) {
		VsmEntity data = service.createData(vsm);
		return new ResponseEntity<VsmEntity>(data, HttpStatus.OK);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<VsmEntity> getById(@PathVariable Integer id) {
		VsmEntity byId = service.getById(id);
		return new ResponseEntity<VsmEntity>(byId, HttpStatus.OK);
	}

	@GetMapping("/getting")
	public ResponseEntity<List<VsmEntity>> getAll() {
		List<VsmEntity> all = service.getAll();
	    return new ResponseEntity<List<VsmEntity>>(all,HttpStatus.OK);
	}
	@PutMapping("/putting/{id}/{fees}")
	public ResponseEntity<VsmEntity> creditFees (@RequestBody VsmEntity vsm,@PathVariable Integer id,@PathVariable Double fees){
		VsmEntity creditFees = service.creditFees(vsm, id, fees);
		return new ResponseEntity<VsmEntity>(creditFees,HttpStatus.OK);
	}
	@PutMapping("/withdraw/{id}/{fees}")
	public ResponseEntity<VsmEntity> withdraw (@RequestBody VsmEntity vsm,@PathVariable Integer id,@PathVariable Double fees){
		VsmEntity withdraw = service.withdraw(vsm, id, fees);
		return new ResponseEntity<VsmEntity>(withdraw,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public void deleteData (@PathVariable Integer id) {
		service.deleteData(id);
	}
}
