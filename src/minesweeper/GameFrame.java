package minesweeper;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class GameFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int rows;
	private int cols;
	private int x;
	private int y;
	private int bombCount;
	private JButton[][] buttons;
	private Cell[][] cells;
	private boolean firstClick = true;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GameFrame frame = new GameFrame(8, 8, 10, 370, 370);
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
	public GameFrame(int rows, int cols, int bombCount, int x, int y) {

		this.rows = rows;
		this.cols = cols;
		this.bombCount = bombCount;
		this.x = x;
		this.y = y;

		//stageSelect();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(10, 10, x, y);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(rows, cols, 2, 2));

		createCells();
		createButtons();

	}

	private void createCells() {
		cells = new Cell[rows][cols];

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				cells[i][j] = new Cell();
			}
		}
	}

	private void createButtons() {
		buttons = new JButton[rows][cols];

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				buttons[i][j] = new JButton();
				//buttons[i][j].setFont(new Font("SansSerif", Font.BOLD, fontSize));
				final int row = i;
				final int col = j;
				buttons[row][col].addActionListener(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent e) {
						openCell(row, col);

					}
				});

				buttons[row][col].addMouseListener(new MouseAdapter() {
					@Override
					public void mousePressed(MouseEvent e) {

						if (SwingUtilities.isRightMouseButton(e)) {
							flagCell(row, col);
						}
					}
				});
				contentPane.add(buttons[i][j]);
			}
		}
	}

	private void setBombs(int safeRow, int safeCol) {
		Random random = new Random();
		int bombCountNow = 0;

		while (bombCountNow < bombCount) {
			int row = random.nextInt(rows);
			int col = random.nextInt(cols);

			if (Math.abs(row - safeRow) <= 1 && Math.abs(col - safeCol) <= 1) {
				continue;
			}

			if (!cells[row][col].isBomb()) {
				cells[row][col].setBomb(true);
				bombCountNow++;
			}
		}
	}

	private void countAroundBombs() {
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				int count = 0;

				for (int r = -1; r <= 1; r++) {
					for (int c = -1; c <= 1; c++) {
						if (r == 0 && c == 0) {
							continue;
						}
						int nr = i + r;
						int nc = j + c;

						if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
							if (cells[nr][nc].isBomb()) {
								count++;
							}
						}
					}
				}

				cells[i][j].setAroundBomb(count);
			}
		}
	}

	private void openCell(int row, int col) {
		if (firstClick) {
			firstClick = false;
			setBombs(row, col);
			countAroundBombs();
		}
		if (cells[row][col].isOpen()) {
			return;
		}
		if (cells[row][col].isFlag()) {
			return;
		}
		cells[row][col].setOpen(true);
		buttons[row][col].setEnabled(false);

		if (cells[row][col].isBomb()) {

			showBombs();

			JOptionPane.showMessageDialog(this, "ゲームオーバー");

			int result = JOptionPane.showConfirmDialog(
					this,
					"ゲームオーバー\nタイトルへ戻りますか？",
					"ゲームオーバー",
					JOptionPane.YES_NO_OPTION);

			if (result == JOptionPane.YES_OPTION) {
				new MenuFrame().setVisible(true);
				dispose();
			}
			dispose();
		} else {
			int number = cells[row][col].getAroundBomb();

			if (number > 0) {
				buttons[row][col].setText(String.valueOf(number));

			} else if (number == 0) {
				for (int r = -1; r <= 1; r++) {
					for (int c = -1; c <= 1; c++) {

						if (r == 0 && c == 0) {
							continue;
						}

						int nr = row + r;
						int nc = col + c;

						if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
							if (!cells[nr][nc].isBomb()) {
								openCell(nr, nc);
							}
						}
					}
				}
			}
		}

		if (checkClear()) {
			if (rows == 20) {

				JOptionPane.showMessageDialog(
						this,
						"おめでとうございます！\n\n全ステージクリア！");

				new MenuFrame().setVisible(true);
				dispose();

			} else {

				String[] options = { "次のステージへ", "タイトルへ戻る" };

				int result = JOptionPane.showOptionDialog(
						this,
						"ステージクリア！",
						"クリア",
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.INFORMATION_MESSAGE,
						null,
						options,
						options[0]);

				if (result == 0) {
					if (rows == 8) {
						new GameFrame(12, 12, 22, 550, 550).setVisible(true);
					} else if (rows == 12) {
						new GameFrame(16, 16, 40, 700, 690).setVisible(true);
					} else if (rows == 16) {
						new GameFrame(20, 20, 62, 800, 800).setVisible(true);
					}
				} else {
					new MenuFrame().setVisible(true);
				}

				dispose();
			}

			dispose();
		}
	}

	private boolean checkClear() {

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (!cells[i][j].isBomb() && !cells[i][j].isOpen()) {
					return false;
				}
			}
		}

		return true;
	}

	private void flagCell(int row, int col) {

		if (cells[row][col].isOpen()) {
			return;
		}

		if (cells[row][col].isFlag()) {
			cells[row][col].setFlag(false);
			buttons[row][col].setText("");
		} else {
			cells[row][col].setFlag(true);
			buttons[row][col].setText("🚩");
		}
	}

	private void showBombs() {

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {

				if (cells[i][j].isBomb()) {
					if (cells[i][j].isFlag()) {
						buttons[i][j].setText("🚩");
						buttons[i][j].setBackground(Color.GREEN);
					} else {
						buttons[i][j].setText("💣");
						buttons[i][j].setBackground(Color.RED);
					}

				} else if (cells[i][j].isFlag()) {

					buttons[i][j].setText("❌");
					buttons[i][j].setBackground(Color.YELLOW);
				}
				buttons[i][j].setOpaque(true);
				buttons[i][j].setEnabled(false);

			}
		}

	}

}
