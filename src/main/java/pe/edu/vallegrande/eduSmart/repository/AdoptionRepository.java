package pe.edu.vallegrande.eduSmart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.vallegrande.eduSmart.model.Adoption;

public interface AdoptionRepository extends JpaRepository<Adoption, Integer> {
}
