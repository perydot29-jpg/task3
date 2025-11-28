package ru.potopaeva.NauJava;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.potopaeva.NauJava.service.AnimeServise;

@Component
public class CommandProcessor {
    private final AnimeServise animeServise;

    @Autowired
    public CommandProcessor(AnimeServise animeServise) {
        this.animeServise = animeServise;
    }

    public void processCommand(String input) {
        String[] cmd = input.split(" ");
        switch (cmd[0]) {
            case "create" -> {
                animeServise.addNewAnime(Long.valueOf(cmd[1]),cmd[2],cmd[3],Integer.valueOf(cmd[4]),Double.valueOf(cmd[5]));
                System.out.println("Пользователь успешно добавлен...");
            }
            case "find"->{
                animeServise.findAnime(Long.valueOf(cmd[1]));
            }
            case "update"->{
                animeServise.changeAnimeInfo(Long.valueOf(cmd[1]),cmd[2],cmd[3],Integer.valueOf(cmd[4]));
            }
            case "rate"->{
                animeServise.addAnimeRating(Long.valueOf(cmd[1]),Double.valueOf(cmd[2]));
            }
            case "delete"->{
                animeServise.deleteAnime(Long.valueOf(cmd[1]));
            }
            default -> System.out.println("Введена неизвестная команда...");
        }
    }
}
