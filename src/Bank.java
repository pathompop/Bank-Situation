import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Bank implements ActionListener {
    style st = new style();
    script sc = new script();
    
    JFrame frame = new JFrame("Bank Application");

    JPanel panel = new JPanel(new GridLayout(1, 4));

    JLabel DPimg = new JLabel(st.resizeimg("D:\\github\\Bank_Situation\\src\\bankimg\\DP.jpg", 300, 500));
    JLabel Aimg = new JLabel(st.resizeimg("D:\\github\\Bank_Situation\\src\\bankimg\\A.jpg", 300, 500));
    JLabel Fimg = new JLabel(st.resizeimg("D:\\github\\Bank_Situation\\src\\bankimg\\F.jpg", 300, 500));
    JLabel customerimg = new JLabel(st.resizeimg("D:\\github\\Bank_Situation\\src\\bankimg\\customer.jpg", 500, 500));

    JPanel DPunderpanel = new JPanel(new GridLayout(2,1));
    JPanel Aunderpanel = new JPanel(new GridLayout(2,1));
    JPanel Funderpanel = new JPanel(new GridLayout(2,1));
    JPanel customerunder = new JPanel(new GridLayout(2,1));

    JPanel DPpanel = new JPanel();
    JPanel Apanel = new JPanel();
    JPanel Fpanel = new JPanel();
    JPanel cuspanel = new JPanel();

    JLabel DPlabel = new JLabel("Welcome to the Bank Application");
    JLabel Alabel = new JLabel("Please select an option from the menu");
    JLabel Flabel = new JLabel("Thank you for using our services");

    JButton DPbutton = new JButton("Deposit/withdraw");
    JButton Abutton = new JButton("Account");
    JButton Fbutton = new JButton("finance");
    JButton cusbuttons = new JButton("Submit");

    String[] options = {"Deposit/withdraw", "Account", "finance"};
    JComboBox<String> selector = new JComboBox<>(options);

    int DP = 0; // Counter for Deposit queue
    int A = 0; // Counter for Account Info queue
    int F = 0; // Counter for Fund Transfer queue

    boolean DPflag = true;
    boolean Aflag = true;
    boolean Fflag = true;

    public Bank() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setResizable(false);

        st.setLabel(DPlabel);
        st.setLabel(Alabel);
        st.setLabel(Flabel);

        st.empty_button(DPbutton);
        st.empty_button(Abutton);
        st.empty_button(Fbutton);

        DPpanel.setBackground(Color.darkGray);
        Apanel.setBackground(Color.darkGray);
        Fpanel.setBackground(Color.darkGray);
        cuspanel.setBackground(Color.darkGray);

        DPpanel.add(DPimg);
        Apanel.add(Aimg);
        Fpanel.add(Fimg);

        DPunderpanel.add(DPlabel);
        DPunderpanel.add(DPbutton);

        Aunderpanel.add(Alabel);
        Aunderpanel.add(Abutton);

        Funderpanel.add(Flabel);
        Funderpanel.add(Fbutton);

        DPpanel.add(DPunderpanel, BorderLayout.SOUTH);
        Apanel.add(Aunderpanel, BorderLayout.SOUTH);
        Fpanel.add(Funderpanel, BorderLayout.SOUTH);

        cuspanel.add(customerimg);
        customerunder.add(selector);
        customerunder.add(cusbuttons);
        cuspanel.add(customerunder, BorderLayout.SOUTH);

        panel.add(DPpanel);
        panel.add(Apanel);
        panel.add(Fpanel);
        panel.add(cuspanel);
        
        frame.add(panel);

        cusbuttons.addActionListener(this);
        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "Deposit/withdraw":
                DPlabel.setText("Deposit/withdraw customer : " + (sc.peekDP()+1));
                DPflag = false;
                break;
            case "Account":
                Alabel.setText("Account customer : " + (sc.peekA()+1));
                Aflag = false;
                break;
            case "finance":
                Flabel.setText("finance customer : " + (sc.peekF()+1));
                Fflag = false;
                break;

            case "cancel Deposit/withdraw":
                DPlabel.setText("Deposit/withdraw cancelled");
                DPflag = true;
                sc.DPremove();
                break;
            case "cancel Account":
                Alabel.setText("Account operation cancelled");
                Aflag = true;
                sc.Aremove();
                break;
            case "cancel finance":
                Flabel.setText("Finance operation cancelled");
                Fflag = true;
                sc.Fremove();
                break;

            case "Submit":
                String selectedOption = (String) selector.getSelectedItem();
                switch (selectedOption) {
                    case "Deposit/withdraw":
                        sc.DPadd(DP++);
                        break;
                    case "Account":
                        sc.Aadd(A++);
                        break;
                    case "finance":
                        sc.Fadd(F++);
                break;
                }
                default:
                break;
            }

        if (!sc.isDPEmpty()) {
            if (DPflag) {
                DPbutton = new JButton("Deposit/withdraw");
                st.accept_button(DPbutton);
            } else {
                DPbutton = new JButton("cancel Deposit/withdraw");
                st.cancel_button(DPbutton);
            }
            st.formatlabel(DPlabel, DPpanel, DPunderpanel, DPimg, DPbutton);
            DPbutton.addActionListener(this);
        } else {
            DPpanel.removeAll();
            DPpanel.add(DPimg, BorderLayout.NORTH);
            DPpanel.add(DPlabel);
        }

        if (!sc.isAEmpty()) {
            if (Aflag) {
                Abutton = new JButton("Account");
                st.accept_button(Abutton);
            } else {
                Abutton = new JButton("cancel Account");
                st.cancel_button(Abutton);
            }
            st.formatlabel(Alabel, Apanel, Aunderpanel, Aimg, Abutton);
            Abutton.addActionListener(this);
        } else {
            Apanel.removeAll();
            Apanel.add(Aimg, BorderLayout.NORTH);
            Apanel.add(Alabel);
        }

        if (!sc.isFEmpty()) {
            if (Fflag) {
                Fbutton = new JButton("finance");
                st.accept_button(Fbutton);
            } else {
                Fbutton = new JButton("cancel finance");
                st.cancel_button(Fbutton);
            }
            st.formatlabel(Flabel, Fpanel, Aunderpanel, Fimg, Fbutton);
            Fbutton.addActionListener(this);
        } else {
            Fpanel.removeAll();
            Fpanel.add(Fimg, BorderLayout.NORTH);
            Fpanel.add(Flabel);
        }

    }
}
