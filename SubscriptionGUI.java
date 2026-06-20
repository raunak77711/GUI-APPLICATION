package Coursework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JFileChooser;
/**
 * SubscriptionGUI 
 *
 * @author Raunak Sharma
 * @version Final submission
 */
public class SubscriptionGUI extends JFrame implements ActionListener
{
    ArrayList<AIModel> planList = new ArrayList<AIModel>();

    // Text Fields
    JTextField tfModelName, tfPrice, tfParameterCount, tfContextWindow;
    JTextField tfAvailableTokens, tfPromptText, tfResponseLength;
    JTextField  tfIndexNumber;
    JTextField tfBuyPrompts;
    JTextField tfPromptTextPro;
    JTextField tfTeamSlots, tfAddMember, tfRemoveMember;

    // Panels that swap
    JPanel panelPersonal, panelPro, planDetailsPanel;

    // Tab buttons
    JButton btnPersonalTab, btnProTab;

    // Output
    JTextArea displayArea;

    public SubscriptionGUI()
    {
        setTitle("AI Subscription Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 660);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(28, 28, 28));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildLeft(),    BorderLayout.WEST);
        add(buildOutput(),  BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);

        showPersonalTab();
        setVisible(true);
    }

    // HEADER
    private JPanel buildHeader()
    {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        p.setBackground(new Color(20, 20, 20));
        JLabel title = new JLabel("Plan:");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(210, 210, 210));
        btnPersonalTab = new JButton("Personal Plan");
        btnProTab      = new JButton("Pro Plan");
        tabStyle(btnPersonalTab);
        tabStyle(btnProTab);
        btnPersonalTab.addActionListener(this);
        btnProTab.addActionListener(this);

        p.add(title);
        p.add(btnPersonalTab);
        p.add(btnProTab);
        return p;
    }

