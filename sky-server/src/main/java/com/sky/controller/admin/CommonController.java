package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.CommonService;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin/common")
@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class CommonController {
    private final CommonService commonService;

    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file) {
        log.info("上传数据");
        String res = commonService.upload(file);
        log.info(res);
        return Result.success(res);
    }
}
