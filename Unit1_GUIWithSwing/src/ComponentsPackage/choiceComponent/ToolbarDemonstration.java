package ComponentsPackage.choiceComponent;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JToolBar;
import javax.swing.Action;

public class ToolbarDemonstration extends JFrame {
	 
	public ToolbarDemonstration() {
		setTitle("Toolbar Frame");
		setSize(300,400);
		JToolBar tbar=new JToolBar();
		Action run=new AbstractAction("Run",new ImageIcon(getClass().getResource("run.png"))){

			@Override
			public void actionPerformed(ActionEvent e) {
				new JOptionPane().showMessageDialog(null, "I am running");
			}
			
		};
		Action openaction=new AbstractAction("Open",new ImageIcon(getClass().getResource("openaction.png"))){

			@Override
			public void actionPerformed(ActionEvent e) {
				new JFileChooser().showOpenDialog(tbar);
			}
			
		};
		Action closeaction=new AbstractAction("Close",new ImageIcon(getClass().getResource("closeaction.png"))){

			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
			
		};
	
		tbar.add(run);
		tbar.add(openaction);
		tbar.add(closeaction);
		add(tbar,BorderLayout.NORTH);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		new ToolbarDemonstration();
	}

}
