package ru.potopaeva.NauJava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.potopaeva.NauJava.access.AnimeRepository;
import ru.potopaeva.NauJava.model.Anime;

@Service
public class AnimeServiceImpl implements AnimeServise{
    private final AnimeRepository animeRepository;

    @Autowired
    public AnimeServiceImpl(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    @Override
    public void addNewAnime(Long id, String name, String description, Integer countOfEpisodes, Double rating) {
        Anime anime=new Anime();
        anime.setId(id);
        anime.setName(name);
        anime.setDescription(description);
        anime.setCountOfEpisodes(countOfEpisodes);
        anime.setRating(rating);
        animeRepository.create(anime);
    }

    @Override
    public Anime findAnime(Long id) {
        return animeRepository.read(id);
    }

    @Override
    public void deleteAnime(Long id) {
        animeRepository.delete(id);
    }

    @Override
    public void changeAnimeInfo(Long id, String name, String description, Integer countOfEpisodes) {
        Anime anime=findAnime(id);
        anime.setId(id);
        anime.setName(name);
        anime.setDescription(description);
        anime.setCountOfEpisodes(countOfEpisodes);
        animeRepository.update(anime,id);
    }

    @Override
    public void addAnimeRating(Long id, Double rating) {
        Anime anime=findAnime(id);
        anime.setRating(anime.getRating()+rating);
        animeRepository.update(anime,id);
    }
}
