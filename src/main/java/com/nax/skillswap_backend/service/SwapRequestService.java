package com.nax.skillswap_backend.service;

import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.model.SwapRequest;
import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.repository.SwapRequestRepository;
import com.nax.skillswap_backend.repository.UserRepository;
import com.nax.skillswap_backend.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SwapRequestService {

    @Autowired
    private SwapRequestRepository swapRequestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Transactional(readOnly = true)
    public List<SwapRequest> getAllSwapRequests() {
        return swapRequestRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<SwapRequest> getSwapRequestById(Long id) {
        return swapRequestRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<SwapRequest> getSwapRequestsByUser(User user) {
        return swapRequestRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public List<SwapRequest> getPendingSwapRequestsForUser(User user) {
        return swapRequestRepository.findByReceiverAndStatus(user, SwapRequest.SwapRequestStatus.PENDING);
    }

    @Transactional
    public SwapRequest createSwapRequest(Long requesterId, Long receiverId, 
                                       Long offeredSkillId, Long desiredSkillId, String message) {
        User requester = userRepository.findById(requesterId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", requesterId));
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", receiverId));

        // Validate that users are different
        if (requesterId.equals(receiverId)) {
            throw new BadRequestException("Cannot create swap request with yourself");
        }

        Skill offeredSkill = skillRepository.findById(offeredSkillId)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", offeredSkillId));
        Skill desiredSkill = skillRepository.findById(desiredSkillId)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", desiredSkillId));

        // Validate that requester owns the offered skill
        if (!requester.getSkills().contains(offeredSkill)) {
            throw new BadRequestException("You don't have the skill you're offering");
        }

        // Validate that receiver owns the desired skill
        if (!receiver.getSkills().contains(desiredSkill)) {
            throw new BadRequestException("The receiver doesn't have the skill you're requesting");
        }

        // Check for existing pending requests between these users for these skills
        boolean existingRequest = swapRequestRepository.existsByRequesterAndReceiverAndOfferedSkillAndDesiredSkillAndStatus(
                requester, receiver, offeredSkill, desiredSkill, SwapRequest.SwapRequestStatus.PENDING);
        if (existingRequest) {
            throw new BadRequestException("A pending swap request already exists for these skills");
        }

        SwapRequest swapRequest = new SwapRequest();
        swapRequest.setRequester(requester);
        swapRequest.setReceiver(receiver);
        swapRequest.setOfferedSkill(offeredSkill);
        swapRequest.setDesiredSkill(desiredSkill);
        swapRequest.setMessage(message);
        swapRequest.setStatus(SwapRequest.SwapRequestStatus.PENDING);
        swapRequest.setCreatedAt(LocalDateTime.now());
        swapRequest.setUpdatedAt(LocalDateTime.now());

        return swapRequestRepository.save(swapRequest);
    }

    @Transactional
    public SwapRequest updateSwapRequestStatus(Long requestId, SwapRequest.SwapRequestStatus newStatus, Long userId) {
        return null;
    }

    // Add method to find active swap requests between users
    @Transactional(readOnly = true)
    public List<SwapRequest> findActiveRequestsBetweenUsers(Long user1Id, Long user2Id) {
        return swapRequestRepository.findByRequesterIdAndReceiverIdAndStatus(
                user1Id, user2Id, SwapRequest.SwapRequestStatus.PENDING);
    }

    public void deleteSwapRequest(Long id, Long id1) {
    }
}
