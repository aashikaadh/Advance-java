package ComponentsPackage.choiceComponent;

import javax.swing.JOptionPane;

public class JOptionPaneDemonstration {

	public static void main(String[] args) {
	int fnum=Integer.parseInt(JOptionPane.showInputDialog("Enter first number"));
	int snum=Integer.parseInt(JOptionPane.showInputDialog("Enter second number"));
	int sum=fnum+snum;
	JOptionPane.showMessageDialog(null, "The sum is"+sum, "The sum of Two integers",JOptionPane.PLAIN_MESSAGE);
	JOptionPane.showConfirmDialog(null, "The sum is"+sum, "Summation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.WARNING_MESSAGE);
	}

}
