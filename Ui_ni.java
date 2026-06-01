package lets_do_it;

import javax.swing.*;
import java.io.*;
import java.awt.*;
import javax.swing.table.*;

public class Ui_ni extends JFrame{
	
	JButton update,delete,load,save,exit;
	JTextField name, remark, address, awards;
	JPanel buttonpanel,textpanel,southpanel;
	JScrollPane scroll;
	JTable table;
	DefaultTableModel model;
	static final String FILE_PATH = "mao_ba.txt";
	
	public Ui_ni() {
		setTitle("Storing File");
		setSize(800,600);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		String[] fields = {"Name","Remark","Address","Awards"};
		model = new DefaultTableModel(fields, 0);
		table = new JTable(model);
		scroll = new JScrollPane(table);
		
		add(scroll,BorderLayout.CENTER);
		
		buttonpanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		
		update = new JButton("Update");
		load = new JButton("Load");
		save = new JButton("Save");
		delete = new JButton("Delete");
		exit = new JButton("Exit");
		
		buttonpanel.add(update);
		buttonpanel.add(load);
		buttonpanel.add(save);
		buttonpanel.add(delete);
		buttonpanel.add(exit);
		
		textpanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		
		name = new JTextField(15);
		remark = new JTextField(10);
		address = new JTextField(10);
		awards = new JTextField(10);
		
		textpanel.add(new JLabel("Name:"));
		textpanel.add(name);
		textpanel.add(new JLabel("Remark:"));
		textpanel.add(remark);
		textpanel.add(new JLabel("Address:"));
		textpanel.add(address);
		textpanel.add(new JLabel("Awards:"));
		textpanel.add(awards);
		
		
		
		southpanel = new JPanel(new BorderLayout());
		
		southpanel.add(textpanel,BorderLayout.NORTH);
		southpanel.add(buttonpanel,BorderLayout.SOUTH);
		add(southpanel,BorderLayout.SOUTH);
		
		loadFile();
		
		update.addActionListener(e->updateFile());
		load.addActionListener(e->addFile());
		save.addActionListener(e->saveFile());
		delete.addActionListener(e->deleteFile());
		exit.addActionListener(e->exit());
		
		table.getSelectionModel().addListSelectionListener(e->{
			int row = table.getSelectedRow();
			
			if(row != -1) {
				name.setText(model.getValueAt(row, 0).toString());
				remark.setText(model.getValueAt(row, 1).toString());
				address.setText(model.getValueAt(row, 2).toString());
				awards.setText(model.getValueAt(row, 3).toString());
						
			}
			
		});
		
		setVisible(true);
	}
	private void addFile() {
		String names = name.getText();
		String remarks = remark.getText();
		String addresses = address.getText();
		String awardses = awards.getText();
		
		if(name.getText().isEmpty() ||remark.getText().isEmpty() ||address.getText().isEmpty() ||awards.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Mao lgi way sulod");
			return;
		}
		model.addRow(new Object[] {names,remarks,addresses,awardses});		
	}
	private void updateFile() {
		int selectedRow = table.getSelectedRow();
		if(selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Select the file first");
			return;
		}
		String names = name.getText();
		String remarks = remark.getText();
		String addresses = address.getText();
		String awardses = awards.getText();
		
		model.setValueAt(names,selectedRow, 0);
		model.setValueAt(remarks,selectedRow, 1);
		model.setValueAt(addresses,selectedRow, 2);
		model.setValueAt(awardses,selectedRow, 3);
		
		JOptionPane.showMessageDialog(this, "File Updated");
	}
	private void loadFile() {
		File file = new File(FILE_PATH);
		if(!file.exists())return;
		
		try(BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))){
			String line;
			while((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				model.addRow(data);
			}
		}catch(IOException ex){
			ex.printStackTrace();
		}
		
	}
	private void saveFile() {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))){
			for(int i = 0; i < model.getRowCount() ;i++) {
				for(int j =  0 ; j < model.getColumnCount() ;j++){
					writer.write(model.getValueAt(i, j).toString());
					if(j < model.getColumnCount()-1) {
						writer.write(",");
					}
				}
				writer.newLine();
			}
				
		}catch(IOException ex){
			ex.printStackTrace();
		}
		JOptionPane.showMessageDialog(this, "File was saved.");
	}
	private void deleteFile() {
		int selectedRow = table.getSelectedRow();
		if(selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Select a file to delete");
			return;
		}
		String convo = "Do you want to delete the file?";
		int value = JOptionPane.showConfirmDialog(this, convo,"Deleting File",JOptionPane.YES_NO_OPTION);
		if(value == JOptionPane.YES_OPTION) {
			model.removeRow(selectedRow);
		}
		
	}
	private void exit() {
		String convo = "Do you want to exit?";
		int value = JOptionPane.showConfirmDialog(this, convo,"Exiting",JOptionPane.YES_NO_OPTION);
		if(value == JOptionPane.YES_OPTION) {
				System.exit(0);
		}
	}
}
