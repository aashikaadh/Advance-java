package ComponentsPackage.choiceComponent;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;

public class DesktopPaneDemonstration extends JFrame {
	JDesktopPane dp;
	JInternalFrame f1,f2,f3,f4;
	
	public DesktopPaneDemonstration() {
		setTitle("Desktop Frame");
		setSize(600,600);
		dp=new JDesktopPane();
		
		//frame one
		f1=new JInternalFrame("First Frame",true,true,true,true);
		//true-resizeable,true-closeable,true-maximizable,true-iconifiable
		f1.setLocation(20,20); //x, y postion of dp i.e jframe
		f1.setSize(200,200);
		f1.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));//default is borderlayout
		f1.add(new JButton("I am in Frame One"));
		f1.add(new JButton("I am in Frame One"));
		f1.setVisible(true);
		dp.add(f1);
		
		
		//frame two
		f2=new JInternalFrame("Second Frame",true,true,true,true);
		//true-resizeable,true-closeable,true-maximizable,true-iconifiable
		f2.setLocation(240,20);
		f2.setSize(200,200);
		f2.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));//default is borderlayout
		f2.add(new JButton("I am in Frame Second"));
		f2.add(new JButton("I am in Frame Second"));
		f2.setVisible(true);
		dp.add(f2);
		
		//frame three
		f3=new JInternalFrame("Third Frame",true,true,true,true);
		//true-resizeable,true-closeable,true-maximizable,true-iconifiable
		f3.setLocation(20,240);
		f3.setSize(200,200);
		f3.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));//default is borderlayout
		f3.add(new JButton("I am in Frame three"));
		f3.add(new JButton("I am in Frame three"));
		f3.setVisible(true);
		dp.add(f3);
		
		//frame four
		f4=new JInternalFrame("Fourth Frame",true,true,true,true);
		//true-resizeable,true-closeable,true-maximizable,true-iconifiable
		f4.setLocation(240,240);
		f4.setSize(200,200);
		f4.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));//default is borderlayout
		f4.add(new JButton("I am in Frame Four"));
		f4.add(new JButton("I am in Frame Four"));
		f4.setVisible(true);
		dp.add(f4);
		
		add(dp); // desktoppane added 
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		new DesktopPaneDemonstration();
	}

}
