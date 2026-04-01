import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoanManage extends JFrame {
    private JButton OKButton;
    private JTextField in;
    private JTextField to;
    private JTextField du;
    private JTextField da;
    private JTextField day;
    private JPanel pn;
    private JTextField deb;
    private JLabel Overdue;

    public LoanManage(String name, String Ad, String mob, String Ema,
                      String Interest, String Oc, String pos, String Mon, String Cred, String Cil,
                      String tras, String amount, String date, String branch, String phone) {

        setContentPane(pn);
        setTitle("LOAN MANAGEMENT SYSTEM ");
        setSize(700, 500);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String debt = deb.getText();
                deb.setText(name);
                in.setText(Interest);
                to.setText(branch);
                du.setText(date);
                da.setText(Ad);
                day.setText(mob);


            }
        });
    }
}
