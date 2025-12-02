package com.example.controller;

import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.service.S3Service;

@Controller
public class S3Controller {

	@Autowired
	private S3Service s3Service;
	
	@PostMapping("/upload")
	public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file)throws IOException{
		s3Service.uploadFile(file);
		return ResponseEntity.ok("File uploaded successfuly");
	}
	
	@PostMapping("/download/{filename}")
	public ResponseEntity<byte[]> download(@PathVariable String filename)throws IOException{
		byte[] data = s3Service.downloadFile(filename);
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment: filename"+filename)
				.body(data);
		}
	
}
