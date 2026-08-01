import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class QuizApplication extends JFrame implements ActionListener {


    ArrayList<String> questions = new ArrayList<>();
    ArrayList<String[]> options = new ArrayList<>();
    ArrayList<Integer> answers = new ArrayList<>();


    int currentQuestion = 0;
    int score = 0;
    int time = 15;


    JLabel questionLabel;
    JLabel timerLabel;

    JRadioButton option1, option2, option3, option4;

    ButtonGroup group;

    JButton nextButton;
    JButton addQuestionButton;


    Timer timer;



    public QuizApplication(){


        // Default Questions

        addQuestion(
                "Which language is used for Android Development?",
                new String[]{"Java","Python","C++","HTML"},0);


        addQuestion(
                "Which data structure follows FIFO?",
                new String[]{"Stack","Queue","Tree","Graph"},1);


        addQuestion(
                "Which keyword is used for inheritance?",
                new String[]{"extends","implements","super","this"},0);



        setTitle("Professional Quiz Application");
        setSize(650,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JPanel panel=new JPanel();

        panel.setLayout(null);
        panel.setBackground(new Color(30,30,30));

        add(panel);



        JLabel title=new JLabel("ONLINE QUIZ APPLICATION");

        title.setBounds(150,20,400,40);
        title.setFont(new Font("Arial",Font.BOLD,25));
        title.setForeground(Color.WHITE);

        panel.add(title);



        timerLabel=new JLabel("Time : 15");

        timerLabel.setBounds(500,80,100,30);
        timerLabel.setForeground(Color.RED);
        timerLabel.setFont(new Font("Arial",Font.BOLD,16));

        panel.add(timerLabel);



        questionLabel=new JLabel();

        questionLabel.setBounds(50,90,450,40);
        questionLabel.setForeground(Color.WHITE);
        questionLabel.setFont(new Font("Arial",Font.BOLD,16));

        panel.add(questionLabel);



        option1=new JRadioButton();
        option2=new JRadioButton();
        option3=new JRadioButton();
        option4=new JRadioButton();



        option1.setBounds(80,160,400,30);
        option2.setBounds(80,200,400,30);
        option3.setBounds(80,240,400,30);
        option4.setBounds(80,280,400,30);



        group=new ButtonGroup();

        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);



        panel.add(option1);
        panel.add(option2);
        panel.add(option3);
        panel.add(option4);



        nextButton=new JButton("Submit Answer");

        nextButton.setBounds(220,340,180,40);

        panel.add(nextButton);


        addQuestionButton=new JButton("Add Question");

        addQuestionButton.setBounds(220,400,180,35);

        panel.add(addQuestionButton);



        nextButton.addActionListener(this);

        addQuestionButton.addActionListener(e -> addQuestionDialog());



        loadQuestion();


        setVisible(true);

    }





    // Add Question Function

    void addQuestion(String q,String[] opt,int correct){

        questions.add(q);
        options.add(opt);
        answers.add(correct);

    }




    // User Add Question GUI

    void addQuestionDialog(){


        JTextField qField=new JTextField();

        JTextField o1=new JTextField();
        JTextField o2=new JTextField();
        JTextField o3=new JTextField();
        JTextField o4=new JTextField();

        JTextField ans=new JTextField();



        Object[] fields={

                "Question:",qField,
                "Option 1:",o1,
                "Option 2:",o2,
                "Option 3:",o3,
                "Option 4:",o4,
                "Correct Option Number (0-3):",ans

        };



        int result=JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add New Question",
                JOptionPane.OK_CANCEL_OPTION
        );



        if(result==JOptionPane.OK_OPTION){


            try{


                int correct=Integer.parseInt(ans.getText());


                String[] op={

                        o1.getText(),
                        o2.getText(),
                        o3.getText(),
                        o4.getText()

                };


                addQuestion(
                        qField.getText(),
                        op,
                        correct
                );


                JOptionPane.showMessageDialog(
                        this,
                        "Question Added Successfully"
                );


            }

            catch(Exception e){

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input"
                );

            }

        }

    }







    void loadQuestion(){


        if(currentQuestion < questions.size()){


            questionLabel.setText(
                    (currentQuestion+1)+". "+
                    questions.get(currentQuestion)
            );


            String[] op =
                    options.get(currentQuestion);


            option1.setText(op[0]);
            option2.setText(op[1]);
            option3.setText(op[2]);
            option4.setText(op[3]);


            group.clearSelection();


            startTimer();

        }

        else{


            showResult();

        }

    }







    void startTimer(){


        time=15;


        timerLabel.setText("Time : "+time);



        if(timer!=null)
            timer.stop();



        timer=new Timer(1000,e->{


            time--;

            timerLabel.setText("Time : "+time);



            if(time==0){

                timer.stop();

                checkAnswer();

            }


        });



        timer.start();

    }








    void checkAnswer(){


        int selected=-1;


        if(option1.isSelected())
            selected=0;

        else if(option2.isSelected())
            selected=1;

        else if(option3.isSelected())
            selected=2;

        else if(option4.isSelected())
            selected=3;



        if(selected==answers.get(currentQuestion))
            score++;



        currentQuestion++;


        loadQuestion();

    }







    public void actionPerformed(ActionEvent e){


        timer.stop();

        checkAnswer();

    }







    void showResult(){


        JOptionPane.showMessageDialog(
                this,
                "Quiz Completed\n\n"+
                "Total Questions : "+questions.size()+
                "\nCorrect : "+score+
                "\nWrong : "+(questions.size()-score)+
                "\nScore : "+score+"/"+questions.size()
        );


        System.exit(0);

    }







    public static void main(String[] args){

        new QuizApplication();

    }

}