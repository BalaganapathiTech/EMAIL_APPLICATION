import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

//public class MyForm extends JFrame {
//
//	private static final long serialVersionUID = 1L;
//	private static User usercredentials = new User();
//
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					// Use the operating system's default Swing appearance.
//					UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//
//					MyForm frame = new MyForm();
//					frame.setVisible(true);
//				} catch (Exception e) {
//					System.out.println(e + " main");
//				}
//			}
//		});
//	}
//
//	public MyForm() {
//		setTitle("Mail Sender");
//		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		setSize(650, 610);
//		setMinimumSize(new Dimension(600, 560));
//		setLocationRelativeTo(null);
//
//		// Load previously saved credentials.
//		try {
//			fileToObj("Users.txt");
//		} catch (Exception fil) {
//			System.out.println(fil);
//		}
//
//		JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
//		mainPanel.setBorder(new EmptyBorder(22, 28, 22, 28));
//		mainPanel.setBackground(new Color(245, 247, 250));
//		setContentPane(mainPanel);
//
//		// Header
//		JLabel lblSendMail = new JLabel("Send Mail", SwingConstants.CENTER);
//		lblSendMail.setFont(new Font("SansSerif", Font.BOLD, 24));
//		lblSendMail.setForeground(new Color(35, 55, 80));
//		lblSendMail.setBorder(new EmptyBorder(0, 0, 12, 0));
//		mainPanel.add(lblSendMail, BorderLayout.NORTH);
//
//		// Form panel
//		JPanel formPanel = new JPanel(new GridBagLayout());
//		formPanel.setBackground(Color.WHITE);
//		formPanel.setBorder(BorderFactory.createCompoundBorder(
//				BorderFactory.createLineBorder(new Color(220, 225, 232)),
//				new EmptyBorder(22, 22, 22, 22)
//		));
//
//		GridBagConstraints gbc = new GridBagConstraints();
//		gbc.insets = new Insets(8, 7, 8, 7);
//		gbc.fill = GridBagConstraints.HORIZONTAL;
//		gbc.anchor = GridBagConstraints.WEST;
//
//		Font labelFont = new Font("SansSerif", Font.BOLD, 13);
//		Font fieldFont = new Font("SansSerif", Font.PLAIN, 13);
//
//		// From
//		JLabel lblFrom = createLabel("From :", labelFont);
//		JTextField txtFrom = createTextField(fieldFont);
//		txtFrom.setText(usercredentials.from);
//		addFormRow(formPanel, gbc, 0, lblFrom, txtFrom);
//
//		// Username
//		JLabel lblUser = createLabel("Username :", labelFont);
//		JTextField txtUser = createTextField(fieldFont);
//		txtUser.setText(usercredentials.username);
//		addFormRow(formPanel, gbc, 1, lblUser, txtUser);
//
//		// Password
//		JLabel lblPasswd = createLabel("Password :", labelFont);
//		JPasswordField txtpasswd = new JPasswordField();
//		txtpasswd.setFont(fieldFont);
//		txtpasswd.setText(usercredentials.password);
//		addFormRow(formPanel, gbc, 2, lblPasswd, txtpasswd);
//
//		// To
//		JLabel lblTo = createLabel("To :", labelFont);
//		JTextField txtTo = createTextField(fieldFont);
//		addFormRow(formPanel, gbc, 3, lblTo, txtTo);
//
//		// Subject
//		JLabel lblSubject = createLabel("Subject :", labelFont);
//		JTextField txtSubject = createTextField(fieldFont);
//		addFormRow(formPanel, gbc, 4, lblSubject, txtSubject);
//
//		// Description
//		JLabel lblDesc = createLabel("Description :", labelFont);
//		JTextArea txtDesc = new JTextArea(5, 20);
//		txtDesc.setFont(fieldFont);
//		txtDesc.setLineWrap(true);
//		txtDesc.setWrapStyleWord(true);
//		JScrollPane scrollPane = new JScrollPane(txtDesc);
//		scrollPane.setPreferredSize(new Dimension(300, 110));
//
//		gbc.gridx = 0;
//		gbc.gridy = 5;
//		gbc.weightx = 0;
//		gbc.weighty = 0;
//		formPanel.add(lblDesc, gbc);
//
//		gbc.gridx = 1;
//		gbc.weightx = 1;
//		gbc.fill = GridBagConstraints.BOTH;
//		formPanel.add(scrollPane, gbc);
//		gbc.fill = GridBagConstraints.HORIZONTAL;
//
//		// Attachment
//		JLabel lblAttach = createLabel("Attachment :", labelFont);
//		JLabel lblFile = new JLabel("File");
//		lblFile.setFont(new Font("SansSerif", Font.PLAIN, 12));
//		lblFile.setForeground(new Color(90, 100, 115));
//
//		JButton chooseFile = new JButton("Browse...");
//		styleButton(chooseFile, false);
//		chooseFile.addActionListener(new ActionListener() {
//			public void actionPerformed(ActionEvent evt) {
//				JFileChooser fileopen = new JFileChooser();
//				int ret = fileopen.showDialog(MyForm.this, "Choose file");
//
//				if (ret == JFileChooser.APPROVE_OPTION) {
//					lblFile.setText(fileopen.getSelectedFile().toString());
//				}
//			}
//		});
//
//		JPanel attachmentPanel = new JPanel(new BorderLayout(10, 0));
//		attachmentPanel.setBackground(Color.WHITE);
//		attachmentPanel.add(chooseFile, BorderLayout.WEST);
//		attachmentPanel.add(lblFile, BorderLayout.CENTER);
//
//		gbc.gridx = 0;
//		gbc.gridy = 6;
//		gbc.weightx = 0;
//		formPanel.add(lblAttach, gbc);
//
//		gbc.gridx = 1;
//		gbc.weightx = 1;
//		formPanel.add(attachmentPanel, gbc);
//
//		// Remember credentials
//		JCheckBox remember = new JCheckBox("Remember credentials");
//		remember.setFont(new Font("SansSerif", Font.PLAIN, 12));
//		remember.setBackground(Color.WHITE);
//
//		gbc.gridx = 1;
//		gbc.gridy = 7;
//		gbc.weightx = 1;
//		formPanel.add(remember, gbc);
//
//		remember.addItemListener(new ItemListener() {
//			public void itemStateChanged(ItemEvent e) {
//				if (e.getStateChange() == 1) {
//					try {
//						fileToObj("Users.txt");
//						usercredentials.from = txtFrom.getText();
//						usercredentials.username = txtUser.getText();
//						usercredentials.password = new String(txtpasswd.getPassword());
//						ObjToFile("Users.txt");
//					} catch (Exception E) {
//						System.out.println(E);
//					}
//				}
//			}
//		});
//
//		mainPanel.add(formPanel, BorderLayout.CENTER);
//
//		// Send button
//		JButton btnSend = new JButton("Send Email");
//		styleButton(btnSend, true);
//		btnSend.setPreferredSize(new Dimension(140, 40));
//
//		JPanel buttonPanel = new JPanel();
//		buttonPanel.setBackground(new Color(245, 247, 250));
//		buttonPanel.setBorder(new EmptyBorder(12, 0, 0, 0));
//		buttonPanel.add(btnSend);
//		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
//
//		btnSend.addActionListener(new ActionListener() {
//			public void actionPerformed(ActionEvent evt) {
//				SendAttachmentInEmail obj = new SendAttachmentInEmail();
//				obj.to = txtTo.getText();
//				obj.from = txtFrom.getText();
//				obj.Subject = txtSubject.getText();
//				obj.msgBody = txtDesc.getText();
//				obj.username = txtUser.getText();
//				obj.password = new String(txtpasswd.getPassword());
//				obj.filename = lblFile.getText();
//
//				boolean t = true;
//				try {
//					obj.send();
//					JOptionPane.showMessageDialog(
//							MyForm.this,
//							"Message Sent successfully!",
//							"Success",
//							JOptionPane.INFORMATION_MESSAGE
//					);
//					t = true;
//				} catch (Exception e) {
//					JOptionPane.showMessageDialog(
//							MyForm.this,
//							"Message not sent. Verify credentials.",
//							"Email Sending Failed",
//							JOptionPane.ERROR_MESSAGE
//					);
//					t = false;
//				} finally {
//					try {
//						LogIt log = new LogIt(obj, t);
//					} catch (Exception e) {
//						System.out.println(e);
//					}
//				}
//			}
//		});
//	}
//
//	private JLabel createLabel(String text, Font font) {
//		JLabel label = new JLabel(text);
//		label.setFont(font);
//		label.setForeground(new Color(55, 65, 80));
//		return label;
//	}
//
//	private JTextField createTextField(Font font) {
//		JTextField textField = new JTextField(24);
//		textField.setFont(font);
//		textField.setPreferredSize(new Dimension(300, 32));
//		return textField;
//	}
//
//	private void addFormRow(
//			JPanel panel,
//			GridBagConstraints gbc,
//			int row,
//			JLabel label,
//			java.awt.Component field
//	) {
//		gbc.gridy = row;
//		gbc.gridx = 0;
//		gbc.weightx = 0;
//		gbc.weighty = 0;
//		gbc.fill = GridBagConstraints.HORIZONTAL;
//		panel.add(label, gbc);
//
//		gbc.gridx = 1;
//		gbc.weightx = 1;
//		panel.add(field, gbc);
//	}
//
//	private void styleButton(JButton button, boolean primary) {
//		button.setFont(new Font("SansSerif", Font.BOLD, 13));
//		button.setFocusPainted(false);
//
//		if (primary) {
//			button.setBackground(new Color(39, 100, 180));
//			button.setForeground(Color.WHITE);
//			button.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
//		} else {
//			button.setBackground(new Color(235, 240, 247));
//			button.setForeground(new Color(40, 55, 75));
//		}
//	}
//
//	public static void fileToObj(String s) throws Exception {
//		File file = new File(s);
//		if (file.createNewFile()) return;
//
//		BufferedReader br = new BufferedReader(new FileReader(file));
//		while ((s = br.readLine()) != null) {
//			StringTokenizer st = new StringTokenizer(s, ",");
//			usercredentials.from = st.nextToken();
//			usercredentials.password = st.nextToken();
//			usercredentials.username = st.nextToken();
//		}
//		br.close();
//	}
//
//	public static void ObjToFile(String s) throws Exception {
//		clearFile(s);
//		File file = new File(s);
//		file.createNewFile();
//
//		BufferedWriter writer = new BufferedWriter(new FileWriter(s, true));
//		String v;
//		v = usercredentials.from + "," + usercredentials.password + "," + usercredentials.username;
//		writer.write(v + "\n");
//		writer.close();
//
//		usercredentials = new User();
//	}
//
//	public static void clearFile(String file) throws Exception {
//		FileWriter fwOb = new FileWriter(file, false);
//		PrintWriter pwOb = new PrintWriter(fwOb, false);
//		pwOb.flush();
//		pwOb.close();
//		fwOb.close();
//	}
//}

