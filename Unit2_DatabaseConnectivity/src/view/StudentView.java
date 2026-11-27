package view;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.StudentController;
import model.StudentModel;

public class StudentView  extends JFrame implements ActionListener{
StudentModel model;
JLabel namelbl, addresslbl, collegelbl;
JTextField nametxt, addresstxt, collegetxt;
JButton savebtn, displaybtn;



	public StudentView() {
		setTitle("Add New Student Frame");
		setSize(300,500);
		setLayout(new FlowLayout(FlowLayout.LEFT,10,15)); // hgap=10,vgap=15
		//object creation
		namelbl=new JLabel("Student Name:");
		collegelbl=new JLabel("Student College:");
		addresslbl=new JLabel("Student Address:");
		nametxt=new JTextField(20);
		collegetxt=new JTextField(20);
		addresstxt=new JTextField(20);
		savebtn=new JButton("ADD Student");
		savebtn.setActionCommand("save");
		savebtn.addActionListener(this);
		displaybtn=new JButton("Display Student");
		displaybtn.setActionCommand("display");
		
		displaybtn.addActionListener(this);
		
		//adding components to jaframe
		add(namelbl);
		add(nametxt);
		add(collegelbl);
		add(collegetxt);
		add(addresslbl);

		add(addresstxt);
		add(savebtn);
		add(displaybtn);
		setResizable(false);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	
		
	}

	public static void main(String[] args) {
		new StudentView();

	}

	@Override
	public void actionPerformed(ActionEvent e) {
	model=new StudentModel();
	
	if(e.getActionCommand() =="save") {
	model.name=nametxt.getText();
	model.college=collegetxt.getText();
	model.address=addresstxt.getText();
	try {
		new StudentController().insertStudent(model);
	} catch (ClassNotFoundException | SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
		
	}
	if(e.getActionCommand()=="display") {
		try {
			
			StudentModel[] data =new StudentController().getData();
			for(int i=0; i<data.length; i++)
				System.out.println();
			
		} catch (ClassNotFoundException | SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
	}

}
