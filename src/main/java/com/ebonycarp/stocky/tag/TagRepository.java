package com.ebonycarp.stocky.tag;

import com.ebonycarp.stocky.dto.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
}

