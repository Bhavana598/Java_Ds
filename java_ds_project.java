package javaprograms;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class java_ds_project {

    public static void main(String[] args) {

        class StudentNode {
            int id, age;
            String name, course;
            StudentNode next;

            StudentNode(int id, String name, int age, String course) {
                this.id = id;
                this.name = name;
                this.age = age;
                this.course = course;
                this.next = null;
            }
        }

        class StudentLinkedList {
            StudentNode head;

            void insertEnd(int id, String name, int age, String course) {
                StudentNode newNode = new StudentNode(id, name, age, course);
                if (head == null) {
                    head = newNode;
                    return;
                }
                StudentNode temp = head;
                while (temp.next != null)
                    temp = temp.next;
                temp.next = newNode;
            }

            StudentNode searchById(int id) {
                StudentNode temp = head;
                while (temp != null) {
                    if (temp.id == id)
                        return temp;
                    temp = temp.next;
                }
                return null;
            }

            boolean deleteById(int id) {
                if (head == null) return false;
                if (head.id == id) {
                    head = head.next;
                    return true;
                }
                StudentNode temp = head;
                while (temp.next != null && temp.next.id != id)
                    temp = temp.next;

                if (temp.next == null) return false;

                temp.next = temp.next.next;
                return true;
            }

            String displayAll() {
                if (head == null)
                    return "No student records found.\n";

                StringBuilder sb = new StringBuilder();
                StudentNode temp = head;
                while (temp != null) {
                    sb.append("ID: ").append(temp.id)
                      .append(", Name: ").append(temp.name)
                      .append(", Age: ").append(temp.age)
                      .append(", Course: ").append(temp.course)
                      .append("\n");
                    temp = temp.next;
                }
                return sb.toString();
            }
        }

        StudentLinkedList list = new StudentLinkedList();

        JFrame frame = new JFrame("Student Record Management - Linked List");
        frame.setSize(800, 500);
        frame.setLayout(new BorderLayout(10, 5));

        JTextField idField, nameField, ageField, courseField;
        JTextField searchIdField;
        JTextArea displayArea;

        JPanel insertPanel = new JPanel(new GridBagLayout());
        insertPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        insertPanel.add(new JLabel("Student ID:"), c);
        c.gridx = 1;
        idField = new JTextField(10);
        insertPanel.add(idField, c);

        c.gridx = 0; c.gridy = 1;
        insertPanel.add(new JLabel("Name:"), c);
        c.gridx = 1;
        nameField = new JTextField(10);
        insertPanel.add(nameField, c);

        c.gridx = 0; c.gridy = 2;
        insertPanel.add(new JLabel("Age:"), c);
        c.gridx = 1;
        ageField = new JTextField(10);
        insertPanel.add(ageField, c);

        c.gridx = 0; c.gridy = 3;
        insertPanel.add(new JLabel("Course:"), c);
        c.gridx = 1;
        courseField = new JTextField(10);
        insertPanel.add(courseField, c);

        JButton insertBtn = new JButton("Insert");
        c.gridx = 1; c.gridy = 4;
        insertPanel.add(insertBtn, c);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 2));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search / Delete by ID"));
        searchPanel.setPreferredSize(new Dimension(800, 55));
        searchPanel.add(new JLabel("Student ID:"));
        searchIdField = new JTextField(10);
        searchPanel.add(searchIdField);
        JButton searchBtn = new JButton("Search");
        JButton deleteBtn = new JButton("Delete");
        searchPanel.add(searchBtn);
        searchPanel.add(deleteBtn);

        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBorder(BorderFactory.createTitledBorder("Student Records"));
        displayPanel.setPreferredSize(new Dimension(800, 550));
        displayArea = new JTextArea(8, 70);
        displayArea.setEditable(false);
        displayPanel.add(new JScrollPane(displayArea), BorderLayout.CENTER);

        frame.add(insertPanel, BorderLayout.NORTH);
        frame.add(searchPanel, BorderLayout.CENTER);
        frame.add(displayPanel, BorderLayout.SOUTH);

        insertBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String course = courseField.getText();

                    if (list.searchById(id) != null) {
                        JOptionPane.showMessageDialog(frame,
                            "Student ID already exists!",
                            "Duplicate ID",
                            JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    list.insertEnd(id, name, age, course);
                    displayArea.setText(list.displayAll());
                    JOptionPane.showMessageDialog(frame, "Student inserted successfully!");

                    idField.setText("");
                    nameField.setText("");
                    ageField.setText("");
                    courseField.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input! Please enter valid values.");
                }
            }
        });

        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(searchIdField.getText());
                    StudentNode found = list.searchById(id);
                    if (found != null) {
                        JOptionPane.showMessageDialog(frame, "Found:\nID: " + found.id +
                                "\nName: " + found.name +
                                "\nAge: " + found.age +
                                "\nCourse: " + found.course);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student ID not found!");
                    }
                    searchIdField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID input!");
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(searchIdField.getText());
                    boolean deleted = list.deleteById(id);
                    if (deleted) {
                        JOptionPane.showMessageDialog(frame, "Student deleted successfully!");
                        displayArea.setText(list.displayAll());
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student ID not found!");
                    }
                    searchIdField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID input!");
                }
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}