package ru.lesson.guestbook.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Message {

    private final long id;

    private final String author;

    private final String text;

}
