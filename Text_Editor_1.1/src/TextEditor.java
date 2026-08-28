import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JPopupMenu;
import javax.swing.JFileChooser;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.awt.Font;
import java.awt.Component;
import java.awt.Toolkit;

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.DataFlavor;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import java.util.ArrayList;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TextEditor implements ActionListener, ChangeListener, MouseListener {

	private static JMenuItem newMenuItem;
	private static JMenuItem openMenuItem;
	private static JMenuItem saveMenuItem;
	private static JMenuItem saveAsMenuItem;
	private static JMenuItem closeMenuItem0;
	private static JMenuItem closeMenuItem1;
	private static JMenuItem exitMenuItem;
	private static JMenuItem arialMenuItem;
	private static JMenuItem consolasMenuItem;
	private static JMenuItem regularMenuItem;
	private static JMenuItem boldMenuItem;
	private static JMenuItem italicMenuItem;
	private static JMenuItem boldItalicMenuItem;
	private static JMenuItem eightMenuItem;
	private static JMenuItem nineMenuItem;
	private static JMenuItem tenMenuItem;
	private static JMenuItem elevenMenuItem;
	private static JMenuItem twelveMenuItem;
	private static JMenuItem thirteenMenuItem;
	private static JMenuItem fourteenMenuItem;
	private static JMenuItem fifteenMenuItem;
	private static JMenuItem sixteenMenuItem;
	private static JMenuItem seventeenMenuItem;
	private static JMenuItem eighteenMenuItem;
	private static JMenuItem nineteenMenuItem;
	private static JMenuItem twentyMenuItem;
	private static JMenuItem copyMenuItem;
	private static JMenuItem pasteMenuItem;

	private static JMenu familyMenu;
	private static JMenu styleMenu;
	private static JMenu sizeMenu;
	private static JMenu fileMenu;
	private static JMenu viewMenu;
	private static JMenu fontMenu;

	private static JPopupMenu textPopupMenu;
	private static JPopupMenu tabPopupMenu;

	private static JMenuBar menuBar;

	private static JTabbedPane tabbedPane;

	private static JFrame frame;

	private static ArrayList<File> tabs;

	private static Font font;

	private static Clipboard clipboard;

	public static void main(String[] args) {

		new TextEditor();
	}

	private TextEditor() {

		clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();

		font = new Font("Consolas", 0, 14);

		tabs = new ArrayList<>();

		newMenuItem = new JMenuItem("New");
		newMenuItem.setToolTipText("create a new file");
		newMenuItem.addActionListener(this);

		openMenuItem = new JMenuItem("Open");
		openMenuItem.setToolTipText("open a file");
		openMenuItem.addActionListener(this);

		saveMenuItem = new JMenuItem("Save");
		saveMenuItem.setToolTipText("save the current file");
		saveMenuItem.addActionListener(this);
		saveMenuItem.setEnabled(false);

		saveAsMenuItem = new JMenuItem("Save As");
		saveAsMenuItem.setToolTipText("save the current file with a name");
		saveAsMenuItem.addActionListener(this);
		saveAsMenuItem.setEnabled(false);

		closeMenuItem0 = new JMenuItem("Close");
		closeMenuItem0.setToolTipText("close current tab");
		closeMenuItem0.addActionListener(this);
		closeMenuItem0.setEnabled(false);

		exitMenuItem = new JMenuItem("Exit");
		exitMenuItem.setToolTipText("exit Text Editor");
		exitMenuItem.addActionListener(this);

		fileMenu = new JMenu("File");
		fileMenu.add(newMenuItem);
		fileMenu.add(openMenuItem);
		fileMenu.add(saveMenuItem);
		fileMenu.add(saveAsMenuItem);
		fileMenu.add(closeMenuItem0);
		fileMenu.add(exitMenuItem);

		arialMenuItem = new JMenuItem("Arial");
		arialMenuItem.setToolTipText("set font family to arial");
		arialMenuItem.addActionListener(this);

		consolasMenuItem = new JMenuItem("Consolas");
		consolasMenuItem.setToolTipText("set font family to consolas");
		consolasMenuItem.addActionListener(this);

		familyMenu = new JMenu("Family");
		familyMenu.add(arialMenuItem);
		familyMenu.add(consolasMenuItem);

		regularMenuItem = new JMenuItem("Regular");
		regularMenuItem.setToolTipText("set font style to regular");
		regularMenuItem.addActionListener(this);

		boldMenuItem = new JMenuItem("Bold");
		boldMenuItem.setToolTipText("set font style to bold");
		boldMenuItem.addActionListener(this);

		italicMenuItem = new JMenuItem("Italic");
		italicMenuItem.setToolTipText("set font style to italic");
		italicMenuItem.addActionListener(this);

		boldItalicMenuItem = new JMenuItem("Bold Italic");
		boldItalicMenuItem.setToolTipText("set font style to bold italic");
		boldItalicMenuItem.addActionListener(this);

		styleMenu = new JMenu("Style");
		styleMenu.add(regularMenuItem);
		styleMenu.add(boldMenuItem);
		styleMenu.add(italicMenuItem);
		styleMenu.add(boldItalicMenuItem);

		eightMenuItem = new JMenuItem("8");
		eightMenuItem.setToolTipText("set font size to 8");
		eightMenuItem.addActionListener(this);

		nineMenuItem = new JMenuItem("9");
		nineMenuItem.setToolTipText("set font size to 9");
		nineMenuItem.addActionListener(this);

		tenMenuItem = new JMenuItem("10");
		tenMenuItem.setToolTipText("set font size to 10");
		tenMenuItem.addActionListener(this);
	
		elevenMenuItem = new JMenuItem("11");
		elevenMenuItem.setToolTipText("set font size to 11");
		elevenMenuItem.addActionListener(this);

		twelveMenuItem = new JMenuItem("12");
		twelveMenuItem.setToolTipText("set font size to 12");
		twelveMenuItem.addActionListener(this);
	
		thirteenMenuItem = new JMenuItem("13");
		thirteenMenuItem.setToolTipText("set font size to 13");
		thirteenMenuItem.addActionListener(this);

		fourteenMenuItem = new JMenuItem("14");
		fourteenMenuItem.setToolTipText("set font size to 14");
		fourteenMenuItem.addActionListener(this);

		fifteenMenuItem = new JMenuItem("15");
		fifteenMenuItem.setToolTipText("set font size to 15");
		fifteenMenuItem.addActionListener(this);

		sixteenMenuItem = new JMenuItem("16");
		sixteenMenuItem.setToolTipText("set font size to 16");
		sixteenMenuItem.addActionListener(this);

		seventeenMenuItem = new JMenuItem("17");
		seventeenMenuItem.setToolTipText("set font size to 17");
		seventeenMenuItem.addActionListener(this);

		eighteenMenuItem = new JMenuItem("18");
		eighteenMenuItem.setToolTipText("set font size to 18");
		eighteenMenuItem.addActionListener(this);

		nineteenMenuItem = new JMenuItem("19");
		nineteenMenuItem.setToolTipText("set font size to 19");
		nineteenMenuItem.addActionListener(this);

		twentyMenuItem = new JMenuItem("20");
		twentyMenuItem.setToolTipText("set font size to 20");
		twentyMenuItem.addActionListener(this);

		sizeMenu = new JMenu("Size");
		sizeMenu.add(eightMenuItem);
		sizeMenu.add(nineMenuItem);
		sizeMenu.add(tenMenuItem);
		sizeMenu.add(elevenMenuItem);
		sizeMenu.add(twelveMenuItem);
		sizeMenu.add(thirteenMenuItem);
		sizeMenu.add(fourteenMenuItem);	
		sizeMenu.add(fifteenMenuItem);
		sizeMenu.add(sixteenMenuItem);		
		sizeMenu.add(seventeenMenuItem);
		sizeMenu.add(eighteenMenuItem);
		sizeMenu.add(nineteenMenuItem);
		sizeMenu.add(twentyMenuItem);

		fontMenu = new JMenu("Font");
		fontMenu.add(familyMenu);
		fontMenu.add(styleMenu);
		fontMenu.add(sizeMenu);

		viewMenu = new JMenu("View");
		viewMenu.add(fontMenu);

		copyMenuItem = new JMenuItem("Copy");
		copyMenuItem.setToolTipText("copy selected text");
		copyMenuItem.addActionListener(this);

		pasteMenuItem = new JMenuItem("Paste");
		pasteMenuItem.setToolTipText("paste text");
		pasteMenuItem.addActionListener(this);

		textPopupMenu = new JPopupMenu();
		textPopupMenu.add(copyMenuItem);
		textPopupMenu.add(pasteMenuItem);

		closeMenuItem1 = new JMenuItem("Close");
		closeMenuItem1.setToolTipText("close current tab");
		closeMenuItem1.addActionListener(this);
		closeMenuItem1.setEnabled(false);

		tabPopupMenu = new JPopupMenu();
		tabPopupMenu.add(closeMenuItem1);	

		menuBar = new JMenuBar();
		menuBar.add(fileMenu);
		menuBar.add(viewMenu);

		tabbedPane = new JTabbedPane();
		tabbedPane.addChangeListener(this);
		tabbedPane.addMouseListener(this);

		frame = new JFrame("Text Editor");
		frame.setJMenuBar(menuBar);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(512, 512);
		frame.setLocationRelativeTo(null);
		frame.add(tabbedPane);
		frame.setVisible(true);
	}

	public void actionPerformed(ActionEvent e) {

		Object source = e.getSource();

		if (source == newMenuItem) {

			JTextArea textArea = new JTextArea();
			textArea.setFont(font);
			textArea.addMouseListener(this);

			JScrollPane scrollPane = new JScrollPane(textArea);

			tabbedPane.add("", scrollPane);

		} else if (source == openMenuItem) {

			JFileChooser fileChooser = new JFileChooser();
			fileChooser.showOpenDialog(null);

			File file = fileChooser.getSelectedFile();

			if (file != null) {

				tabs.add(file);
				
				JTextArea textArea = new JTextArea();
				textArea.setFont(font);
				textArea.setText(getFileData(file));
				textArea.addMouseListener(this);

				JScrollPane scrollPane = new JScrollPane(textArea);

				tabbedPane.add(file.getName(), scrollPane);
			}

		} else if (source == saveMenuItem) {

      			int i = tabbedPane.getSelectedIndex();

      			if (i > -1) {

        			String name = tabbedPane.getTitleAt(i);

        			if (!name.equals("")) {

          				File file = getOpenedFileFromName(name);

          				if (file != null) {

            					setFileData(file, ((JTextArea)((JScrollPane)tabbedPane.getSelectedComponent()).getViewport().getView()).getText()); 
        				} 
				}
			}

		} else if (source == saveAsMenuItem) {

			int i = tabbedPane.getSelectedIndex();

			if (i > -1) {

				JFileChooser fileChooser = new JFileChooser();
				fileChooser.showSaveDialog(null);

				File file = fileChooser.getSelectedFile();

				if (file != null) {
				
					try {
	
						file.createNewFile();

						setFileData(file, ((JTextArea)((JScrollPane)tabbedPane.getSelectedComponent()).getViewport().getView()).getText());

						tabs.add(file);

						tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), file.getName());

					} catch (IOException e1) {
	
						e1.printStackTrace();
					}

					saveMenuItem.setEnabled(true);
				}
			}

		} else if (source == closeMenuItem0 || source == closeMenuItem1) {

      			int i = tabbedPane.getSelectedIndex();

      			if (i > -1) {


        			File file = getOpenedFileFromName(tabbedPane.getTitleAt(i));

        			if (file != null) {

          				tabs.remove(file); 
      				} 

				tabbedPane.removeTabAt(i);
			}

		} else if (source == exitMenuItem) {

			System.exit(0);

		} else if (source == arialMenuItem) {

			font = new Font("Arial", font.getStyle(), font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == consolasMenuItem) {

			font = new Font("Consolas", font.getStyle(), font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == regularMenuItem) {

			font = new Font(font.getFamily(), 0, font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == boldMenuItem) {

			font = new Font(font.getFamily(), 1, font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == italicMenuItem) {

			font = new Font(font.getFamily(), 2, font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == boldItalicMenuItem) {

			font = new Font(font.getFamily(), 3, font.getSize());

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == eightMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 8);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == nineMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 9);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == tenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 10);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == elevenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 11);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == twelveMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 12);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == thirteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 13);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == fourteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 14);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == fifteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 15);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == sixteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 16);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font);
			}

		} else if (source == seventeenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 17);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == eighteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 18);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == nineteenMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 19);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == twentyMenuItem) {

			font = new Font(font.getFamily(), font.getStyle(), 20);

			for (Component component : tabbedPane.getComponents()) {
	
				((JTextArea)((JScrollPane)component).getViewport().getView()).setFont(font); 
			}

		} else if (source == copyMenuItem) {

			JTextArea textArea = (JTextArea)((JScrollPane)tabbedPane.getSelectedComponent()).getViewport().getView();

			clipboard.setContents(new StringSelection(textArea.getSelectedText()), null);

		} else if (source == pasteMenuItem) {

			JTextArea textArea = (JTextArea)((JScrollPane)tabbedPane.getSelectedComponent()).getViewport().getView();

			try {

				String data = (String) clipboard.getData(DataFlavor.stringFlavor);

				textArea.insert(data, textArea.getCaretPosition());

			} catch (Exception e1) {

				e1.printStackTrace();
			}
		}
	}

	public void stateChanged(ChangeEvent e) {

		Object source = e.getSource();

		if (source == tabbedPane) {

			int i = tabbedPane.getSelectedIndex();

			if (i > -1) {

        			if (tabbedPane.getTitleAt(i).equals("")) {

          				saveMenuItem.setEnabled(false);

        			} else {

          				saveMenuItem.setEnabled(true);
        			} 

        			saveAsMenuItem.setEnabled(true);
        			closeMenuItem0.setEnabled(true);
				closeMenuItem1.setEnabled(true);

      			} else {

				saveMenuItem.setEnabled(false);
        			saveAsMenuItem.setEnabled(false);
        			closeMenuItem0.setEnabled(false); 
				closeMenuItem1.setEnabled(false); 
			}
		}
	}

	public void mouseClicked(MouseEvent e) {

		int button = e.getButton();

		int x = e.getX();
		int y = e.getY();

		if (button == MouseEvent.BUTTON3) {

			Component source = e.getComponent();

			if (source == tabbedPane && tabbedPane.getTabCount() > 0) {

				tabPopupMenu.show(tabbedPane, x, y);

			} else if (source instanceof JTextArea) {

				textPopupMenu.show(e.getComponent(), x, y);
			}
		}
	}

	public void mouseEntered(MouseEvent e) {

	}

	public void mouseExited(MouseEvent e) {

	}

	public void mousePressed(MouseEvent e) {

	}

	public void mouseReleased(MouseEvent e) {

	}

	private File getOpenedFileFromName(String name) {

		for (File file : tabs) {

			if (file.getName().equals(name)) {

				return file;
			}
		}

		return null;
	}

	private String getFileData(File file) {

		String data = "";

		try (FileReader reader = new FileReader(file)) {

			int i = reader.read();	

			while (i > -1) {

				data += (char) i;

				i = reader.read();
			}

		} catch (IOException e) {

			e.printStackTrace();
		}
	
		return data;
	}

	private void setFileData(File file, String data) {

		try (FileWriter writer = new FileWriter(file)) {

			writer.write(data);

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}