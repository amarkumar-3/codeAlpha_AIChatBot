package codeAlpha_AIchatbot;
import javax.swing.*;
import java.awt.event.*;

public class aichatb {

	public static void main(String[] args) {
		JFrame frame=new JFrame("AI ChatBot");
		
		JLabel titleLabel=new JLabel("AI ChatBot");
		titleLabel.setBounds(550,20,300,40);
		titleLabel.setForeground(java.awt.Color.BLACK);
		titleLabel.setFont(new java.awt.Font("Arial",java.awt.Font.BOLD,32));
		JTextArea chatarea=new JTextArea();
		chatarea.setBounds(350,80,600,400);
		chatarea.setEditable(false);
		JTextField inputField=new JTextField(" ");
		inputField.setBounds(350,500,450,40);
		inputField.setText("Reply to ChatBot");
		inputField.addMouseListener(new MouseAdapter()
				{
			public void mouseClicked(MouseEvent e)
			{
				inputField.setText(" ");
			}
				});
		inputField.setForeground(java.awt.Color.GRAY);
		JButton sendButton=new JButton("Send");
		sendButton.setBackground(new java.awt.Color(107,142,35));
		sendButton.setForeground(java.awt.Color.WHITE);
		sendButton.setBounds(820,500,130,40);
		sendButton.addActionListener(new ActionListener()
				{
			public void actionPerformed(ActionEvent e)
			{
				String userinput=inputField.getText().toLowerCase();
				chatarea.append("You: "+userinput+"\n");
				
				if(userinput.contains("hello")||userinput.contains("hi"))
				{
					chatarea.append("Bot: Hello! How can i help you?\n\n");
				}
				else if(userinput.contains("how are you"))
				{
					chatarea.append("Bot: I am fine.\n\n");
					
				}
				else if(userinput.contains("your name"))
				{
					chatarea.append("Bot: I am AI chat bot");
					
				}
				else if(userinput.contains("java"))
				{
					chatarea.append("Bot: Java is a programming language.\n\n");
					
				}
				else if(userinput.contains("help"))
				{
					chatarea.append("Bot: Ask me.\n\n");
				}
				else if(userinput.contains("bye"))
				{
					chatarea.append("Bot: Goodbye!\n\n");
				}
				else
				{
					chatarea.append("Bot: Soory, I don't understand.\n\n");
				}
				inputField.setText(" ");
			}
				
				});
		
		
		frame.add(chatarea);
		frame.add(inputField);
		frame.add(sendButton);
		frame.add(titleLabel);
		
		
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setLayout(null);
		frame.setVisible(true);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}

}