    // LEFT FIELDS
    private JPanel buildLeft()
    {
        JPanel main = new JPanel(new BorderLayout(10, 8));
        main.setBackground(new Color(28, 28, 28));
        main.setPreferredSize(new Dimension(390, 0));
        main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 8));

        // Common fields
        JPanel common = new JPanel(new GridLayout(4, 2, 10, 6));
        common.setBackground(new Color(38, 38, 38));
        common.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 55)),
                BorderFactory.createEmptyBorder(10, 15, 10, 11)));

        tfModelName      = new JTextField();
        tfPrice          = new JTextField();
        tfParameterCount = new JTextField();
        tfContextWindow  = new JTextField();

        common.add(lbl("Model Name:"));             common.add(field(tfModelName));
        common.add(lbl("Price (NPR/1L tokens):"));  common.add(field(tfPrice));
        common.add(lbl("Parameter Count (B):"));    common.add(field(tfParameterCount));
        common.add(lbl("Context Window (tokens):"));common.add(field(tfContextWindow));

        // Personal panel
        panelPersonal = new JPanel(new GridLayout(4, 2, 6, 6));
        panelPersonal.setBackground(new Color(38, 38, 38));
        panelPersonal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 55)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        tfAvailableTokens    = new JTextField();
        tfPromptText     = new JTextField();
        tfResponseLength = new JTextField();

        panelPersonal.add(lbl("Available Tokens:"));            panelPersonal.add(field(tfAvailableTokens));
        panelPersonal.add(lbl("Prompt Text:"));              panelPersonal.add(field(tfPromptText));
        panelPersonal.add(lbl("Response Length (tokens):")); panelPersonal.add(field(tfResponseLength));
        tfBuyPrompts = new JTextField();

        panelPersonal.add(lbl("Buy Tokens:"));
        panelPersonal.add(field(tfBuyPrompts));

        // Pro panel
        panelPro = new JPanel(new GridLayout(4, 2, 6, 6));
        panelPro.setBackground(new Color(38, 38, 38));
        panelPro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 55)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        tfTeamSlots    = new JTextField();
        tfAddMember    = new JTextField();
        tfRemoveMember = new JTextField();

        panelPro.add(lbl("Team Slots:"));    panelPro.add(field(tfTeamSlots));
        tfPromptTextPro = new JTextField();

        panelPro.add(lbl("Prompt Text:"));
        panelPro.add(field(tfPromptTextPro));
        panelPro.add(lbl("Add Member:"));    panelPro.add(field(tfAddMember));
        panelPro.add(lbl("Remove Member:")); panelPro.add(field(tfRemoveMember));

        planDetailsPanel = new JPanel(new CardLayout());
        planDetailsPanel.setBackground(new Color(28, 28, 28));
        planDetailsPanel.add(panelPersonal, "PERSONAL");
        planDetailsPanel.add(panelPro, "PRO");

        // Index panel
        JPanel indexPanel = new JPanel(new GridLayout(1, 2, 6, 6));
        indexPanel.setBackground(new Color(38, 38, 38));
        indexPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 55)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        tfIndexNumber = new JTextField();
        indexPanel.add(lbl("Plan Index:")); indexPanel.add(field(tfIndexNumber));

        main.add(common,           BorderLayout.NORTH);
        main.add(planDetailsPanel, BorderLayout.CENTER);
        main.add(indexPanel,       BorderLayout.SOUTH);

        return main;
    }

    // OUTPUT
    private JPanel buildOutput()
    {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(28, 28, 28));
        p.setBorder(BorderFactory.createEmptyBorder(12, 4, 12, 12));
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setBackground(new Color(18, 18, 18));
        displayArea.setForeground(new Color(185, 185, 185));
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        displayArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        displayArea.setText("");

        JScrollPane scroll = new JScrollPane(displayArea);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(55, 55, 55)));
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    // BUTTONS
    private JPanel buildButtons()
    {
        JPanel p = new JPanel(new GridLayout(3, 4, 5, 5));
        p.setBackground(new Color(20, 20, 20));
        p.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        String[] labels = {
                "Add Personal Plan", "Add Pro Plan", "Display All", "Clear",
                "Give a Prompt", "Buy Tokens", "Add Team Member", "Remove Team Member", "Check Plan Type",
                "Export to File", "Load From File"
        };

        for (String label : labels)
        {
            JButton btn = new JButton(label);
            btn.setBackground(new Color(50, 50, 50));
            btn.setForeground(new Color(200, 200, 200));
            btn.setFont(new Font("Arial", Font.PLAIN, 12));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(this);
            p.add(btn);
        }
        return p;
    }

    // TAB SWITCHING
    private void showPersonalTab()
    {
        CardLayout cardLayout = (CardLayout) planDetailsPanel.getLayout();
        cardLayout.show(planDetailsPanel, "PERSONAL");
        btnPersonalTab.setBackground(new Color(70, 70, 70));
        btnPersonalTab.setForeground(Color.WHITE);
        btnProTab.setBackground(new Color(40, 40, 40));
        btnProTab.setForeground(new Color(110, 110, 110));
        revalidate(); repaint();
    }

    private void showProTab()
    {
        CardLayout cardLayout = (CardLayout) planDetailsPanel.getLayout();
        cardLayout.show(planDetailsPanel, "PRO");
        btnProTab.setBackground(new Color(70, 70, 70));
        btnProTab.setForeground(Color.WHITE);
        btnPersonalTab.setBackground(new Color(40, 40, 40));
        btnPersonalTab.setForeground(new Color(110, 110, 110));
        revalidate(); repaint();
    }

    // VALIDATION METHODS

    // I Validated name using regex
    private boolean isValidName(String value, String fieldName)
    {
        if (value == null || value.trim().isEmpty())
        {
            JOptionPane.showMessageDialog(this, fieldName + " cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!value.matches("[a-zA-Z ]+"))
        {
            JOptionPane.showMessageDialog(this, fieldName + " cannot contain numbers or special characters! Please use only letters and spaces.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Validate that a string is not empty
    private boolean isNotEmpty(String value, String fieldName)
    {
        if (value == null || value.trim().isEmpty())
        {
            JOptionPane.showMessageDialog(this, fieldName + " cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Validate positive integer
    private boolean isValidPositiveInt(String value, String fieldName)
    {
        try
        {
            int num = Integer.parseInt(value.trim());
            if (num <= 0)
            {
                JOptionPane.showMessageDialog(this, fieldName + " must be a positive number (greater than 0)!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            return true;
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, fieldName + " must be a valid integer!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // Validate positive double
    private boolean isValidPositiveDouble(String value, String fieldName)
    {
        try
        {
            double num = Double.parseDouble(value.trim());
            if (num <= 0)
            {
                JOptionPane.showMessageDialog(this, fieldName + " must be a positive number (greater than 0)!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            return true;
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, fieldName + " must be a valid decimal number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // INDEX VALIDATION
    private int getIndexNumber()
    {
        int displayNumber = -1;
        String indexText = tfIndexNumber.getText().trim();
        if (!isNotEmpty(indexText, "Plan Index"))
        {
            return -1;
        }
        try
        {
            int index = Integer.parseInt(indexText);
            if (index < 0)
            {
                JOptionPane.showMessageDialog(this, "Index cannot be negative!", "Index Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            if (planList.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "No plans available! Please add a plan first.", "Index Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            if (index >= planList.size())
            {
                JOptionPane.showMessageDialog(this, "Index out of range! Valid: 0 to " + (planList.size() - 1), "Index Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            displayNumber = index;
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Please enter a valid integer for index!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
        return displayNumber;
    }

    private void print(String text)
    {
        displayArea.append(text + "\n");
        displayArea.setCaretPosition(displayArea.getDocument().getLength());
    }

    // ACTION LISTENER
    public void actionPerformed(ActionEvent e)
    {
        String cmd = e.getActionCommand();

        if      (e.getSource() == btnPersonalTab)       showPersonalTab();
        else if (e.getSource() == btnProTab)            showProTab();
        else if (cmd.equals("Add Personal Plan"))       addPersonalPlan();
        else if (cmd.equals("Add Pro Plan"))            addProPlan();
        else if (cmd.equals("Display All"))             displayAllPlans();
        else if (cmd.equals("Clear"))                   clearFields();
        else if (cmd.equals("Give a Prompt"))           sendPrompt();
        else if (cmd.equals("Buy Tokens"))             buyTokens();
        else if (cmd.equals("Add Team Member"))         addTeamMember();
        else if (cmd.equals("Remove Team Member"))      removeTeamMember();
        else if (cmd.equals("Check Plan Type"))         checkPlanType();
        else if (cmd.equals("Export to File"))          exportToFile();
        else if (cmd.equals("Load From File"))          loadFromFile();
    }

    // ADD PERSONAL PLAN
    private void addPersonalPlan()
    {
        String modelName = tfModelName.getText().trim();
        if (!isValidName(modelName, "Model Name")) return;

        String priceText = tfPrice.getText().trim();
        if (!isValidPositiveDouble(priceText, "Price")) return;

        String paramsText = tfParameterCount.getText().trim();
        if (!isValidPositiveInt(paramsText, "Parameter Count")) return;

        String contextText = tfContextWindow.getText().trim();
        if (!isValidPositiveInt(contextText, "Context Window")) return;

        String tokenText = tfAvailableTokens.getText().trim();
        if (!isValidPositiveInt(tokenText, "Available Token")) return;

        try
        {
            double price = Double.parseDouble(priceText);
            int params   = Integer.parseInt(paramsText);
            int context  = Integer.parseInt(contextText);
            int tokens    = Integer.parseInt(tokenText);

            PersonalPlan plan = new PersonalPlan(modelName, price, params, context, tokens);
            planList.add(plan);

            print("Personal Plan added at index " + (planList.size() - 1));
            print(plan.display());
            print("----------------------------------------");

            JOptionPane.showMessageDialog(this, "Personal Plan added successfully!");

            tfModelName.setText("");
            tfPrice.setText("");
            tfParameterCount.setText("");
            tfContextWindow.setText("");
            tfAvailableTokens.setText("");
        }
        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(this, "Invalid input! Please check numeric fields.");
        }
    }

    // ADD PRO PLAN
    private void addProPlan()
    {
        String modelName = tfModelName.getText().trim();
        if (!isValidName(modelName, "Model Name")) return;

        String priceText = tfPrice.getText().trim();
        if (!isValidPositiveDouble(priceText, "Price")) return;

        String paramsText = tfParameterCount.getText().trim();
        if (!isValidPositiveInt(paramsText, "Parameter Count")) return;

        String contextText = tfContextWindow.getText().trim();
        if (!isValidPositiveInt(contextText, "Context Window")) return;

        String slotsText = tfTeamSlots.getText().trim();
        if (!isValidPositiveInt(slotsText, "Team Slots")) return;

        try
        {
            double price = Double.parseDouble(priceText);
            int params   = Integer.parseInt(paramsText);
            int context  = Integer.parseInt(contextText);
            int slots    = Integer.parseInt(slotsText);

            ProPlan plan = new ProPlan(modelName, price, params, context, slots);
            planList.add(plan);

            print("Pro Plan added at index " + (planList.size() - 1));
            print(plan.display());
            print("----------------------------------------");

            JOptionPane.showMessageDialog(this, "Pro Plan added successfully!");

            tfModelName.setText("");
            tfPrice.setText("");
            tfParameterCount.setText("");
            tfContextWindow.setText("");
            tfTeamSlots.setText("");
        }
        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(this, "Invalid input! Please check numeric fields.");
        }
    }

    // DISPLAY ALL
    private void displayAllPlans()
    {
        if (planList.isEmpty())
        {
            print("No plans added yet.");
            JOptionPane.showMessageDialog(this, "No plans available! Please add a plan first.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        print("========== ALL PLANS ==========");
        displayAllRecursive(0);
    }

    private void displayAllRecursive(int index)
    {
        if (index >= planList.size()) return;
        print("Index: " + index);
        print(planList.get(index).display());
        print("----------------------------------------");
        displayAllRecursive(index + 1);
    }
    // CLEAR
    private void clearFields()
    {
        tfModelName.setText("");      tfPrice.setText("");
        tfParameterCount.setText(""); tfContextWindow.setText("");
        tfAvailableTokens.setText("");  tfTeamSlots.setText("");
        tfPromptText.setText("");     tfResponseLength.setText("");
        tfAddMember.setText("");      tfRemoveMember.setText("");
        tfBuyPrompts.setText("");     tfIndexNumber.setText("");
        tfPromptTextPro.setText("");  displayArea.setText("");
    }

    // GIVE A PROMPT
    private void sendPrompt()
    {
        int index = getIndexNumber();
        if (index == -1) return;

        AIModel plan = planList.get(index);

        String promptText;

        if (plan instanceof PersonalPlan)
        {
            promptText = tfPromptText.getText().trim();
        }
        else if (plan instanceof ProPlan)
        {
            promptText = tfPromptTextPro.getText().trim();
        }
        else
        {
            JOptionPane.showMessageDialog(this,
                    "Invalid Plan Type!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isNotEmpty(promptText, "Prompt Text")) return;

        String responseText = tfResponseLength.getText().trim();
        if (!isValidPositiveInt(responseText, "Response Length")) return;

        int outputTokens = Integer.parseInt(responseText);

        String result = plan.usePrompt(promptText, outputTokens);

        print(result);

        JOptionPane.showMessageDialog(this,
                result,
                "Prompt Result",
                JOptionPane.INFORMATION_MESSAGE);
    }
    // BUY PROMPTS
    private void buyTokens()
    {
        int index = getIndexNumber();
        if (index == -1) return;

        AIModel plan = planList.get(index);

        if (plan instanceof PersonalPlan)
        {
            String buyText = tfBuyPrompts.getText().trim();
            if (!isValidPositiveInt(buyText, "Buy Tokens")) return;

            try
            {
                int amount = Integer.parseInt(buyText);
                String result = ((PersonalPlan) plan).purchaseTokens(amount);
                print(result);
                JOptionPane.showMessageDialog(this, result, "Tokens Purchased", JOptionPane.INFORMATION_MESSAGE);
                tfBuyPrompts.setText("");
            }
            catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this, "Invalid number entered!");
            }
        }
        else
        {
            JOptionPane.showMessageDialog(this, "This feature is only for Personal Plans!", "Wrong Plan Type", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ADD TEAM MEMBER
    private void addTeamMember()
    {
        int index = getIndexNumber();
        if (index == -1) return;

        AIModel plan = planList.get(index);

        if (plan instanceof ProPlan)
        {
            String memberName = tfAddMember.getText().trim();
            if (!isValidName(memberName, "Member Name")) return;

            String result = ((ProPlan) plan).addTeamMember(memberName);
            print(result);
            JOptionPane.showMessageDialog(this, result, "Team Member Added", JOptionPane.INFORMATION_MESSAGE);
            tfAddMember.setText("");
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Team collaboration is only available for Pro Plan subscriptions!", "Wrong Plan Type", JOptionPane.ERROR_MESSAGE);
        }
    }

    // REMOVE TEAM MEMBER
    private void removeTeamMember()
    {
        int index = getIndexNumber();
        if (index == -1) return;

        AIModel plan = planList.get(index);

        if (plan instanceof ProPlan)
        {
            String memberName = tfRemoveMember.getText().trim();
            if (!isValidName(memberName, "Member Name")) return;

            String result = ((ProPlan) plan).removeTeamMember(memberName);
            print(result);
            JOptionPane.showMessageDialog(this, result, "Team Member Removed", JOptionPane.INFORMATION_MESSAGE);
            tfRemoveMember.setText("");
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Team management is only available for Pro Plan subscriptions!", "Wrong Plan Type", JOptionPane.ERROR_MESSAGE);
        }
    }

    // CHECK PLAN TYPE
    private void checkPlanType()
    {
        int index = getIndexNumber();
        if (index == -1) return;

        AIModel plan = planList.get(index);

        if (plan instanceof PersonalPlan)
        {
            JOptionPane.showMessageDialog(this, "Index " + index + " is a PERSONAL PLAN", "Plan Type", JOptionPane.INFORMATION_MESSAGE);
            print("Index " + index + " -> Personal Plan");
        }
        else if (plan instanceof ProPlan)
        {
            JOptionPane.showMessageDialog(this, "Index " + index + " is a PRO PLAN", "Plan Type", JOptionPane.INFORMATION_MESSAGE);
            print("Index " + index + " -> Pro Plan");
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Unknown plan type!", "Plan Type", JOptionPane.ERROR_MESSAGE);
        }
    }

    // HELPERS
    private JLabel lbl(String text)
    {
        JLabel l = new JLabel(text);
        l.setForeground(new Color(190, 190, 190));
        l.setFont(new Font("Arial", Font.PLAIN, 12));
        return l;
    }

    private JTextField field(JTextField tf)
    {
        tf.setBackground(new Color(52, 52, 52));
        tf.setForeground(new Color(210, 210, 210));
        tf.setCaretColor(new Color(210, 210, 210));
        tf.setFont(new Font("Arial", Font.PLAIN, 12));
        tf.setBorder(BorderFactory.createLineBorder(new Color(65, 65, 65)));
        return tf;
    }

    // For the buttons of Personal Plan and Pro Plan
    private void tabStyle(JButton btn)
    {
        btn.setBackground(new Color(40, 40, 40));
        btn.setForeground(new Color(110, 110, 110));
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(150, 34));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // EXPORT TO FILE
    private void exportToFile()
    {
        try (FileWriter writer = new FileWriter("plans.txt"))
        {
            for (AIModel plan : planList)
            {
                if (plan instanceof PersonalPlan p)
                {
                    writer.write("Personal," + p.getModelName() + "," + p.getPrice() + "," +
                            p.getParameterCount() + "," + p.getContextWindow() + "," +
                            p.getAvailableTokens() + "\n");
                }
                else if (plan instanceof ProPlan p)
                {
                    writer.write("Pro," + p.getModelName() + "," + p.getPrice() + "," +
                            p.getParameterCount() + "," + p.getContextWindow() + "," +
                            p.getAvailableSlots() + "\n");
                }
            }
            String filepath = new File("plans.txt").getAbsolutePath();
            print("Saved " + planList.size() + " plan(s) to: " + filepath);
            JOptionPane.showMessageDialog(this, "Exported successfully!");
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error exporting: " + e.getMessage());
            print("Error saving file: " + e.getMessage());
        }
    }

    // LOAD FROM FILE
    private void loadFromFile()
    {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Plans File");
        int result = fileChooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) return;

        File selectedFile = fileChooser.getSelectedFile();

        try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile)))
        {
            planList.clear();
            displayArea.setText("");
            String line;

            while ((line = reader.readLine()) != null)
            {
                String[] parts = line.split(",");

                if (parts[0].equals("Personal"))
                {
                    String name    = parts[1];
                    double price   = Double.parseDouble(parts[2]);
                    int params     = Integer.parseInt(parts[3]);
                    int context    = Integer.parseInt(parts[4]);
                    int tokens     = Integer.parseInt(parts[5]);
                    planList.add(new PersonalPlan(name, price, params, context, tokens));
                }
                else if (parts[0].equals("Pro"))
                {
                    String name    = parts[1];
                    double price   = Double.parseDouble(parts[2]);
                    int params     = Integer.parseInt(parts[3]);
                    int context    = Integer.parseInt(parts[4]);
                    int slots      = Integer.parseInt(parts[5]);
                    planList.add(new ProPlan(name, price, params, context, slots));
                }
            }

            print("Loaded " + planList.size() + " plan(s) from: " + selectedFile.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Loaded successfully! " + planList.size() + " plan(s) imported.");
        }
        catch (FileNotFoundException e)
        {
            JOptionPane.showMessageDialog(this, "File not found!");
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(new Runnable()
        {
            public void run()
            {
                new SubscriptionGUI();
            }
        });
    }
}