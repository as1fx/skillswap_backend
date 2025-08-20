package com.nax.skillswap_backend.controller;

import com.nax.skillswap_backend.dto.ApiResponse;
import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.model.SwapRequest;
import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.service.SwapRequestService;
import com.nax.skillswap_backend.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

@RestController
@RequestMapping("/swap-requests")
@CrossOrigin(origins = "${frontend.url}")
@RequiredArgsConstructor
@Validated
public class SwapRequestController {
    @Autowired
    private final SwapRequestService swapRequestService;
    @Autowired
    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SwapRequest>>> getAllSwapRequests() {
        try {
            List<SwapRequest> swapRequests = swapRequestService.getAllSwapRequests();
            return ResponseEntity.ok(new ApiResponse<>(true, "Swap requests fetched successfully", swapRequests));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch swap requests: " + e.getMessage(), null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SwapRequest>> getSwapRequestById(@PathVariable Long id) {
        try {
            SwapRequest swapRequest = swapRequestService.getSwapRequestById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("SwapRequest", "id", id));
            return ResponseEntity.ok(new ApiResponse<>(true, "Swap request fetched successfully", swapRequest));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch swap request: " + e.getMessage(), null));
        }
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userService.getUserByUsername(username);
    }

    @GetMapping("/user")
    public ResponseEntity<ApiResponse<List<SwapRequest>>> getSwapRequestsForCurrentUser() {
        try {
            User user = getCurrentUser();
            List<SwapRequest> swapRequests = swapRequestService.getSwapRequestsByUser(user);
            return ResponseEntity.ok(new ApiResponse<>(true, "User swap requests fetched successfully", swapRequests));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch user swap requests: " + e.getMessage(), null));
        }
    }

    @GetMapping("/user/pending")
    public ResponseEntity<ApiResponse<List<SwapRequest>>> getPendingSwapRequestsForCurrentUser() {
        try {
            User user = getCurrentUser();
            List<SwapRequest> swapRequests = swapRequestService.getPendingSwapRequestsForUser(user);
            return ResponseEntity.ok(new ApiResponse<>(true, "Pending swap requests fetched successfully", swapRequests));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch pending swap requests: " + e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SwapRequest>> createSwapRequest(@RequestBody @Valid CreateSwapRequestRequest request) {
        try {
            User currentUser = getCurrentUser();
            SwapRequest swapRequest = swapRequestService.createSwapRequest(
                    currentUser.getId(),
                    request.getReceiverId(),
                    request.getOfferedSkillId(),
                    request.getDesiredSkillId(),
                    request.getMessage()
            );
            return ResponseEntity.ok(new ApiResponse<>(true, "Swap request created successfully", swapRequest));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to create swap request: " + e.getMessage(), null));
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<SwapRequest>> updateSwapRequestStatus(
            @PathVariable Long id,
            @RequestBody @Valid UpdateStatusRequest request) {
        try {
            User currentUser = getCurrentUser();
            SwapRequest updatedRequest = swapRequestService.updateSwapRequestStatus(id, request.getStatus(), currentUser.getId());
            return ResponseEntity.ok(new ApiResponse<>(true, "Swap request status updated successfully", updatedRequest));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to update swap request status: " + e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSwapRequest(@PathVariable Long id) {
        try {
            User currentUser = getCurrentUser();
            swapRequestService.deleteSwapRequest(id, currentUser.getId());
            return ResponseEntity.ok(new ApiResponse<>(true, "Swap request deleted successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to delete swap request: " + e.getMessage(), null));
        }
    }

    // Move DTOs to separate files for better organization
    @Getter
    @Setter
    public static class CreateSwapRequestRequest {
        @NotNull(message = "Receiver ID is required")
        private Long receiverId;

        @NotNull(message = "Offered skill ID is required")
        private Long offeredSkillId;

        @NotNull(message = "Desired skill ID is required")
        private Long desiredSkillId;

        @Size(max = 500, message = "Message cannot be longer than 500 characters")
        private String message;
    }

    @Getter
    @Setter
    public static class UpdateStatusRequest {
        @NotNull(message = "Status is required")
        private SwapRequest.SwapRequestStatus status;
    }
}
