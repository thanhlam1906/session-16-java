package Bai_3;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChatService {
    private List<Message> messages = new ArrayList<>();

    public void sendMessage(String sender, String content) {
        messages.add(new Message(sender, content));
    }

    public List<Message> getHistory() {
        return messages;
    }

    public List<Message> filterBySender(String sender) {
        return messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());
    }

    public List<Message> filterByDate(String dateInput) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDate date = LocalDate.parse(dateInput, formatter);
            return messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                    .collect(Collectors.toList());
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày. Vui lòng nhập lại theo dd/MM/yyyy.");
            return new ArrayList<>();
        }
    }
}

