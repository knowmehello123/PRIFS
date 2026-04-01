import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalcuLoan extends JFrame  {
    private JTextField Tras;
    private JTextField Amout;
    private JTextField ADD;
    private JTextField Date;
    private JTextField Bracnh;
    private JTextField Phone;
    private JButton proceedButton;
    private JTextField Bloodymarry;
    private JTextField Interst;
    private JTextField Amihtfoan;
    private JPanel Psnr;
    private JTextField DWEEZ;
    private JLabel TOTT;

    public CalcuLoan(String name, String Ad, String mob, String Ema,
                     String Oc, String pos, String Mon, String Cred, String Cil) {
        setContentPane(Psnr);
        setTitle("LOAN MANAGEMENT SYSTEM ");
        setSize(900, 600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        proceedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String tras = Tras.getText();
                String amount = Amout.getText();
                String date = Date.getText();
                String branch = Bracnh.getText();
                String phone = Phone.getText();
                String interest = Interst.getText();

                // Pass everything to LoanManage
                new LoanManage(name, Ad, mob, Ema, Oc, pos, Mon, Cred, Cil, tras, amount, date, branch, phone, interest).setVisible(true);
                dispose();
            }
        });
    }


}
