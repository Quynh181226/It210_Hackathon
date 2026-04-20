package com.employee.service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> search(String keyword) {
        return employeeRepository.search(keyword);
    }

    public Employee findById(String id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public boolean isIdExists(String id) {
        return employeeRepository.findById(id).isPresent();
    }

    public void save(Employee employee) {
        employeeRepository.save(employee);
    }

    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }

    public String saveImage(MultipartFile imageFile, String currentAvatar) {
        if (imageFile == null || imageFile.isEmpty()) {
            if (currentAvatar != null && !currentAvatar.isBlank()) {
                return currentAvatar;
            }
            return "/uploads/default-employee.png";
        }

        try {
            String fileName = imageFile.getOriginalFilename();
            Path destination = Paths.get("D:/It210_Hackathon/HN-K24_CNTT2_PhamHuongQuynh_002/src/main/resources/uploads").resolve(fileName);

            imageFile.transferTo(destination.toFile());

            return "/uploads/" + fileName;
        } catch (IOException e) {
            return "/uploads/default-employee.png";
        }
    }

    public boolean isValidImage(MultipartFile imageFile) {
        if (imageFile == null || imageFile.isEmpty()) {
            return true;
        }

        String contentType = imageFile.getContentType();
        String fileName = imageFile.getOriginalFilename();

        if (fileName == null || contentType == null) {
            return false;
        }

        String extension = "";
        int lastDot = fileName.lastIndexOf(".");
        if (lastDot > 0) {
            extension = fileName.substring(lastDot).toLowerCase();
        }

        boolean isValidType = contentType.equals("image/jpeg") || contentType.equals("image/png");
        boolean isValidExt = extension.equals(".jpg") || extension.equals(".png");

        return isValidType && isValidExt;
    }
}