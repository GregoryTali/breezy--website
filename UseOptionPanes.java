package allJavaAPI;

import javax.swing.*; //for GUI components

// Shows severalJoptionPane windows on the screen

public class UseOptionPanes {

	public static void main (String[]args) {
		//read the users name graphically
		String name = JOptionPane.showInputDialog(null, 	"What is your name?");
		
		// ask the user a yes/no question
		
		int choice = JOptionPane.showConfirmDialog(null, "Do you like cake, " + name + "?");
		//show different response  depending on answer 
		
		if (choice == JOptionPane.YES_OPTION) {
			JOptionPane.showConfirmDialog(null, "Of course! Who doesn't? ");
		
		} else {
			// Choice == NO_OPTION or CANCEL_OPTION
			JOptionPane.showMessageDialog(null, "We'll have to agree to disagree");
		}
		
	}
}
