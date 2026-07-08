package ru.lesson.guestbook.storage;

import java.util.ArrayList;
import java.util.List;
import ru.lesson.guestbook.model.Message;

public class MessageStorage {

    private static final List<Message> messages = new ArrayList<>();

    private static long nextId = 1;

    public static List<Message> findAll() {
        return messages;
    }

    public static Message save(String author, String text) {
        Message message = new Message(nextId++, author, text);
        messages.add(message);
        return message;
    }

    public static void delete(long id) {
        messages.removeIf(message -> message.getId() == id);
    }

    public static void clear() {
        messages.clear();
    }

}