//class User {
//	public String to;
//	public String from;
//	public String username;
//	public String password;
//	public String msgBody;
//	public String Subject;
//	public String filename;
//}

//class SendAttachmentInEmail extends User {
//
//	public void send() {
//		String host = "smtp.gmail.com";
//
//		Properties props = new Properties();
//		props.put("mail.smtp.auth", "true");
//		props.put("mail.smtp.starttls.enable", "true");
//		props.put("mail.smtp.host", host);
//		props.put("mail.smtp.port", "587");
//
//		Session session = Session.getInstance(props,
//				new javax.mail.Authenticator() {
//					protected PasswordAuthentication getPasswordAuthentication() {
//						return new PasswordAuthentication(from, password);
//					}
//				});
//
//		try {
//			Message message = new MimeMessage(session);
//			message.setFrom(new InternetAddress(from));
//			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
//			message.setSubject(Subject);
//			message.setText(msgBody);
//
//			if (filename.equals("File") != true) {
//				BodyPart messageBodyPart = new MimeBodyPart();
//				messageBodyPart.setText(msgBody);
//
//				Multipart multipart = new MimeMultipart();
//				multipart.addBodyPart(messageBodyPart);
//
//				messageBodyPart = new MimeBodyPart();
//				DataSource source = new FileDataSource(filename);
//				messageBodyPart.setDataHandler(new DataHandler(source));
//				messageBodyPart.setFileName(filename);
//				multipart.addBodyPart(messageBodyPart);
//
//				message.setContent(multipart);
//			}
//
//			Transport.send(message);
//		} catch (MessagingException e) {
//			throw new RuntimeException(e);
//		}
//	}
//}

