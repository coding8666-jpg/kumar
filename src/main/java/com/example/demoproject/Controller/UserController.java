package com.example.demoproject.Controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demoproject.Model.UserDTO;
import com.example.demoproject.Services.UserService;

@Controller
@RequestMapping("/User")
public class UserController {

    @GetMapping("/")
    public String index(){
        return "form";
    }
    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }


        private static final String UPLOAD_DIR = "uploads/"; // ✅ Permanent directory

        @PostMapping("/insert")
        public String handleFileUpload(@RequestParam("name") String[] names,
                                       @RequestParam("profile") MultipartFile[] profiles,UserDTO userDTO) {
            try {
                // Ensure upload directory exists
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                for (int i = 0; i < names.length; i++) {
                    String fileName = profiles[i].getOriginalFilename();

                    // ✅ Save file only if it's not empty
                    if (!profiles[i].isEmpty()) {
                        Path filePath = uploadPath.resolve(fileName);
                        Files.copy(profiles[i].getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                    }

                    System.out.println("Received Name: " + names[i] + ", File: " + fileName);
                }
this.userService.insert(userDTO);
                return "File(s) uploaded successfully!";

            } catch (IOException e) {
                e.printStackTrace();
                return "Error saving file!";
            }
        }



        
public void init(){

}

}
