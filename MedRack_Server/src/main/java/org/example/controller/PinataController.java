package org.example.controller;

import org.example.dto.ApiResponse;
import org.example.dto.PinataResponse;
import org.example.entity.User;
import org.example.repository.UserRepository;
//import org.example.service.BlockchainService;
import org.example.service.PinataService;
import org.example.service.UploadHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pinata")
@CrossOrigin(origins = "http://localhost:3000")
public class PinataController {


  //  private BlockchainService blockchainService;

    @Autowired
    private PinataService pinataService;

    @Autowired
    private UploadHistoryService uploadHistoryService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/upload")
    public ResponseEntity<PinataResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal UserDetails principal) {

        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            if (file.getSize() > 100 * 1024 * 1024) { // 100 MB limit
                return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).build();
            }

            // ✅ Upload to Pinata
            PinataResponse response = pinataService.uploadFile(file);
            String ipfsCid = response.getIpfsHash();

            User user = null;

            // ✅ Fetch current user from DB
            if (principal != null) {
                user = userRepository.findByUsername(principal.getUsername())
                        .orElse(null);
                if (user != null) {
                    uploadHistoryService.saveUpload(
                            file.getOriginalFilename(),
                            ipfsCid,
                            file.getSize(),
                            user
                    );
                } else {
                    System.err.println("⚠️ Authenticated principal found, but user not in DB");
                }
            } else {
                System.err.println("⚠️ No principal found, upload history will have NULL user_id");
            }

            // ✅ Store CID on Blockchain
//            if (user != null) {
//                String txHash = blockchainService.storeCid(ipfsCid);
//                System.out.println("📌 CID stored on blockchain in tx: " + txHash);
//            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            System.err.println("❌ Error during upload: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/test")
    public ResponseEntity<ApiResponse<Map<String, Object>>> testConnection() {
        try {
            boolean isConnected = pinataService.testConnection();

            Map<String, Object> result = new HashMap<>();
            result.put("connected", isConnected);
            result.put("message", isConnected ? "Successfully connected to Pinata"
                    : "Failed to connect to Pinata");

            if (isConnected) {
                return ResponseEntity.ok(ApiResponse.success(result));
            } else {
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(ApiResponse.error("Unable to connect to Pinata"));
            }
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("connected", false);
            result.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error testing connection: " + e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("Pinata service is running"));
    }
}
