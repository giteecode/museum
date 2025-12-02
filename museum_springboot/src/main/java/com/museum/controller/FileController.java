package com.museum.controller;

import com.museum.common.Result;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;

/**
 * 上传文件映射表
 */
@RestController
@RequestMapping("api/file")
@SuppressWarnings({"unchecked","rawtypes"})
public class FileController {
	/**
	 * 上传文件
	 */
	@RequestMapping("/upload")
	public Result upload(@RequestParam("file") MultipartFile file, String type) throws Exception {
		String fileExt = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
//		String pathStr = ResourceUtils.getURL("classpath:static" ).getPath();
//		// 使用URLDecoder解码以支持中文路径
//		pathStr = URLDecoder.decode(pathStr, "UTF-8" );
//		File path = new File(pathStr);
		String realPath = System.getProperty("user.dir")+"/src/main/resources";
		File path = new File(realPath);
		if(!path.exists()) {
			path = new File("");
		}
		File upload = new File(path.getAbsolutePath(),"/file/");
		if(!upload.exists()) {
			upload.mkdirs();
		}
		String fileName = new Date().getTime()+"."+fileExt;
		if(StringUtils.isNotBlank(type) && type.contains("_template")) {
			fileName = type + "."+fileExt;
			new File(upload.getAbsolutePath()+"/"+fileName).deleteOnExit();
		}
		File dest = new File(upload.getAbsolutePath()+"/"+fileName);
		file.transferTo(dest);
		return Result.success("http://localhost:8080/file/"+fileName);
	}

	/**
	 * 下载文件
	 */
	@RequestMapping("/download")
	public ResponseEntity<byte[]> download(@RequestParam String fileName) {
		try {
			//File path = new File(ResourceUtils.getURL("classpath:static").getPath());
			File path = new File(System.getProperty("user.dir")+"/src/main/resources/static");
			if(!path.exists()) {
				path = new File("");
			}
			File upload = new File(path.getAbsolutePath(),"/file/");
			if(!upload.exists()) {
				upload.mkdirs();
			}
			File file = new File(upload.getAbsolutePath()+"/"+fileName);
			if(file.exists()){
				/*if(!fileService.canRead(file, SessionManager.getSessionUser())){
					getResponse().sendError(403);
				}*/
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
				headers.setContentDispositionFormData("attachment", fileName);
				return new ResponseEntity<byte[]>(FileUtils.readFileToByteArray(file),headers, HttpStatus.CREATED);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
