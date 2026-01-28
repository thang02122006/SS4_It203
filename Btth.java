public class Btth {

    public static void main(String[] args) {

        // ===== DỮ LIỆU ĐẦU VÀO =====
        String bookId = "LIB-2026-S";
        String isbn = "0123456789";
        String rawTitle = "  cấu trúc dữ liệu và giải thuật ";
        String rawAuthor = "  Trần Văn Thắng ";
        String year = "2026";

        // ===== KIỂM CHUẨN =====
        if (!isValidBookId(bookId)) {
            System.out.println("Mã sách không hợp lệ!");
            return;
        }
        if (!isValidISBN(isbn)) {
            System.out.println("ISBN không hợp lệ!");
            return;
        }
        if (!isValidYear(year)) {
            System.out.println("Năm xuất bản không hợp lệ!");
            return;
        }

        // ===== CHUẨN HÓA =====
        String title = formatTitle(rawTitle);
        String author = formatTitle(rawAuthor);

        // ===== TRÍCH DẪN =====
        String citation = buildCitation(bookId, title, author, year);

        // ===== IN KẾT QUẢ =====
        System.out.println("----- KẾT QUẢ BIÊN MỤC -----");
        System.out.println("Mã sách chuẩn: " + bookId);
        System.out.println("ISBN-10: " + isbn);
        System.out.println("Tên sách: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println("Năm XB: " + year);
        System.out.println("Trích dẫn: " + citation);
        System.out.println("---------------------------");
    }

    // ===== PHẦN 1: REGEX =====
    public static boolean isValidBookId(String bookId) {
        return bookId.matches("LIB-\\d{4}-S");
    }

    public static boolean isValidISBN(String isbn) {
        return isbn.matches("\\d{10}");
    }

    public static boolean isValidYear(String year) {
        if (!year.matches("\\d{4}")) return false;
        return Integer.parseInt(year) <= 2026;
    }

    // ===== PHẦN 2: CHUẨN HÓA =====
    public static String formatTitle(String input) {
        input = input.trim();
        String[] words = input.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word.substring(0, 1).toUpperCase())
                    .append(word.substring(1).toLowerCase())
                    .append(" ");
        }
        return sb.toString().trim();
    }

    // ===== PHẦN 3: STRINGBUILDER =====
    public static String buildCitation(String bookId, String title, String author, String year) {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(bookId).append("] - ")
                .append(title).append(" - ")
                .append(author)
                .append(" (").append(year).append(")");
        return sb.toString();
    }
}
