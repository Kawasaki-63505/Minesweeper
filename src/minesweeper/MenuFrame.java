package minesweeper;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MenuFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuFrame frame = new MenuFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuFrame() {
		setTitle("Minesweeper");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{100, 224, 0};
		gbl_contentPane.rowHeights = new int[]{32, 53, 13, 33, 22, 37, 37, 37, 0, 37, 38, 37, 0};
		gbl_contentPane.columnWeights = new double[]{0.0, 0.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);
		
		JLabel lblNewLabel = new JLabel("マインスイーパー", JLabel.CENTER);
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 0);
		gbc_lblNewLabel.gridx = 1;
		gbc_lblNewLabel.gridy = 1;
		contentPane.add(lblNewLabel, gbc_lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("難易度を選択");
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 0);
		gbc_lblNewLabel_1.gridx = 1;
		gbc_lblNewLabel_1.gridy = 3;
		contentPane.add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		JButton btn8x8 = new JButton("8x8");
		GridBagConstraints gbc_btn8x8 = new GridBagConstraints();
		gbc_btn8x8.insets = new Insets(0, 0, 5, 0);
		gbc_btn8x8.gridx = 1;
		gbc_btn8x8.gridy = 5;
		btn8x8.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				new GameFrame(8, 8, 10, 370, 370).setVisible(true);
				dispose();
				
			}
		});
		contentPane.add(btn8x8, gbc_btn8x8);
		
		JButton btn12x12 = new JButton("12x12");
		GridBagConstraints gbc_btn12x12 = new GridBagConstraints();
		gbc_btn12x12.insets = new Insets(0, 0, 5, 0);
		gbc_btn12x12.gridx = 1;
		gbc_btn12x12.gridy = 6;
		btn12x12.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				new GameFrame(12, 12, 22, 550, 550).setVisible(true);
				dispose();
				
			}
		});
		contentPane.add(btn12x12, gbc_btn12x12);
		
		JButton btn16x16 = new JButton("16x16");
		GridBagConstraints gbc_btn16x16 = new GridBagConstraints();
		gbc_btn16x16.insets = new Insets(0, 0, 5, 0);
		gbc_btn16x16.gridx = 1;
		gbc_btn16x16.gridy = 7;
		btn16x16.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				new GameFrame(16, 16, 40, 700, 700).setVisible(true);
				dispose();
				
			}
		});
		contentPane.add(btn16x16, gbc_btn16x16);
		
		JButton btn20x20 = new JButton("20x20");
		GridBagConstraints gbc_btn20x20 = new GridBagConstraints();
		gbc_btn20x20.insets = new Insets(0, 0, 5, 0);
		gbc_btn20x20.gridx = 1;
		gbc_btn20x20.gridy = 8;
		btn20x20.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				new GameFrame(20, 20, 62, 900, 800).setVisible(true);
				dispose();
			}
		});
		contentPane.add(btn20x20, gbc_btn20x20);
		
		JButton btnExit = new JButton("終了");
		GridBagConstraints gbc_btnExit = new GridBagConstraints();
		gbc_btnExit.insets = new Insets(0, 0, 5, 0);
		gbc_btnExit.gridx = 1;
		gbc_btnExit.gridy = 10;
		btnExit.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
				
			}
		});
		contentPane.add(btnExit, gbc_btnExit);

	}

}
