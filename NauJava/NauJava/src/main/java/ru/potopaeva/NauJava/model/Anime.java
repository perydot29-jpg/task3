package ru.potopaeva.NauJava.model;

public class Anime {
    private Long id;
    private String name;
    private String description;
    private Integer countOfEpisodes;
    private Double rating;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCountOfEpisodes() {
        return countOfEpisodes;
    }

    public void setCountOfEpisodes(Integer countOfEpisodes) {
        this.countOfEpisodes = countOfEpisodes;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}
