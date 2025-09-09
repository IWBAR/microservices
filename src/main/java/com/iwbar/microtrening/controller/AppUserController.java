package com.iwbar.microtrening.controller;

import com.iwbar.grpc.DocumentProto;
import com.iwbar.microtrening.dto.AppUserDto;
import com.iwbar.microtrening.entity.AppUser;
import com.iwbar.microtrening.repository.AppUserRepository;
import com.iwbar.microtrening.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class AppUserController {

    private final AppUserService userService;
    private final AppUserRepository appUserRepository;

    @PostMapping("/create")
    public ResponseEntity<Void> createUser(@RequestBody AppUserDto userDto) {
        DocumentProto.DocumentResponse response = userService.createDocument(userDto);

        //не уверен что эта проверка должна быть в контроллере, но вроде да
        if (response.getDocumentResponse().equals("SUCCESSFULLY")) {
            AppUser user = new AppUser();
            user.setName(userDto.getName());
            user.setPassport(userDto.getPassport());
            appUserRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}
