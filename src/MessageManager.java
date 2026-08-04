import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    private final List<Message> messages = new ArrayList<>();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void sandMessage(String sender, String content) {
        Message mess = new Message(sender, content);
        messages.add(mess);
        System.out.println("Tin nhắn đã được gửi thành công !");
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public void messagesHistory() {
        if (messages.isEmpty()) {
            System.out.println("Lịch sử chat đang trống !");
            return;
        }

        System.out.println("------------ LỊCH SỬ TIN NHẮN ---------------");
        messages.forEach(System.out::println);
    }

    public void filterChatBySender(String sender) {
        if (messages.isEmpty()) {
            System.out.println("Lịch sử chat đang trống !");
            return;
        }

        System.out.printf("---------------- DANH SACH TIN NHẮN LỌC THEO NGƯỜI DÙNG: %s ------------------------%n", sender);
        List<Message> result = messages.stream()
                .filter(m -> m.getSender().toLowerCase().contains(sender.toLowerCase()))
                .toList();

        if (result.isEmpty()) {
            System.out.println("không tìm thấy đoạn thoại nào");
        } else {
            result.forEach(System.out::println);
        }
    }

    public void filterChatByDate(LocalDate date) {
        if (messages.isEmpty()) {
            System.out.println("Lịch sử chat đang trống !");
            return;
        }

        List<Message> result = messages.stream()
                .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                .toList();

        System.out.printf("--------------- DANH SÁCH TIN NHẮN HIỂN THỊ THEO NGÀY: %s ----------------------%n", date.format(formatter));
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy tin nhắn");
        } else {
            result.forEach(System.out::println);
        }
    }

}
