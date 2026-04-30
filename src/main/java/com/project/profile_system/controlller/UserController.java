package com.project.profile_system.controlller;

import com.project.profile_system.dto.UserRequestDTO;
import com.project.profile_system.dto.UserResponseDTO;
import com.project.profile_system.entity.User;
import com.project.profile_system.repository.UserRespository;
import com.project.profile_system.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRespository respository;

    @PostMapping("/save")
    public UserResponseDTO createUser(@Valid  @RequestBody UserRequestDTO requestDTO){
        return userService.createUser(requestDTO);
    }

    @GetMapping("allusers")
    public Page<UserResponseDTO> getAllUser(Pageable pageable){
        return userService.getAllUser(pageable);
    }

    @GetMapping("/{uniqueId}")
    public UserResponseDTO getUserByid(@PathVariable String uniqueId){
        return userService.getUserById(uniqueId);
    }

    @PutMapping("/update")
    public UserResponseDTO updateUser(@PathVariable String uniqueId, @Valid @RequestBody UserRequestDTO requestDTO){
        return userService.updateUser(uniqueId,requestDTO);
    }

    @DeleteMapping("/{uniqueId}")
    public String deleteUser(String uniqueId){
        userService.deleteUser(uniqueId);
        return "Deleted Successfully";
    }
    @PostMapping("/upload/csv")
    public String uploadCsv(@RequestParam MultipartFile file) {
        userService.uploadCsv(file);
        return "CSV uploaded successfully";
    }
    @PostMapping("/upload/excel")
    public String uploadExcel(@RequestParam("file") MultipartFile file) {
        userService.uploadExcel(file);
        return "Excel uploaded successfully";
    }

    @GetMapping("/download/csv")
    public void downloadCsv(HttpServletResponse response) {
        userService.downloadCsv(response);
    }

    @PostMapping("/{id}/upload-photo")
    public String uploadPhoto(@PathVariable int id,
                              @RequestParam MultipartFile file) {

        userService.uploadPhoto(id, file);
        return "Photo uploaded";
    }

    @GetMapping("/{id}/photo")
    public ResponseEntity<byte[]> getPhoto(@PathVariable int id) {

        User user = respository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok()
                .header("Content-Type", "image/jpeg")
                .body(user.getPhoto());
    }
//    @GetMapping("/{uniqueId}")
//    public UserResponseDTO getUser(@PathVariable String uniqueId) {
//        return userService.getUserByUniqueId(uniqueId);
//    }

}
