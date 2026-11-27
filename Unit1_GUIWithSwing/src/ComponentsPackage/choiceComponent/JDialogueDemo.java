package ComponentsPackage.choiceComponent;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

class Alert extends JDialog{// custom dialog
	public Alert(JFrame f) {
		
		super(f,"Demo Alert",true);//parent node is f displaying above,true-deactivate parent node
		
		setSize(200,300);
		add(new JLabel(" This is alert dialog testing"));
		setVisible(true);
	}
}
public class JDialogueDemo extends JFrame  implements ActionListener{
	JButton show;
	public JDialogueDemo() {
		setTitle("Dialog Frame");
		setSize(500,500);
		setLayout(new FlowLayout());
		show=new JButton("Show Dialog");
		show.addActionListener(this);

		add(show);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		new Alert(this);
		
	}

	public static void main(String[] args) {
		new JDialogueDemo();

	}

	

}
//super keyword lay base class ko constructor call garxa