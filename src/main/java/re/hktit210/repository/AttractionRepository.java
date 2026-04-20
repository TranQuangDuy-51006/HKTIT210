package re.hktit210.repository;

import org.springframework.stereotype.Repository;
import re.hktit210.model.Attraction;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AttractionRepository {

    private List<Attraction> list = new ArrayList<>();
    private Long currentId = 1L;

    public List<Attraction> findAll() {
        return list;
    }

    public Attraction findById(Long id) {
        return list.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void save(Attraction a) {
        if (a.getId() == null) {
            a.setId(currentId++);
            list.add(a);
        } else {
            update(a);
        }
    }

    public void update(Attraction a) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(a.getId())) {
                list.set(i, a);
            }
        }
    }

    public void delete(Long id) {
        list.removeIf(a -> a.getId().equals(id));
    }
}