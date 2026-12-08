package com.fielddesk.Backend;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AreaRepository extends JpaRepository<Area, Long> {
List<Area>findByParentId(Long parentId);
}


  

