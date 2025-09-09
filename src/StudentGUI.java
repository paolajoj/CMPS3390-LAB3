import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;

public class StudentGUI extends JFrame{
    private JPanel panel2;
    private JList<String> studentList;
    private JPanel studentInput;
    private JLabel labelFirstName;
    private JTextField inputFirstName;
    private JLabel labelLastName;
    private JTextField inputLastName;
    private JLabel labelStudentID;
    private JTextField inputStudentID;
    private JPanel studentActions;
    private JButton AddStudent;
    private JButton RemoveStudent;

    public StudentGUI(){
        setContentPane(panel2);
        setSize(500,500);
        setTitle("Student List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<String> studentListData =  new DefaultListModel<>();

        AddStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = inputFirstName.getText();
                String lastName = inputLastName.getText();
                String studentID = inputStudentID.getText();
                if(firstName.isBlank() || lastName.isBlank() || studentID.isBlank()) {
                    return;
                }

                String element = String.format("%s, %s, (%s)", firstName, lastName, studentID);
                studentListData.addElement(element);
                studentList.setModel((studentListData));

                inputFirstName.setText("");
                inputLastName.setText("");
                inputStudentID.setText("");

                inputFirstName.grabFocus();
            }
        });
        RemoveStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int studentIndex = studentList.getSelectedIndex();
                if(studentIndex < 0){
                    return;
                }

                studentListData.remove(studentIndex);
                studentList.setModel((studentListData));
            }
        });
    }
}
