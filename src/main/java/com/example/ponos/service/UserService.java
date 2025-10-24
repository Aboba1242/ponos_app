package com.example.ponos.service;

import com.example.ponos.entity.Song;
import com.example.ponos.entity.User;
import com.example.ponos.repository.SongRepository;
import com.example.ponos.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;
    private SongRepository songRepository;
    private PasswordEncoder passwordEncoder;

    public User getUserByName(String username){
        Optional<User> user = userRepository.findByName(username);
        return user.get();
    }

    public User getUserById(long id){
        Optional<User> user = userRepository.findById(id);
        return user.get();
    }

    public void updateUser(User user){
        userRepository.save(user);
    }

    public void changeUserRole(String username, String newRole) {
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setRole(newRole);
        userRepository.save(user);
    }

    public String addUser(User user){
        if (user != null ){

            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("ROLE_USER");

            userRepository.save(user);
            return "User added successfully";

        }
        return "object user is null";
    }

    public void addSongToFavorites(long songId,User user){
        /*List<Song> songs = user.getFavoriteSongs();
        songs.add(getSongById(songId));
        user.setFavoriteSongs(songs);*/
    }

    public Song getSongById(long songId){
        Optional<Song> song = songRepository.findById(songId);
        if (song.isPresent()){
            return song.get();
        }
        else return new Song();
    }

    public String getAvatarPathAndSave(MultipartFile file,User user){
        try{
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFileName = user.getName() + extension;

            Path destination = Path.of("uploads/media").resolve(newFileName).normalize().toAbsolutePath();
            Files.copy(file.getInputStream(), destination);
            return newFileName;
        }catch (IOException e){
            return "images/1.jpg";
        }
    }

    public String encodePassword(String password){
        return passwordEncoder.encode(password);
    }

}
