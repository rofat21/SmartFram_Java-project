package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Animal;
import model.Chicken;
import model.Cow;
import model.Goat;
import service.FarmService;

public class FarmManagementGUI extends JFrame {

    // ---------- Theme colors ----------
    private static final Color GREEN_DARK  = new Color(27, 94, 32);
    private static final Color GREEN_MID   = new Color(56, 142, 60);
    private static final Color BG          = new Color(241, 246, 238);
    private static final Color WHITE       = Color.WHITE;
    private static final Color PROFIT_CLR  = new Color(46, 125, 50);
    private static final Color LOSS_CLR    = new Color(198, 40, 40);
    private static final Font  LABEL_FONT  = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font  BOLD_FONT   = new Font("Segoe UI", Font.BOLD, 14);

    // ---------- Form components ----------
    private JTextField txtId, txtName, txtFeed, txtP1, txtP2, txtP3;
    private JLabel lblP1, lblP2, lblP3;
    private JComboBox<String> cmbType;
    private JComboBox<String> cmbFilter;

    // ---------- Table ----------
    private JTable table;
    private DefaultTableModel tableModel;

    // ---------- Summary labels ----------
    private JLabel valTotal, valIncome, valCost, valNet;

    private FarmService service = new FarmService();

    public FarmManagementGUI() {
        setTitle("Smart Farm Management System");
        setSize(1250, 760);
        setMinimumSize(new Dimension(1100, 650));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG);

