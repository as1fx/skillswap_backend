package com.nax.skillswap_backend.repository;

import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.model.SwapRequest;
import com.nax.skillswap_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SwapRequestRepository extends JpaRepository<SwapRequest, Long> {
    
    @Query("SELECT sr FROM SwapRequest sr WHERE sr.requester = :user OR sr.receiver = :user")
    List<SwapRequest> findByUser(@Param("user") User user);
    
    List<SwapRequest> findByRequester(User requester);
    
    List<SwapRequest> findByReceiver(User receiver);
    
    List<SwapRequest> findByStatus(SwapRequest.SwapRequestStatus status);
    
    List<SwapRequest> findByReceiverAndStatus(User receiver, SwapRequest.SwapRequestStatus status);

    List<SwapRequest> findByRequesterIdAndReceiverIdAndStatus(Long user1Id, Long user2Id, SwapRequest.SwapRequestStatus swapRequestStatus);

    boolean existsByRequesterAndReceiverAndOfferedSkillAndDesiredSkillAndStatus(User requester, User receiver, Skill offeredSkill, Skill desiredSkill, SwapRequest.SwapRequestStatus swapRequestStatus);
}