// Logging code
//class LogIt {
//
//	private final static Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);
//
//	public LogIt(User u, boolean sent) {
//		FileHandler fh;
//
//		try {
//			fh = new FileHandler("MyEmail.log");
//			logger.addHandler(fh);
//
//			SimpleFormatter formatter = new SimpleFormatter();
//			fh.setFormatter(formatter);
//
//			LogManager logmg = LogManager.getLogManager();
//			Logger logg = logmg.getLogger(Logger.GLOBAL_LOGGER_NAME);
//
//			if (sent) {
//				logg.log(Level.INFO,
//						" From:" + u.from + " To:" + u.to + " Subject:" + u.Subject);
//			} else {
//				logg.log(Level.WARNING,
//						" From:" + u.from + " To:" + u.to + " Subject:" + u.Subject
//								+ " Message not sent!");
//			}
//
//		} catch (SecurityException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//	}
//}


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.*;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.logging.*;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.event.*;

public class MyForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private static User usercredentials = new User();

	// Theme
	private static final Color INK = new Color(28, 37, 54);
	private static final Color MUTED = new Color(100, 112, 132);
	private static final Color BLUE = new Color(37, 84, 199);
	private static final Color LINE = new Color(203, 211, 224);
	private static final Color PAGE = new Color(238, 242, 248);

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
					MyForm frame = new MyForm();
					frame.setVisible(true);
				} catch (Exception e) {
					System.out.println(e + " main");
				}
			}
		});
	}

	public MyForm() {
		setTitle("Mail Sender");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(660, 700);
		setMinimumSize(new Dimension(580, 640));
		setLocationRelativeTo(null);

		// Load previously saved credentials.
		try {
			fileToObj("Users.txt");
		} catch (Exception fil) {
			System.out.println(fil);
		}

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(PAGE);
		setContentPane(mainPanel);

		// Header banner
		JLabel lblSendMail = new JLabel("Send Mail");
		lblSendMail.setFont(new Font("SansSerif", Font.BOLD, 24));
		lblSendMail.setForeground(Color.WHITE);
		lblSendMail.setOpaque(true);
		lblSendMail.setBackground(BLUE);
		lblSendMail.setBorder(new EmptyBorder(18, 28, 18, 28));
		mainPanel.add(lblSendMail, BorderLayout.NORTH);

		// Form card
		JPanel formPanel = new JPanel(new GridBagLayout());
		formPanel.setBackground(Color.WHITE);
		formPanel.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(LINE),
				new EmptyBorder(16, 18, 16, 18)));

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 8, 5, 8);

		JTextField txtFrom = createTextField();
		txtFrom.setText(usercredentials.from);
		addRow(formPanel, gbc, 0, "From", txtFrom);

		JTextField txtUser = createTextField();
		txtUser.setText(usercredentials.username);
		addRow(formPanel, gbc, 1, "Username", txtUser);

		JPasswordField txtpasswd = new JPasswordField();
		styleField(txtpasswd);
		txtpasswd.setText(usercredentials.password);
		addRow(formPanel, gbc, 2, "Password", txtpasswd);

		JTextField txtTo = createTextField();
		addRow(formPanel, gbc, 3, "To", txtTo);

		JTextField txtSubject = createTextField();
		addRow(formPanel, gbc, 4, "Subject", txtSubject);

		JTextArea txtDesc = new JTextArea(6, 20);
		txtDesc.setFont(new Font("SansSerif", Font.PLAIN, 14));
		txtDesc.setForeground(INK);
		txtDesc.setLineWrap(true);
		txtDesc.setWrapStyleWord(true);
		txtDesc.setBorder(new EmptyBorder(8, 10, 8, 10));
		JScrollPane scrollPane = new JScrollPane(txtDesc);
		scrollPane.setBorder(BorderFactory.createLineBorder(LINE));
		addRow(formPanel, gbc, 5, "Description", scrollPane);

		// Attachment
		JLabel lblFile = new JLabel("File");
		lblFile.setForeground(MUTED);

		JButton chooseFile = new JButton("Browse...");
		styleButton(chooseFile, false);
		chooseFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				JFileChooser fileopen = new JFileChooser();
				int ret = fileopen.showDialog(MyForm.this, "Choose file");

				if (ret == JFileChooser.APPROVE_OPTION) {
					lblFile.setText(fileopen.getSelectedFile().toString());
				}
			}
		});

		JPanel attachmentPanel = new JPanel(new BorderLayout(10, 0));
		attachmentPanel.setBackground(Color.WHITE);
		attachmentPanel.add(chooseFile, BorderLayout.WEST);
		attachmentPanel.add(lblFile, BorderLayout.CENTER);
		// Stops a long file path from stretching the form.
		lblFile.setPreferredSize(new Dimension(100, 24));
		addRow(formPanel, gbc, 6, "Attachment", attachmentPanel);

		JCheckBox remember = new JCheckBox("Remember credentials");
		remember.setForeground(MUTED);
		remember.setBackground(Color.WHITE);
		gbc.gridx = 1;
		gbc.gridy = 7;
		formPanel.add(remember, gbc);

		remember.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == 1) {
					try {
						fileToObj("Users.txt");
						usercredentials.from = txtFrom.getText();
						usercredentials.username = txtUser.getText();
						usercredentials.password = new String(txtpasswd.getPassword());
						ObjToFile("Users.txt");
					} catch (Exception E) {
						System.out.println(E);
					}
				}
			}
		});

		JPanel cardHolder = new JPanel(new BorderLayout());
		cardHolder.setBackground(PAGE);
		cardHolder.setBorder(new EmptyBorder(18, 22, 0, 22));
		cardHolder.add(formPanel, BorderLayout.CENTER);
		mainPanel.add(cardHolder, BorderLayout.CENTER);

		JButton btnSend = new JButton("Send Email");
		styleButton(btnSend, true);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
		buttonPanel.setBackground(PAGE);
		buttonPanel.setBorder(new EmptyBorder(14, 22, 16, 22));
		buttonPanel.add(btnSend);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		btnSend.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				SendAttachmentInEmail obj = new SendAttachmentInEmail();
				obj.to = txtTo.getText();
				obj.from = txtFrom.getText();
				obj.Subject = txtSubject.getText();
				obj.msgBody = txtDesc.getText();
				obj.username = txtUser.getText();
				obj.password = new String(txtpasswd.getPassword());
				obj.filename = lblFile.getText();

				boolean t = true;
				try {
					obj.send();
					JOptionPane.showMessageDialog(MyForm.this, "Message Sent successfully!",
							"Success", JOptionPane.INFORMATION_MESSAGE);
					t = true;
				} catch (Exception e) {
					JOptionPane.showMessageDialog(MyForm.this, "Message not sent. Verify credentials.",
							"Email Sending Failed", JOptionPane.ERROR_MESSAGE);
					t = false;
				} finally {
					try {
						LogIt log = new LogIt(obj, t);
					} catch (Exception e) {
						System.out.println(e);
					}
				}
			}
		});
	}

	private JTextField createTextField() {
		JTextField field = new JTextField(24);
		styleField(field);
		return field;
	}

	private void styleField(JTextField field) {
		field.setFont(new Font("SansSerif", Font.PLAIN, 14));
		field.setForeground(INK);
		field.setPreferredSize(new Dimension(300, 34));
		Border padding = new EmptyBorder(4, 10, 4, 10);
		field.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(LINE), padding));
		// Highlight the field being typed in.
		field.addFocusListener(new java.awt.event.FocusAdapter() {
			public void focusGained(java.awt.event.FocusEvent e) {
				field.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(BLUE), padding));
			}

			public void focusLost(java.awt.event.FocusEvent e) {
				field.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(LINE), padding));
			}
		});
	}

	private void addRow(JPanel panel, GridBagConstraints gbc, int row, String text, Component field) {
		JLabel label = new JLabel(text);
		label.setFont(new Font("SansSerif", Font.BOLD, 13));
		label.setForeground(INK);

		boolean tall = field instanceof JScrollPane;
		gbc.gridy = row;
		gbc.gridx = 0;
		gbc.weightx = 0;
		gbc.weighty = 0;
		gbc.fill = GridBagConstraints.NONE;
		gbc.anchor = tall ? GridBagConstraints.NORTHWEST : GridBagConstraints.WEST;
		panel.add(label, gbc);

		gbc.gridx = 1;
		gbc.weightx = 1;
		gbc.weighty = tall ? 1 : 0;
		gbc.fill = tall ? GridBagConstraints.BOTH : GridBagConstraints.HORIZONTAL;
		panel.add(field, gbc);
		gbc.weighty = 0;
	}

	private void styleButton(JButton button, boolean primary) {
		button.setFont(new Font("SansSerif", Font.BOLD, 13));
		button.setForeground(primary ? Color.WHITE : BLUE);
		button.setBackground(primary ? BLUE : PAGE);
		// Needed so the colours show with the Windows and Mac look and feel.
		button.setContentAreaFilled(false);
		button.setOpaque(true);
		button.setBorder(primary ? new EmptyBorder(11, 28, 11, 28) : new EmptyBorder(8, 16, 8, 16));
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	}

	public static void fileToObj(String s) throws Exception {
		File file = new File(s);
		if (file.createNewFile()) return;

		BufferedReader br = new BufferedReader(new FileReader(file));
		while ((s = br.readLine()) != null) {
			StringTokenizer st = new StringTokenizer(s, ",");
			usercredentials.from = st.nextToken();
			usercredentials.password = st.nextToken();
			usercredentials.username = st.nextToken();
		}
		br.close();
	}

	public static void ObjToFile(String s) throws Exception {
		clearFile(s);
		File file = new File(s);
		file.createNewFile();

		BufferedWriter writer = new BufferedWriter(new FileWriter(s, true));
		String v;
		v = usercredentials.from + "," + usercredentials.password + "," + usercredentials.username;
		writer.write(v + "\n");
		writer.close();

		usercredentials = new User();
	}

	public static void clearFile(String file) throws Exception {
		FileWriter fwOb = new FileWriter(file, false);
		PrintWriter pwOb = new PrintWriter(fwOb, false);
		pwOb.flush();
		pwOb.close();
		fwOb.close();
	}
}