        root.add(buildHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 10));
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(10, 20, 10, 20));
        body.add(buildSummary(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 0));
        center.setBackground(BG);
        center.add(buildFormPanel(), BorderLayout.WEST);
        center.add(buildTablePanel(), BorderLayout.CENTER);
        body.add(center, BorderLayout.CENTER);

        root.add(body, BorderLayout.CENTER);
        add(root);

        updateTypeFields();
        loadSampleData();
        refreshTable();
        setVisible(true);
    }

    // =====================================================================
    //  UI BUILDERS
    // =====================================================================
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GREEN_DARK);
        header.setBorder(new EmptyBorder(8, 25, 8, 25));

        JLabel title = new JLabel("SMART FARM MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(WHITE);

        JLabel sub = new JLabel("Track animals, daily production, feed cost and profit / loss");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(200, 230, 201));

        JPanel text = new JPanel(new GridLayout(2, 1));
        text.setOpaque(false);
        text.add(title);
        text.add(sub);
        header.add(text, BorderLayout.WEST);
        return header;
    }

    private JPanel buildSummary() {
        JPanel p = new JPanel(new GridLayout(1, 4, 15, 0));
        p.setBackground(BG);

        valTotal  = new JLabel("0");
        valIncome = new JLabel("0.00");
        valCost   = new JLabel("0.00");
        valNet    = new JLabel("0.00");

        p.add(createCard("TOTAL ANIMALS", valTotal, new Color(21, 101, 192)));
        p.add(createCard("DAILY INCOME (Tk)", valIncome, GREEN_MID));
        p.add(createCard("DAILY FEED COST (Tk)", valCost, new Color(239, 108, 0)));
        p.add(createCard("NET PROFIT / LOSS (Tk)", valNet, new Color(106, 27, 154)));
        return p;
    }

    private JPanel createCard(String title, JLabel value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(8, 18, 8, 18));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.setForeground(new Color(255, 255, 255, 220));

        value.setFont(new Font("Segoe UI", Font.BOLD, 24));
        value.setForeground(WHITE);

        card.add(t, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildFormPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 12));
        wrapper.setBackground(WHITE);
        wrapper.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 216, 196)),
                new EmptyBorder(15, 18, 15, 18)));
        wrapper.setPreferredSize(new Dimension(360, 0));

        JLabel heading = new JLabel("Animal Information");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(GREEN_DARK);
        wrapper.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 0, 4, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField();
        txtName = new JTextField();
        txtFeed = new JTextField();
        txtP1 = new JTextField();
        txtP2 = new JTextField();
        txtP3 = new JTextField();
        cmbType = new JComboBox<>(new String[]{"Cow", "Chicken", "Goat"});
        cmbType.addActionListener(e -> updateTypeFields());

        lblP1 = new JLabel();
        lblP2 = new JLabel();
        lblP3 = new JLabel();

        int r = 0;
        addRow(form, g, r++, new JLabel("Animal ID:"), txtId);
        addRow(form, g, r++, new JLabel("Name:"), txtName);
        addRow(form, g, r++, new JLabel("Type:"), cmbType);
        addRow(form, g, r++, new JLabel("Daily Feed Cost (Tk):"), txtFeed);
        addRow(form, g, r++, lblP1, txtP1);
        addRow(form, g, r++, lblP2, txtP2);
        addRow(form, g, r++, lblP3, txtP3);

        for (Component c : form.getComponents()) {
            if (c instanceof JLabel) {
                c.setFont(LABEL_FONT);
            } else {
                c.setFont(LABEL_FONT);
            }
        }

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(WHITE);
        top.add(form, BorderLayout.NORTH);
        JScrollPane formScroll = new JScrollPane(top);
        formScroll.setBorder(null);
        formScroll.getViewport().setBackground(WHITE);
        wrapper.add(formScroll, BorderLayout.CENTER);

        // Buttons
        JPanel buttons = new JPanel(new GridLayout(3, 2, 8, 8));
        buttons.setBackground(WHITE);
        JButton btnAdd    = makeButton("Add Animal", GREEN_MID);
        JButton btnUpdate = makeButton("Update", new Color(21, 101, 192));
        JButton btnDelete = makeButton("Delete", LOSS_CLR);
        JButton btnSearch = makeButton("Search", new Color(239, 108, 0));
        JButton btnClear  = makeButton("Clear", new Color(96, 125, 139));
        JButton btnDetail = makeButton("Console Details", new Color(106, 27, 154));
        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnSearch);
        buttons.add(btnClear);
        buttons.add(btnDetail);
        wrapper.add(buttons, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addAnimal());
        btnUpdate.addActionListener(e -> updateAnimal());
        btnDelete.addActionListener(e -> deleteAnimal());
        btnSearch.addActionListener(e -> searchAnimal());
        btnClear.addActionListener(e -> clearFields());
        btnDetail.addActionListener(e -> showConsoleDetails());
        return wrapper;
    }

    private void addRow(JPanel form, GridBagConstraints g, int row, JLabel label, JComponent field) {
        g.gridy = row;
        g.gridx = 0;
        g.weightx = 0.4;
        form.add(label, g);
        g.gridx = 1;
        g.weightx = 0.6;
        field.setPreferredSize(new Dimension(150, 28));
        form.add(field, g);
    }

    private JButton makeButton(String text, Color color) {
        JButton b = new JButton(text);
        b.setFont(BOLD_FONT);
        b.setForeground(WHITE);
        b.setBackground(color);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(130, 34));
        return b;
    }

    private JPanel buildTablePanel() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 216, 196)),
                new EmptyBorder(15, 18, 15, 18)));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(WHITE);
        JLabel heading = new JLabel("Animal Records");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(GREEN_DARK);
        top.add(heading, BorderLayout.WEST);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        filterPanel.setBackground(WHITE);
        JLabel fl = new JLabel("Filter by type:");
        fl.setFont(LABEL_FONT);
        cmbFilter = new JComboBox<>(new String[]{"All", "Cow", "Chicken", "Goat"});
        cmbFilter.setFont(LABEL_FONT);
        cmbFilter.addActionListener(e -> refreshTable());
        filterPanel.add(fl);
        filterPanel.add(cmbFilter);
        top.add(filterPanel, BorderLayout.EAST);
        p.add(top, BorderLayout.NORTH);

        String[] cols = {"ID", "Name", "Type", "Production", "Income (Tk)", "Feed (Tk)", "Profit/Loss (Tk)"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(LABEL_FONT);
        table.setGridColor(new Color(225, 232, 222));
        table.setSelectionBackground(new Color(200, 230, 201));
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setFont(BOLD_FONT);
        table.getTableHeader().setBackground(GREEN_DARK);
        table.getTableHeader().setForeground(WHITE);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(3).setPreferredWidth(230);

        // Color the profit / loss column
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, focus, row, col);
                String s = String.valueOf(v);
                c.setForeground(s.startsWith("-") ? LOSS_CLR : PROFIT_CLR);
                c.setFont(BOLD_FONT);
                setHorizontalAlignment(SwingConstants.RIGHT);
                return c;
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedAnimal();
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(WHITE);
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    // =====================================================================
    //  DYNAMIC FORM (changes with animal type)
    // =====================================================================
    private void updateTypeFields() {
        String type = (String) cmbType.getSelectedItem();
        boolean third = false;
        if ("Cow".equals(type)) {
            lblP1.setText("Milk (liter/day):");
            lblP2.setText("Price per liter (Tk):");
        } else if ("Chicken".equals(type)) {
            lblP1.setText("Eggs per day:");
            lblP2.setText("Price per egg (Tk):");
        } else {
            lblP1.setText("Weight (kg):");
            lblP2.setText("Milk (liter/day):");
            lblP3.setText("Milk price/liter (Tk):");
            third = true;
        }
        lblP3.setVisible(third);
        txtP3.setVisible(third);
        if (!third) {
            txtP3.setText("");
        }
    }

    // =====================================================================
    //  ACTIONS
    // =====================================================================
    private void addAnimal() {
        Animal a = buildAnimalFromForm();
        if (a == null) return;
        if (service.addAnimal(a)) {
            refreshTable();
            info("Animal added successfully!");
            clearFields();
        } else {
            warn("Animal ID already exists!");
        }
    }

    private void updateAnimal() {
        Animal a = buildAnimalFromForm();
        if (a == null) return;
        if (service.updateAnimal(a)) {
            refreshTable();
            info("Animal updated successfully!");
            clearFields();
        } else {
            warn("Animal not found! Check the ID.");
        }
    }

    private void deleteAnimal() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            warn("Please enter or select an Animal ID.");
            return;
        }
        if (service.searchAnimal(id) == null) {
            warn("Animal not found!");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this animal?",
                "Delete Confirmation", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            service.deleteAnimal(id);
            refreshTable();
            info("Animal deleted successfully!");
            clearFields();
        }
    }

    private void searchAnimal() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            warn("Please enter Animal ID to search.");
            return;
        }
        Animal a = service.searchAnimal(id);
        if (a == null) {
            warn("Animal not found!");
            return;
        }
        fillForm(a);
        info("Animal found!\n\nName: " + a.getName()
                + "\nType: " + a.getType()
                + "\nDaily Profit/Loss: " + String.format("%.2f Tk", a.calculateDailyProfit()));
    }

    private void showConsoleDetails() {
        String id = txtId.getText().trim();
        Animal a = service.searchAnimal(id);
        if (a == null) {
            warn("Select an animal or enter a valid ID first.");
            return;
        }
        a.displayDetails(); // polymorphism: each type prints differently
        info("Details printed in the console.");
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtFeed.setText("");
        txtP1.setText("");
        txtP2.setText("");
        txtP3.setText("");
        cmbType.setSelectedIndex(0);
        table.clearSelection();
    }

    // =====================================================================
    //  HELPERS
    // =====================================================================
    private Animal buildAnimalFromForm() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String type = (String) cmbType.getSelectedItem();

        if (id.isEmpty() || name.isEmpty() || txtFeed.getText().trim().isEmpty()
                || txtP1.getText().trim().isEmpty() || txtP2.getText().trim().isEmpty()
                || ("Goat".equals(type) && txtP3.getText().trim().isEmpty())) {
            warn("Please fill in all fields.");
            return null;
        }

        try {
            double feed = Double.parseDouble(txtFeed.getText().trim());
            if (feed < 0) throw new NumberFormatException();

            if ("Cow".equals(type)) {
                double milk = Double.parseDouble(txtP1.getText().trim());
                double price = Double.parseDouble(txtP2.getText().trim());
                if (milk < 0 || price < 0) throw new NumberFormatException();
                return new Cow(id, name, feed, milk, price);
            } else if ("Chicken".equals(type)) {
                int eggs = Integer.parseInt(txtP1.getText().trim());
                double price = Double.parseDouble(txtP2.getText().trim());
                if (eggs < 0 || price < 0) throw new NumberFormatException();
                return new Chicken(id, name, feed, eggs, price);
            } else {
                double weight = Double.parseDouble(txtP1.getText().trim());
                double milk = Double.parseDouble(txtP2.getText().trim());
                double price = Double.parseDouble(txtP3.getText().trim());
                if (weight < 0 || milk < 0 || price < 0) throw new NumberFormatException();
                return new Goat(id, name, feed, weight, milk, price);
            }
        } catch (NumberFormatException ex) {
            warn("Please enter valid positive numbers.\n(Eggs per day must be a whole number.)");
            return null;
        }
    }

    private void fillForm(Animal a) {
        txtId.setText(a.getId());
        txtName.setText(a.getName());
        txtFeed.setText(String.valueOf(a.getDailyFeedCost()));
        cmbType.setSelectedItem(a.getType());
        updateTypeFields();

        if (a instanceof Cow) {
            Cow c = (Cow) a;
            txtP1.setText(String.valueOf(c.getMilkLiters()));
            txtP2.setText(String.valueOf(c.getPricePerLiter()));
        } else if (a instanceof Chicken) {
            Chicken c = (Chicken) a;
            txtP1.setText(String.valueOf(c.getEggsPerDay()));
            txtP2.setText(String.valueOf(c.getPricePerEgg()));
        } else if (a instanceof Goat) {
            Goat g = (Goat) a;
            txtP1.setText(String.valueOf(g.getWeightKg()));
            txtP2.setText(String.valueOf(g.getMilkLiters()));
            txtP3.setText(String.valueOf(g.getPricePerLiter()));
        }
    }

    private void loadSelectedAnimal() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String id = tableModel.getValueAt(row, 0).toString();
            Animal a = service.searchAnimal(id);
            if (a != null) {
                fillForm(a);
            }
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        String filter = (String) cmbFilter.getSelectedItem();
        for (Animal a : service.filterByType(filter)) {
            double profit = a.calculateDailyProfit();
            tableModel.addRow(new Object[]{
                    a.getId(),
                    a.getName(),
                    a.getType(),
                    a.getProductionInfo(),
                    String.format("%.2f", a.calculateDailyIncome()),
                    String.format("%.2f", a.getDailyFeedCost()),
                    (profit >= 0 ? "+" : "") + String.format("%.2f", profit)
            });
        }
        refreshSummary();
    }

    private void refreshSummary() {
        valTotal.setText(String.valueOf(service.getTotalAnimals()));
        valIncome.setText(String.format("%.2f", service.getTotalDailyIncome()));
        valCost.setText(String.format("%.2f", service.getTotalDailyCost()));
        double net = service.getNetProfit();
        valNet.setText((net >= 0 ? "+" : "") + String.format("%.2f", net));
    }

    private void loadSampleData() {
        service.addAnimal(new Cow("C001", "Lokkhi", 450, 12, 80));
        service.addAnimal(new Cow("C002", "Gouri", 400, 8, 80));
        service.addAnimal(new Chicken("H001", "Layer Flock A", 380, 45, 12));
        service.addAnimal(new Chicken("H002", "Desi Hen Group", 220, 18, 15));
        service.addAnimal(new Goat("G001", "Kalu", 120, 22, 1.2, 90));
        service.addAnimal(new Goat("G002", "Dhola", 100, 18, 1.5, 90));
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Smart Farm", JOptionPane.INFORMATION_MESSAGE);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Smart Farm", JOptionPane.WARNING_MESSAGE);
    }
}
