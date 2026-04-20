package re.hktit210.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.hktit210.model.Attraction;
import re.hktit210.repository.AttractionRepository;

import java.util.List;

@Service
public class AttractionService {

    @Autowired
    private AttractionRepository repo;

    public List<Attraction> getAll() {
        return repo.findAll();
    }

    public Attraction findById(Long id) {
        return repo.findById(id);
    }

    public void save(Attraction a) {
        repo.save(a);
    }

    public void delete(Long id) {
        repo.delete(id);
    }


}
