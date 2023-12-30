package edu.uoc.epcsd.user.application.rest;

import edu.uoc.epcsd.user.application.rest.request.CreateUserRequest;
import edu.uoc.epcsd.user.application.rest.response.GetUserResponse;
import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@Log4j2
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@RestController
@RequestMapping("/users")
public class UserRESTController {

    private final UserService userService;

    
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<User> getAllUsers() {
        log.trace("getAllUsers");

        return userService.findAllUsers();
    }

    
    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<GetUserResponse> getUserById(@PathVariable @NotNull Long userId) {
        log.trace("getUserById");

        return userService.findUserById(userId).map(user -> ResponseEntity.ok().body(GetUserResponse.fromDomain(user)))
                .orElse(ResponseEntity.notFound().build());
    }

   
    @GetMapping("/toAlert")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<GetUserResponse[]> getUsersToAlert(@RequestParam @NotNull Long productId, @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate availableOnDate) {
        log.trace("getUsersToAlert");

        return ResponseEntity.ok().body(userService.getUsersToAlert(productId, availableOnDate).stream().map(user -> GetUserResponse.fromDomain(user)).toArray(GetUserResponse[]::new));
    }

    
    @PostMapping
    public ResponseEntity<GetUserResponse> createUser(@RequestBody @Valid CreateUserRequest createUserRequest) {
        log.trace("createUser");

        log.trace("Creating user " + createUserRequest);
        Long userId = userService.createUser(User.builder()
                .email(createUserRequest.getEmail())
                .fullName(createUserRequest.getFullName())
                .phoneNumber(createUserRequest.getPhoneNumber())
                .password(createUserRequest.getPassword())
                .role("user")
                .address("").build());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(userId)
                .toUri();

        return userService.findUserById(userId).map(user -> ResponseEntity.ok().body(GetUserResponse.fromDomain(user)))
                .orElse(ResponseEntity.notFound().build());

    }
    
    
    @PostMapping("/authenticate")
    public ResponseEntity<User> authenticateUser(@RequestParam @NotNull String username, @RequestParam @NotNull String password) {
        log.trace("authenticateUser");

        User authenticatedUser = userService.authenticateUser(username, password);

        return ResponseEntity.ok(authenticatedUser);

    }
    
   
    @RequestMapping(value = "/logout", method = RequestMethod.POST)
    public String logout() {
        // Cierra la sesión
        //session.invalidate();
        return "Sesión cerrada";
    }




    @PostMapping("/resetPassword")
    public void resetPassword(@RequestParam @NotNull String email) {
        log.trace("resetPassword");
         userService.resetPassword(email);
    }

    @PostMapping("/updateUserData")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<User> updateUserData(@RequestParam @NotNull Long id, @RequestParam @NotNull String fullname, @RequestParam @NotNull String phoneNumber,@RequestParam @NotNull String address) {
        User updatedUser = userService.updateUserData(id,fullname,phoneNumber,address);
        try {
            return ResponseEntity.ok(updatedUser);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error", e);
        }

    }

    @PostMapping("/updateUserPassword")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Boolean> updatePassword(@RequestParam @NotNull Long id, @RequestParam @NotNull String password, @RequestParam @NotNull String newPassword) throws Exception {
        userService.updateUserPassword(id,password,newPassword);
        try {
            return new ResponseEntity<>(true, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Wrong password.", e);
        }

    }


    @DeleteMapping("{idAdministrator}/{ids}")
    public ResponseEntity<Boolean> deleteUsers(@PathVariable @NotNull Long idAdministrator, @PathVariable @NotNull   List<Long>ids) {
        if(!userService.deleteUsers(idAdministrator,ids)){
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
