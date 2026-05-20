import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.Scanner;
import javax.swing.*;

public class FinanceGUI extends JFrame
        implements ActionListener {

    JButton incomeButton,
            expenseButton,
            balanceButton,
            historyButton,
            statisticsButton;

    JTextArea area;

    JLabel titleLabel,
            quoteLabel;

    double balance = 0;

    double totalIncome = 0;

    double totalExpense = 0;

    String history = "";

    // API Method
    public String getQuote() {

        try {

            URL url =
                    new URL(
                            "https://zenquotes.io/api/random"
                    );

            Scanner sc =
                    new Scanner(
                            url.openStream()
                    );

            String data = "";

            while(sc.hasNext()) {

                data += sc.nextLine();
            }

            sc.close();

            int start =
                    data.indexOf("q\":\"") + 4;

            int end =
                    data.indexOf("\",\"a");

            return data.substring(start,end);

        } catch(Exception e) {

            return "Track Your Expenses Daily!";
        }
    }

    public FinanceGUI() {

        setTitle(
                "Smart Personal Finance Tracker"
        );

        setSize(650,550);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        // Background Color
        getContentPane().setBackground(
                Color.WHITE
        );

        // Title
        titleLabel = new JLabel(
                "Personal Finance Tracker"
        );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        titleLabel.setForeground(
                new Color(44,62,80)
        );

        titleLabel.setBounds(
                140,20,400,40
        );

        add(titleLabel);

        // Quote Label
        quoteLabel = new JLabel(
                getQuote()
        );

        quoteLabel.setForeground(
                new Color(52,152,219)
        );

        quoteLabel.setBounds(
                50,70,550,30
        );

        add(quoteLabel);

        // Income Button
        incomeButton = new JButton(
                "Add Income"
        );

        incomeButton.setBounds(
                50,130,220,50
        );

        incomeButton.setBackground(
                new Color(39,174,96)
        );

        incomeButton.setForeground(
                Color.WHITE
        );

        incomeButton.setFocusPainted(false);

        incomeButton.addActionListener(this);

        add(incomeButton);

        // Expense Button
        expenseButton = new JButton(
                "Add Expense"
        );

        expenseButton.setBounds(
                330,130,220,50
        );

        expenseButton.setBackground(
                new Color(231,76,60)
        );

        expenseButton.setForeground(
                Color.WHITE
        );

        expenseButton.setFocusPainted(false);

        expenseButton.addActionListener(this);

        add(expenseButton);

        // Balance Button
        balanceButton = new JButton(
                "View Balance"
        );

        balanceButton.setBounds(
                50,220,220,50
        );

        balanceButton.setBackground(
                new Color(52,152,219)
        );

        balanceButton.setForeground(
                Color.WHITE
        );

        balanceButton.setFocusPainted(false);

        balanceButton.addActionListener(this);

        add(balanceButton);

        // History Button
        historyButton = new JButton(
                "Transaction History"
        );

        historyButton.setBounds(
                330,220,220,50
        );

        historyButton.setBackground(
                new Color(142,68,173)
        );

        historyButton.setForeground(
                Color.WHITE
        );

        historyButton.setFocusPainted(false);

        historyButton.addActionListener(this);

        add(historyButton);

        // Statistics Button
        statisticsButton = new JButton(
                "Show Statistics"
        );

        statisticsButton.setBounds(
                180,310,220,50
        );

        statisticsButton.setBackground(
                new Color(241,196,15)
        );

        statisticsButton.setForeground(
                Color.BLACK
        );

        statisticsButton.setFocusPainted(false);

        statisticsButton.addActionListener(this);

        add(statisticsButton);

        // Text Area
        area = new JTextArea();

        area.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        area.setBackground(
                new Color(245,245,245)
        );

        area.setForeground(
                Color.BLACK
        );

        JScrollPane pane =
                new JScrollPane(area);

        pane.setBounds(
                50,390,500,100
        );

        add(pane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        String action =
                e.getActionCommand();

        switch(action) {

            case "Add Income":

                String income =
                        JOptionPane.showInputDialog(
                                "Enter Income Amount"
                        );

                double incomeAmount =
                        Double.parseDouble(income);

                balance =
                        balance + incomeAmount;

                totalIncome =
                        totalIncome + incomeAmount;

                history +=
                        "Income Added : Rs."
                        + incomeAmount
                        + "\n";

                JOptionPane.showMessageDialog(
                        this,
                        "Income Added Successfully!"
                );

                break;

            case "Add Expense":

                String expense =
                        JOptionPane.showInputDialog(
                                "Enter Expense Amount"
                        );

                double expenseAmount =
                        Double.parseDouble(expense);

                if(expenseAmount > balance) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Insufficient Balance!"
                    );

                    return;
                }

                balance =
                        balance - expenseAmount;

                totalExpense =
                        totalExpense + expenseAmount;

                history +=
                        "Expense Added : Rs."
                        + expenseAmount
                        + "\n";

                JOptionPane.showMessageDialog(
                        this,
                        "Expense Added Successfully!"
                );

                break;

            case "View Balance":

                area.setText(
                        "Current Balance : Rs."
                        + balance
                );

                break;

            case "Transaction History":

                area.setText(history);

                break;

            case "Show Statistics":

                area.setText(
                        "Total Income : Rs."
                        + totalIncome
                        + "\n\n"
                        + "Total Expense : Rs."
                        + totalExpense
                        + "\n\n"
                        + "Savings : Rs."
                        + (totalIncome
                        - totalExpense)
                );

                break;
        }
    }

    public static void main(
            String[] args) {

        new FinanceGUI();
    }
}