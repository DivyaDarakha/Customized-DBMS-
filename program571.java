import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class MarvellousDBMS_GUI extends JFrame
{
    MarvellousDBMS db;

    JTextArea output;
    JTextField tName, tAge, tSalary, tAddress, tID;

    public MarvellousDBMS_GUI()
    {
        super("Marvellous DBMS – GUI Version");
        db = new MarvellousDBMS();

        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --------- TOP INPUT PANEL ----------
        JPanel inputPanel = new JPanel(new GridLayout(2,5,5,5));
        
        tName = new JTextField();
        tAge = new JTextField();
        tSalary = new JTextField();
        tAddress = new JTextField();
        tID = new JTextField();

        inputPanel.add(new JLabel("Name"));
        inputPanel.add(new JLabel("Age"));
        inputPanel.add(new JLabel("Salary"));
        inputPanel.add(new JLabel("Address"));
        inputPanel.add(new JLabel("Employee ID"));

        inputPanel.add(tName);
        inputPanel.add(tAge);
        inputPanel.add(tSalary);
        inputPanel.add(tAddress);
        inputPanel.add(tID);

        add(inputPanel, BorderLayout.NORTH);

        // --------- MIDDLE BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel(new GridLayout(4,4,5,5));

        addButton(buttonPanel, "Insert", e -> insertRecord());
        addButton(buttonPanel, "Display All", e -> displayAll());
        addButton(buttonPanel, "Select By ID", e -> selectByID());
        addButton(buttonPanel, "Select By Name", e -> selectByName());

        addButton(buttonPanel, "Delete By Name", e -> deleteByName());
        addButton(buttonPanel, "Count Records", e -> aggregateCount());
        addButton(buttonPanel, "Sum Salary", e -> aggregateSum());
        addButton(buttonPanel, "Average Salary", e -> aggregateAvg());

        addButton(buttonPanel, "Max Salary", e -> aggregateMax());
        addButton(buttonPanel, "Min Salary", e -> aggregateMin());
        addButton(buttonPanel, "Update Address", e -> updateAddress());
        addButton(buttonPanel, "Delete Table", e -> deleteTable());

        add(buttonPanel, BorderLayout.CENTER);

        // --------- OUTPUT AREA ----------
        output = new JTextArea();
        output.setEditable(false);
        add(new JScrollPane(output), BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addButton(JPanel panel, String text, ActionListener a)
    {
        JButton b = new JButton(text);
        b.addActionListener(a);
        panel.add(b);
    }

    // ---------------- Feature Methods --------------------

    private void insertRecord()
    {
        try {
            String name = tName.getText();
            int age = Integer.parseInt(tAge.getText());
            int salary = Integer.parseInt(tSalary.getText());
            String address = tAddress.getText();

            db.InsertIntoTable(name, age, address, salary);
            output.setText("Record Inserted Successfully.");
        } catch(Exception ex) {
            output.setText("Invalid input for insertion.");
        }
    }

    private void displayAll()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("No\tName\tAddress\tAge\tSalary\n");

        for(Employee e : db.lobj)
        {
            sb.append(e.Eno + "\t" + e.Ename + "\t" + e.Eaddress + "\t" +
                      e.Eage + "\t" + e.Esalary + "\n");
        }

        output.setText(sb.toString());
    }

    private void selectByID()
    {
        try {
            int id = Integer.parseInt(tID.getText());
            for(Employee e : db.lobj)
            {
                if(e.Eno == id)
                {
                    output.setText(e.Eno + " " + e.Ename + " " + e.Eage +
                                   " " + e.Eaddress + " " + e.Esalary);
                    return;
                }
            }
            output.setText("Record not found.");
        } catch(Exception ex) {
            output.setText("Enter a valid ID.");
        }
    }

    private void selectByName()
    {
        String name = tName.getText();
        for(Employee e : db.lobj)
        {
            if(name.equals(e.Ename))
            {
                output.setText(e.Eno + " " + e.Ename + " " + e.Eage +
                               " " + e.Eaddress + " " + e.Esalary);
                return;
            }
        }
        output.setText("Record not found.");
    }

    private void deleteByName()
    {
        String name = tName.getText();
        db.DeleteData(name);
        output.setText("Record Deleted (if existed).");
    }

    private void aggregateCount()
    {
        output.setText("Total Records: " + db.lobj.size());
    }

    private void aggregateSum()
    {
        int sum = 0;
        for(Employee e : db.lobj)
            sum += e.Esalary;

        output.setText("Total Salary Sum = " + sum);
    }

    private void aggregateAvg()
    {
        int sum = 0;
        for(Employee e : db.lobj)
            sum += e.Esalary;

        if(db.lobj.size() == 0)
            output.setText("No records to calculate average.");
        else
            output.setText("Average Salary = " + (sum / db.lobj.size()));
    }

    private void aggregateMax()
    {
        if(db.lobj.size() == 0) {
            output.setText("No records available.");
            return;
        }

        int max = db.lobj.get(0).Esalary;
        for(Employee e : db.lobj)
            if(e.Esalary > max) max = e.Esalary;

        output.setText("Max Salary = " + max);
    }

    private void aggregateMin()
    {
        if(db.lobj.size() == 0) {
            output.setText("No records available.");
            return;
        }

        int min = db.lobj.get(0).Esalary;
        for(Employee e : db.lobj)
            if(e.Esalary < min) min = e.Esalary;

        output.setText("Min Salary = " + min);
    }

    private void updateAddress()
    {
        try {
            int id = Integer.parseInt(tID.getText());
            String address = tAddress.getText();

            db.UpdateRecord(id, address);
            output.setText("Record updated (if existed).");

        } catch(Exception ex) {
            output.setText("Invalid data for update.");
        }
    }

    private void deleteTable()
    {
        db.lobj.clear();
        output.setText("Database cleared.");
    }

    public static void main(String[] args)
    {
        new MarvellousDBMS_GUI();
    }
}
