package com.clearchit.repository;

import com.clearchit.model.ChitGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ChitGroupRepository extends JpaRepository<ChitGroup, Long> {

    // Groups the member hosts (owns) or belongs to, newest first.
    @Query("""
            SELECT g
            FROM ChitGroup g
            WHERE g.owner.id = :memberId
            OR EXISTS (
                SELECT m.id
                FROM ChitGroupMember m
                WHERE m.chitGroup = g
                AND m.member.id = :memberId
            )
            ORDER BY g.id DESC
            """)
    List<ChitGroup> findRelatedToMember(
            @Param("memberId") Long memberId
    );
}
