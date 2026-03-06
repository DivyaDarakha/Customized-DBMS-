import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

// ============================================================================
//                             Employee Class
// ============================================================================
class Employee
{
    public int Eno;
    public String Ename;
    public int Eage;
    public String Eaddress;
    public int Esalary;

    public static int Counter;

    static {
        Counter = 1;
    }

    public Employee(String name, int age, String addr, int salary)
    {
        Eno = Counter++;
        Ename = name;
        Eage = age;
        Eaddress = addr;
        Esalary = salary;
    }
}

// ============================================================================
//                        Marvellous DBMS Backend Class
// ============================================================================
class MarvellousDBMS
{
    public LinkedList<Employee> lobj;

    public MarvellousDBMS()
    {
        lobj = new LinkedList<Employee>();
    }

    public void InsertIntoTable(String name, int age, String address, int salary)
    {
        Employee eobj = new Employee(name, age, address, salary);
        lobj.addLast(eobj);
    }

    public Employee SelectSpecific(int id)
    {
        for(Employee e : lobj)
            if(e.Eno == id)
                return e;
        return null;
    }

    public Employee SelectSpecific(String name)
    {
        for(Employee e : lobj)
            if(name.equals(e.Ename))
                return e;
        return null;
    }

    public void DeleteData(String name)
    {
        Employee target = null;

        for(Employee e : lobj)
        {
            if(name.equals(e.Ename))
            {
                target = e;
                break;
            }
        }

        if(target != null)
            lobj.remove(target);
    }

    public void UpdateRecord(int id, String address)
    {
        for(Employee e : lobj)
        {
            if(e.Eno == id)
            {
                e.Eaddress = address;
                return;
            }
        }
    }
}

// ============================================================================
//                             GUI Class (Main)
// ============================================================================
public class MarvellousDBMS_GUI extends JFrame
{
    MarvellousDBMS db;

    JTextArea output;
    JTextField tName, tAge, tSalary, tAddress, tID;

    public MarvellousDBMS_GUI()
    {
        super("Marvellous DBMS – GUI Version");
        db = new MarvellousDBMS();

        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------------- TOP INPUT PANEL ----------------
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

        // ---------------- MIDDLE BUTTON PANEL ----------------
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

        // ---------------- OUTPUT AREA ----------------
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

    // ========================================================================
    //                            FEATURE METHODS
    // ========================================================================

    private void insertRecord()
    {
        try {
            db.InsertIntoTable(
                tName.getText(),
                Integer.parseInt(tAge.getText()),
                tAddress.getText(),
                Integer.parseInt(tSalary.getText())
            );
            output.setText("Record Inserted Successfully!");
        } catch(Exception ex) {
            output.setText("❌ Invalid input for insertion.");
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
            Employee e = db.SelectSpecific(id);

            if(e == null)
                output.setText("❌ Record not found.");
            else
                output.setText(e.Eno + "  " + e.Ename + "  " + e.Eaddress +
                               "  " + e.Eage + "  " + e.Esalary);

        } catch(Exception ex) {
            output.setText("❌ Enter a valid ID.");
        }
    }

    private void selectByName()
    {
        String name = tName.getText();
        Employee e = db.SelectSpecific(name);

        if(e == null)
            output.setText("❌ Record not found.");
        else
            output.setText(e.Eno + "  " + e.Ename + "  " + e.Eaddress +
                           "  " + e.Eage + "  " + e.Esalary);
    }

    private void deleteByName()
    {
        db.DeleteData(tName.getText());
        output.setText("✔ Record deleted (if existed)");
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
        if(db.lobj.size() == 0)
        {
            output.setText("No records available.");
            return;
        }

        int sum = 0;
        for(Employee e : db.lobj)
            sum += e.Esalary;

        output.setText("Average Salary = " + (sum / db.lobj.size()));
    }

    private void aggregateMax()
    {
        if(db.lobj.isEmpty())
        {
            output.setText("No data available.");
            return;
        }

        int max = db.lobj.get(0).Esalary;
        for(Employee e : db.lobj)
            if(e.Esalary > max)
                max = e.Esalary;

        output.setText("Maximum Salary = " + max);
    }

    private void aggregateMin()
    {
        if(db.lobj.isEmpty())
        {
            output.setText("No data available.");
            return;
        }

        int min = db.lobj.get(0).Esalary;
        for(Employee e : db.lobj)
            if(e.Esalary < min)
                min = e.Esalary;

        output.setText("Minimum Salary = " + min);
    }

    private void updateAddress()
    {
        try {
            int id = Integer.parseInt(tID.getText());
            String addr = tAddress.getText();

            db.UpdateRecord(id, addr);
            output.setText("✔ Address updated (if existed)");
        } catch(Exception ex) {
            output.setText("❌ Invalid update request.");
        }
    }

    private void deleteTable()
    {
        db.lobj.clear();
        output.setText("✔ Database cleared!");
    }

    // ========================================================================
    //                                MAIN
    // ========================================================================
    public static void main(String[] args)
    {
        new MarvellousDBMS_GUI();
    }
}
