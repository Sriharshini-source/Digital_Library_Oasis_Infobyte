import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// Book Class
class Book {
    int id;
    String title;
    String author;
    boolean issued;
    
    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public String toString() {
        return id + " | " + title + " | " + author + " | " + (issued ? "Issued" : "Available");
    }
}

// GUI Class
public class LibraryGUI extends JFrame {

    ArrayList<Book> books = new ArrayList<>();
    JTextArea displayArea;

    public LibraryGUI() {
        setTitle("Digital Library Management - Oasis Infobyte");

        // SET BOOK ICON (LOGO)
        //ImageIcon icon = new ImageIcon("books.png"); // your book image
        ImageIcon icon = new ImageIcon("G:\\Oasis_Infobyte projects\\books.png");
        setIconImage(icon.getImage());

        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        //HEADER 
        JLabel header = new JLabel("DIGITAL LIBRARY MANAGEMENT", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setOpaque(true);
        header.setBackground(new Color(44, 62, 80));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(header, BorderLayout.NORTH);

        // DISPLAY AREA
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        displayArea.setBackground(new Color(236, 240, 241));
        displayArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        displayArea.setEditable(false);

        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // BUTTON PANEL 
        JPanel panel = new JPanel(new GridLayout(2, 3, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(52, 73, 94));

        JButton addBtn = createButton("Add Book", new Color(46, 204, 113));
        JButton viewBtn = createButton("View Books", new Color(52, 152, 219));
        JButton searchBtn = createButton("Search Book", new Color(155, 89, 182));
        JButton issueBtn = createButton("Issue Book", new Color(241, 196, 15));
        JButton returnBtn = createButton("Return Book", new Color(230, 126, 34));
        JButton deleteBtn = createButton("Delete Book", new Color(231, 76, 60));

        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(searchBtn);
        panel.add(issueBtn);
        panel.add(returnBtn);
        panel.add(deleteBtn);

        add(panel, BorderLayout.SOUTH);

        // ACTIONS 
        addBtn.addActionListener(e -> addBook());
        viewBtn.addActionListener(e -> viewBooks());
        searchBtn.addActionListener(e -> searchBook());
        issueBtn.addActionListener(e -> issueBook());
        returnBtn.addActionListener(e -> returnBook());
        deleteBtn.addActionListener(e -> deleteBook());
    }

    // Button Styling
    JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        return btn;
    }

    // FUNCTIONS
    void addBook() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID:"));
            String title = JOptionPane.showInputDialog("Enter Title:");
            String author = JOptionPane.showInputDialog("Enter Author:");

            books.add(new Book(id, title, author));
            displayArea.setText("Book Added Successfully!");
        } catch (Exception e) {
            displayArea.setText("Invalid Input!");
        }
    }

    void viewBooks() {
        displayArea.setText("");
        if (books.isEmpty()) {
            displayArea.setText("⚠ No books available.");
            return;
        }
        for (Book b : books) {
            displayArea.append(b + "\n");
        }
    }

    void searchBook() {
        String title = JOptionPane.showInputDialog("Enter Book Title:");
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                displayArea.setText("Found:\n" + b);
                return;
            }
        }
        displayArea.setText("Book not found!");
    }

    void issueBook() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID:"));
        for (Book b : books) {
            if (b.id == id && !b.issued) {
                b.issued = true;
                displayArea.setText("Book Issued!");
                return;
            }
        }
        displayArea.setText("Book not available!");
    }

    void returnBook() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID:"));
        for (Book b : books) {
            if (b.id == id && b.issued) {
                b.issued = false;
                displayArea.setText("Book Returned!");
                return;
            }
        }
        displayArea.setText("Invalid Return!");
    }

    void deleteBook() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID:"));
        books.removeIf(b -> b.id == id);
        displayArea.setText("Book Deleted!");
    }

    public static void main(String[] args) {
        new LibraryGUI().setVisible(true);
    }
}