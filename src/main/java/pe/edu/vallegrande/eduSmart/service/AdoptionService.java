package pe.edu.vallegrande.eduSmart.service;

import org.springframework.stereotype.Service;
import pe.edu.vallegrande.eduSmart.model.Adoption;
import pe.edu.vallegrande.eduSmart.repository.AdoptionRepository;

import java.util.List;

@Service
public class AdoptionService {

    private final AdoptionRepository repository;

    public AdoptionService(AdoptionRepository repository) {
        this.repository = repository;
    }

    public List<Adoption> getAll() {
        return repository.findAll();
    }

    public Adoption save(Adoption adoption) {
        return repository.save(adoption);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
