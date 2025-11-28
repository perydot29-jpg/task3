package ru.potopaeva.NauJava.access;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.potopaeva.NauJava.model.Anime;

import java.util.List;

@Component
public class AnimeRepository implements CrudRepository<Anime,Long>{
    private final List<Anime> animeContainer;

    @Autowired
    public AnimeRepository(List<Anime> animeContainer) {
        this.animeContainer = animeContainer;
    }

    @Override
    public void create(Anime anime){
        animeContainer.add(anime);
    }

    @Override
    public Anime read(Long id) {
        return animeContainer.get(id.intValue()-1);
    }

    @Override
    public void update(Anime anime,Long id) {
        animeContainer.set(id.intValue()-1,anime);
    }

    @Override
    public void delete(Long id) {
        animeContainer.remove(id.intValue()-1);
    }
}
