import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    private SortedList sortedList;
    private JTextField inputField;
    private JTextField searchField;
    private JTextArea outputArea;

    public MainGUI() {
        sortedList = new SortedList();

        setTitle("Sorted List (Binary Search)");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(3, 1));

        JPanel addPanel = new JPanel();
        inputField = new JTextField(20);
        JButton addButton = new JButton("Add Item");
        addPanel.add(new JLabel("Add string:"));
        addPanel.add(inputField);
        addPanel.add(addButton);

        JPanel searchPanel = new JPanel();
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchPanel.add(new JLabel("Search string:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        topPanel.add(addPanel);
        topPanel.add(searchPanel);
        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> searchItem());
    }

    private void addItem() {
        String value = inputField.getText().trim();

        if (value.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a string to add.");
            return;
        }

        sortedList.add(value);
        outputArea.append("Added: " + value + "\n");
        outputArea.append("Current List:\n" + sortedList + "\n");

        inputField.setText("");
    }

    private void searchItem() {
        String target = searchField.getText().trim();

        if (target.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a string to search.");
            return;
        }

        int resultIndex = sortedList.search(target);

        if (resultIndex < sortedList.getData().size() &&
                sortedList.getData().get(resultIndex).equalsIgnoreCase(target)) {
            outputArea.append("Search: \"" + target + "\" FOUND at index " + resultIndex + "\n\n");
        } else {
            outputArea.append("Search: \"" + target + "\" NOT found.\n");
            outputArea.append("It would be inserted at index " + resultIndex + "\n\n");
        }

        searchField.setText("");
    }
}
