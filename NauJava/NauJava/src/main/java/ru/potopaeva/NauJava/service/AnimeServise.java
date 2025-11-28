package ru.potopaeva.NauJava.service;

import ru.potopaeva.NauJava.model.Anime;

public interface AnimeServise {
    void addNewAnime(Long id,String name,String description,Integer countOfEpisodes,Double rating);
    Anime findAnime(Long id);
    void deleteAnime(Long id);
    void changeAnimeInfo(Long id,String name,String description,Integer countOfEpisodes);
    void addAnimeRating(Long id ,Double rating);
}
