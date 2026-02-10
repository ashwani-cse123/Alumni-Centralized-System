package com.alumni.Alumni.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alumni.Alumni.entity.FollowFollowing;
import com.alumni.Alumni.enums.FollowRequstStatus;

@Repository
public interface FollowFollowingRepository extends JpaRepository<FollowFollowing, Long> {

    Optional<FollowFollowing> findBySenderIdAndReciverId(Long senderId, Long reciverId);

    List<FollowFollowing> findByReciverIdAndStatus(Long reciverId, FollowRequstStatus status);

    List<FollowFollowing> findBySenderIdAndStatus(Long senderId, FollowRequstStatus status);

}
