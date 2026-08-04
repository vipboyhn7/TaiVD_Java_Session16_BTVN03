import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static final Scanner sc = new Scanner(System.in);
    public static final MessageManager chatManager = new MessageManager();
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        initSampleData();
        int choice = -1;
        do {
            System.out.println("\n=============== ỨNG DỤNG CHAT CONSOLE ===============");
            System.out.println("1. Gửi tin nhắn mới");
            System.out.println("2. Xem toàn bộ lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày (dd/MM/yyyy)");
            System.out.println("0. Thoát");
            System.out.println("=====================================================");

            choice = validInt("Hãy nhập chương trình mong muốn: ");

            switch (choice) {
                case 0 -> System.out.println("Thoát chương trình");
                case 1 -> sendMessage();
                case 2 -> chatManager.messagesHistory();
                case 3 -> filterChatBySender();
                case 4 -> filterChatByDate();
                default -> System.out.println("Hãy nhập chương trình từ 0-4 !");
            }

        } while (choice != 0);
    }

    private static void filterChatByDate() {
        System.out.println("Bắt đầu tìm kiếm theo ngày gửi");
        LocalDate date = validDate("Nhập ngày (dd/MM/yyyy): ");
        chatManager.filterChatByDate(date);
    }

    private static void filterChatBySender() {
        System.out.println("Bắt đầu tìm kiếm tin nhắn theo tên");
        String sender = validString("Nhập tên người gửi: ");

        chatManager.filterChatBySender(sender);
    }

    private static void sendMessage() {
        System.out.println("Bắt đầu gửi tin nhăn !!!");
        String sender = validString("Mời nhập tên người gửi: ");
        String content = validString("Nhập nội dung: ");

        chatManager.addMessage(new Message(sender, content));
    }

    private static String validString(String mess) {
        while (true) {
            System.out.print(mess);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                printError("Chuỗi ký tự không được để trống");
                continue;
            }
            return input;
        }
    }

    private static int validInt(String mess) {
        while (true) {
            System.out.print(mess);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                printError("Bạn phải nhập số nguyên !");
            }
        }
    }

    private static LocalDate validDate(String mess) {
        while (true) {
            System.out.print(mess);
            try {
                String input = sc.nextLine().trim();
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                printError("Nhập sai định dạng ngày! Vui lòng nhập đúng định dạng (dd/MM/yyyy)");
            }
        }
    }

    private static void initSampleData() {
        chatManager.addMessage(new Message("Alice", "Chào mọi người!", LocalDateTime.of(2026, 8, 1, 9, 15)));
        chatManager.addMessage(new Message("Bob", "Hello Alice!", LocalDateTime.of(2026, 8, 1, 9, 20)));
        chatManager.addMessage(new Message("Alice", "Hôm nay làm bài tập Java nhé.", LocalDateTime.of(2026, 8, 4, 10, 0)));
        chatManager.addMessage(new Message("Charlie", "Oke Alice, bài này dùng Stream API.", LocalDateTime.of(2026, 8, 4, 10, 5)));
    }

    private static void printError(String message) {
        System.out.println("\u001B[31m" + message + "\n\u001B[0m");
    }
}
