package com.taskflow.api.repository;

import com.taskflow.api.entity.Task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("""
            SELECT t FROM Task t
            WHERE (:title IS NULL OR
                   LOWER(t.title) LIKE LOWER(CONCAT('%', :title, '%')))
            AND (:status IS NULL OR
                 LOWER(t.status) = LOWER(:status))
            """)
    Page<Task> searchAndFilter(
            @Param("title") String title,
            @Param("status") String status,
            Pageable pageable
    );
}