package com.phatakp.kpevents_service.members.repositories;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.models.CommitteeMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<CommitteeMember, Long> {
    @Query(value = "select c from CommitteeMember c " +
            "left join fetch c.user " +
            "where c.committee=:committee " +
            "order by c.user.firstName")
    List<CommitteeMember> getCommitteeMembersByCommittee( @Param("committee") Committee committee);


    @Query(value = "select c from CommitteeMember c " +
            "left join fetch c.user " +
            "where not c.isActive " +
            "order by c.user.firstName")
    List<CommitteeMember> getCommitteeMembersByIsActive();

    @Query(value = "select c from CommitteeMember c " +
            "left join fetch c.user " +
            "where c.user.clerkId=:userId " +
            "and c.committee=:committee ")
    Optional<CommitteeMember> findCommitteeMemberByUserAndCommittee(
            @Param("userId") String userId,
            @Param("committee") Committee committee
    );
}