class User {
	public String to;
	public String from;
	public String username;
	public String password;
	public String msgBody;
	public String Subject;
	public String filename;
}

class SendAttachmentInEmail extends User {

	public void send() {
		String host = "smtp.gmail.com";

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props,
				new javax.mail.Authenticator() {
					protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
						return new javax.mail.PasswordAuthentication(from, password);
					}
				});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(from));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
			message.setSubject(Subject);
			message.setText(msgBody);

			if (filename.equals("File") != true) {
				BodyPart messageBodyPart = new MimeBodyPart();
				messageBodyPart.setText(msgBody);

				Multipart multipart = new MimeMultipart();
				multipart.addBodyPart(messageBodyPart);

				messageBodyPart = new MimeBodyPart();
				DataSource source = new FileDataSource(filename);
				messageBodyPart.setDataHandler(new DataHandler(source));
				messageBodyPart.setFileName(filename);
				multipart.addBodyPart(messageBodyPart);

				message.setContent(multipart);
			}

			Transport.send(message);
		} catch (MessagingException e) {
			throw new RuntimeException(e);
		}
	}
}

// Logging code
class LogIt {

	private final static Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

	public LogIt(User u, boolean sent) {
		FileHandler fh;

		try {
			fh = new FileHandler("MyEmail.log");
			logger.addHandler(fh);

			SimpleFormatter formatter = new SimpleFormatter();
			fh.setFormatter(formatter);

			LogManager logmg = LogManager.getLogManager();
			Logger logg = logmg.getLogger(Logger.GLOBAL_LOGGER_NAME);

			if (sent) {
				logg.log(Level.INFO,
						" From:" + u.from + " To:" + u.to + " Subject:" + u.Subject);
			} else {
				logg.log(Level.WARNING,
						" From:" + u.from + " To:" + u.to + " Subject:" + u.Subject
								+ " Message not sent!");
			}

		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}