import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Prefina extends JFrame{
    private JTextField Debtor;
    private JTextField ADD;
    private JTextField MOB;
    private JTextField EMA;
    private JTextField OC;
    private JButton proceedButton;
    private JTextField CIV;
    private JTextField POS;
    private JTextField MON;
    private JTextField CRED;
    private JPanel Pan;

    public Prefina() {
        setContentPane(Pan);
        setTitle("LOAN MANAGEMENT SYSTEM ");
        setSize(900, 600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        proceedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = Debtor.getText();
                String Ad = ADD.getText();
                String mob = MOB.getText();
                String Ema = EMA.getText();
                String Oc = OC.getText();
                String pos = POS.getText();
                String Mon = MON.getText();
                String Cred = CRED.getText();
                String Cil = CIV.getText();

                // Pass data to CalcuLoan
                new CalcuLoan(name, Ad, mob, Ema, Oc, pos, Mon, Cred, Cil).setVisible(true);
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        new Prefina();
    }

}
