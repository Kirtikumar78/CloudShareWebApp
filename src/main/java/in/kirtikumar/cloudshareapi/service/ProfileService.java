package in.kirtikumar.cloudshareapi.service;

import com.mongodb.DuplicateKeyException;
import in.kirtikumar.cloudshareapi.document.ProfileDocument;
import in.kirtikumar.cloudshareapi.dto.ProfileDTO;
import in.kirtikumar.cloudshareapi.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ProfileService {
    private final ProfileRepository profileRepository;

    public ProfileDTO createProfile(ProfileDTO profileDTO){
        ProfileDocument profile = ProfileDocument.builder()
                .clerkId(profileDTO.getClerkId())
                .email(profileDTO.getEmail())
                .firstName(profileDTO.getFirstName())
                .lastName(profileDTO.getLastName())
                .photoUrl(profileDTO.getPhotoUrl())
                .credits(5)
                .createdAt(Instant.now())
                .build();
        ProfileDocument savedProfile;

        try {
            savedProfile = profileRepository.save(profile);
        } catch (DuplicateKeyException e) {
            throw new RuntimeException("Email Already Exist");
        }
        return ProfileDTO.builder()
                .id(savedProfile.getId())
                .clerkId(savedProfile.getClerkId())
                .email(savedProfile.getEmail())
                .firstName(savedProfile.getFirstName())
                .lastName(savedProfile.getLastName())
                .photoUrl(savedProfile.getPhotoUrl())
                .credits(savedProfile.getCredits())
                .createdAt(savedProfile.getCreatedAt())
                .build();


    }
}
