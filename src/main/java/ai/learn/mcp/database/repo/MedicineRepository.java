package ai.learn.mcp.database.repo;

import ai.learn.mcp.database.entity.Medicine;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    List<Medicine> findByNameContainingIgnoreCase(String name);

    List<Medicine> findByGenericNameContainingIgnoreCase(String generic);

    @Query(""" 
            SELECT m FROM Medicine m 
            WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%')) 
            OR LOWER(m.genericName) LIKE LOWER(CONCAT('%', :name, '%'))
            """)
    Set<Medicine> searchByName(@Param("name") String name);

    List<Medicine> findByManufacturerContainingIgnoreCase(String manufacturer);
}
