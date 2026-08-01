import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


// Course Class
class Course {

    String code;
    String title;
    String description;
    int capacity;
    String schedule;
    int registered;


    Course(String code, String title, String description,
           int capacity, String schedule) {

        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.registered = 0;
    }


    boolean addStudent() {

        if (registered < capacity) {
            registered++;
            return true;
        }

        return false;
    }


    void removeStudent() {

        if (registered > 0)
            registered--;

    }


    int availableSeats() {

        return capacity - registered;
    }

}



// Student Class

class Student {

    String id;
    String name;

    ArrayList<Course> registeredCourses;


    Student(String id, String name) {

        this.id = id;
        this.name = name;
        registeredCourses = new ArrayList<>();

    }


    void registerCourse(Course c) {

        registeredCourses.add(c);

    }


    void removeCourse(Course c) {

        registeredCourses.remove(c);

    }

}




// Main GUI Class

public class StudentCourseRegistrationSystem 
extends JFrame implements ActionListener {


    ArrayList<Course> courses = new ArrayList<>();

    Student student;


    JTable table;

    DefaultTableModel model;


    JButton addButton;
    JButton registerButton;
    JButton dropButton;
    JButton viewButton;



    public StudentCourseRegistrationSystem() {


        // Default Courses

        courses.add(new Course(
                "CS101",
                "Java Programming",
                "Object Oriented Programming",
                30,
                "10:00 AM"
        ));


        courses.add(new Course(
                "CS102",
                "Database Management",
                "SQL and DBMS",
                25,
                "12:00 PM"
        ));


        courses.add(new Course(
                "CS103",
                "Web Development",
                "HTML CSS JavaScript",
                40,
                "2:00 PM"
        ));



        student = new Student(
                "ST001",
                "Vikash"
        );



        setTitle("Student Course Registration System");

        setSize(900,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(new Color(25,25,25));

        add(panel);




        JLabel title = new JLabel(
                "STUDENT COURSE REGISTRATION SYSTEM"
        );


        title.setBounds(180,20,600,40);

        title.setFont(
                new Font("Arial",
                Font.BOLD,25)
        );

        title.setForeground(Color.WHITE);


        panel.add(title);





        model = new DefaultTableModel();


        model.addColumn("Course Code");
        model.addColumn("Title");
        model.addColumn("Description");
        model.addColumn("Capacity");
        model.addColumn("Available Seats");
        model.addColumn("Schedule");



        table = new JTable(model);


        JScrollPane scroll =
                new JScrollPane(table);


        scroll.setBounds(
                40,90,800,250
        );


        panel.add(scroll);



        loadCourses();





        addButton = new JButton("Add Course");

        registerButton = new JButton("Register");

        dropButton = new JButton("Drop Course");

        viewButton = new JButton("My Courses");




        addButton.setBounds(
                70,400,160,45
        );


        registerButton.setBounds(
                270,400,160,45
        );


        dropButton.setBounds(
                470,400,160,45
        );


        viewButton.setBounds(
                670,400,160,45
        );




        panel.add(addButton);

        panel.add(registerButton);

        panel.add(dropButton);

        panel.add(viewButton);




        addButton.addActionListener(this);

        registerButton.addActionListener(this);

        dropButton.addActionListener(this);

        viewButton.addActionListener(this);



        setVisible(true);

    }






    // Display Courses

    void loadCourses() {


        model.setRowCount(0);


        for(Course c : courses) {


            model.addRow(new Object[]{

                    c.code,
                    c.title,
                    c.description,
                    c.capacity,
                    c.availableSeats(),
                    c.schedule

            });

        }

    }






    // Add Course Function

    void addCourseDialog() {


        JTextField code =
                new JTextField();


        JTextField title =
                new JTextField();


        JTextField description =
                new JTextField();


        JTextField capacity =
                new JTextField();


        JTextField schedule =
                new JTextField();




        Object[] fields = {

                "Course Code:",
                code,

                "Course Title:",
                title,

                "Description:",
                description,

                "Capacity:",
                capacity,

                "Schedule:",
                schedule

        };



        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        fields,
                        "Add New Course",
                        JOptionPane.OK_CANCEL_OPTION
                );



        if(result == JOptionPane.OK_OPTION) {


            try {


                Course c =
                        new Course(
                                code.getText(),
                                title.getText(),
                                description.getText(),
                                Integer.parseInt(capacity.getText()),
                                schedule.getText()
                        );



                courses.add(c);


                loadCourses();



                JOptionPane.showMessageDialog(
                        this,
                        "Course Added Successfully"
                );


            }

            catch(Exception e) {


                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Course Details"
                );

            }

        }

    }






    // Register Course

    void registerCourse() {


        int row =
                table.getSelectedRow();



        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select Course First"
            );

            return;

        }



        Course c =
                courses.get(row);



        if(c.addStudent()) {


            student.registerCourse(c);


            JOptionPane.showMessageDialog(
                    this,
                    "Course Registered Successfully"
            );


        }

        else {


            JOptionPane.showMessageDialog(
                    this,
                    "No Seats Available"
            );

        }



        loadCourses();

    }







    // Drop Course

    void dropCourse() {


        int row =
                table.getSelectedRow();



        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select Course First"
            );

            return;

        }



        Course c =
                courses.get(row);



        if(student.registeredCourses.contains(c)) {


            student.removeCourse(c);

            c.removeStudent();


            JOptionPane.showMessageDialog(
                    this,
                    "Course Dropped Successfully"
            );

        }

        else {


            JOptionPane.showMessageDialog(
                    this,
                    "Course Not Registered"
            );

        }



        loadCourses();

    }






    // View Courses

    void viewMyCourses() {


        String result =
                "Student : "
                + student.name
                + "\n\n";


        if(student.registeredCourses.size()==0) {


            result += "No Courses Registered";

        }

        else {


            for(Course c :
                    student.registeredCourses) {


                result +=
                        c.code+" - "
                        +c.title
                        +"\n";

            }

        }


        JOptionPane.showMessageDialog(
                this,
                result
        );

    }







    public void actionPerformed(ActionEvent e) {


        if(e.getSource()==addButton) {

            addCourseDialog();

        }


        else if(e.getSource()==registerButton) {

            registerCourse();

        }


        else if(e.getSource()==dropButton) {

            dropCourse();

        }


        else if(e.getSource()==viewButton) {

            viewMyCourses();

        }

    }







    public static void main(String[] args) {


        new StudentCourseRegistrationSystem();

    }

}