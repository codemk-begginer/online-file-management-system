package tech.mk.onlineFilemanager.services;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import tech.mk.onlineFilemanager.entity.FileEntity;

import java.util.List;

public interface FileService {
    FileEntity storeFile(MultipartFile file, String description);
    Resource loadFileAsResource(String fileName);
    List<FileEntity> getAllFiles();
    FileEntity getFileById(Long id);
    void deleteFileById(Long id);
    List<FileEntity> searchFiles(String fileName);
}
