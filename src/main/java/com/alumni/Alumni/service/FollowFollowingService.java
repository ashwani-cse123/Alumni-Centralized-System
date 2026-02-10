package com.alumni.Alumni.service;

import java.util.List;

import com.alumni.Alumni.responseDto.AllFollowerRequestByUserid;
import com.alumni.Alumni.responseDto.FollowStatusResponse;
import com.alumni.Alumni.responseDto.FollowerFollowingResponse;

public interface FollowFollowingService {

    String sendFollowRequsst(Long senderId ,Long reciverId);

    String acceptFollowRequest(Long requestId, Long userId);

    FollowStatusResponse getStatusBySenderIdAndReciverId(Long senderId,Long reciverId);

    String rejectFollowRequest(Long requestId, Long userId);

    List<FollowerFollowingResponse> getFollowers(Long userId);

    List<FollowerFollowingResponse> getFollowing(Long userId);

    List<AllFollowerRequestByUserid> getAllFollowRequest(Long userId);

    String unfollow(Long senderId, Long receiverId);

}
