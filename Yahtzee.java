import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.io.*;
import java.math.*;

class yahtzee
{
	private static int width = 700;
	private static int height = 400;
	private static JButton dice1;
	private static JButton dice2;
	private static JButton dice3;
	private static JButton dice4;
	private static JButton dice5;
	private static JButton roll;
	private static JButton ones;
	private static JButton twos;
	private static JButton threes;
	private static JButton fours;
	private static JButton fives;
	private static JButton sixes;
	private static JButton threeOfAKind;
	private static JButton fourOfAKind;
	private static JButton fullHouse;
	private static JButton smallStraight;
	private static JButton largeStraight;
	private static JButton yahtzee;
	private static JButton chance;
	private static JLabel labelDice1;
	private static JLabel labelDice2;
	private static JLabel labelDice3;
	private static JLabel labelDice4;
	private static JLabel labelDice5;
	private static JLabel labelOnes;
	private static JLabel labelTwos;
	private static JLabel labelThrees;
	private static JLabel labelFours;
	private static JLabel labelFives;
	private static JLabel labelSixes;
	private static JLabel labelThreeOfAKind;
	private static JLabel labelFourOfAKind;
	private static JLabel labelFullHouse;
	private static JLabel labelSmallStraight;
	private static JLabel labelLargeStraight;
	private static JLabel labelYahtzee;
	private static JLabel labelChance;
	private static JLabel empty;
	private static JLabel gameScore;
	private static JDialog popUpDialog;
	private static int rollNumber;
	private static int turn;
	private static boolean[] selectedDice;
	private static boolean[] keys;
	private static JFrame f;
	private static int ratio;
	
	public static void main(String[] args)
	{
		ratio = 1;
		keys = new boolean[13];
		for (int i = 0; i < 13; i++)
		{
			keys[i] = true;
		}
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
		turn = 0;
		f = new JFrame();
		f.setPreferredSize(new Dimension(width, height));
		f.setMinimumSize(new Dimension(width, height));
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JMenuBar menuBar = new JMenuBar();
		JMenu menu = new JMenu("Menu");
		JMenuItem reset = new JMenuItem("Reset");
		reset.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_R, java.awt.event.ActionEvent.ALT_MASK));
		JMenuItem fileExit = new JMenuItem("Exit");	
		fileExit.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.ActionEvent.ALT_MASK));
		
		MenuItemActionListener resetActionListener = new MenuItemActionListener(reset);
		MenuItemActionListener fileExitMenuItemActionListener = new MenuItemActionListener(fileExit);
		reset.addActionListener(resetActionListener);
		fileExit.addActionListener(fileExitMenuItemActionListener);
		menuBar.add(menu);
		menu.add(reset);
		menu.add(fileExit);
		
		JPanel leftButtonPanel = new JPanel();
		leftButtonPanel.setBorder(new javax.swing.border.LineBorder(new Color(0, 0, 0, 255), 2));
		GridBagLayout gridBagLayoutLeft = new GridBagLayout();
		GridBagConstraints buttonPanelConstraintsLeft = new GridBagConstraints();
		leftButtonPanel.setLayout(gridBagLayoutLeft);
		leftButtonPanel.setPreferredSize(new Dimension(330, 300));
		leftButtonPanel.setMinimumSize(new Dimension(330, 300));
		
		JPanel rightButtonPanel = new JPanel();
		rightButtonPanel.setBorder(new javax.swing.border.LineBorder(new Color(0, 0, 0, 255), 2));
		GridBagLayout gridBagLayoutRight = new GridBagLayout();
		GridBagConstraints buttonPanelConstraintsRight = new GridBagConstraints();
		rightButtonPanel.setLayout(gridBagLayoutRight);
		rightButtonPanel.setPreferredSize(new Dimension(330, 300));
		rightButtonPanel.setMinimumSize(new Dimension(330, 300));
		
		buttonPanelConstraintsLeft.fill = GridBagConstraints.NONE;
		buttonPanelConstraintsLeft.anchor = GridBagConstraints.CENTER;
		buttonPanelConstraintsLeft.weightx = 1;
		buttonPanelConstraintsLeft.weighty = 1;
		
		buttonPanelConstraintsRight.fill = GridBagConstraints.NONE;
		buttonPanelConstraintsRight.anchor = GridBagConstraints.CENTER;
		buttonPanelConstraintsRight.weightx = 1;
		buttonPanelConstraintsRight.weighty = 1;
		
		JPanel mainButtonPanel = new JPanel();
		mainButtonPanel.setBorder(new javax.swing.border.LineBorder(new Color(0, 0, 0, 255), 2));
		BoxLayout boxLayout = new BoxLayout(mainButtonPanel, BoxLayout.X_AXIS);
		mainButtonPanel.setLayout(boxLayout);
		
		mainButtonPanel.add(leftButtonPanel);
		mainButtonPanel.add(rightButtonPanel);
		
		JPanel dicePanel = new JPanel();
		dicePanel.setBorder(new javax.swing.border.LineBorder(new Color(0, 0, 0, 255), 2));
		GridBagLayout gridBagLayoutDice = new GridBagLayout();
		GridBagConstraints panelConstraintsDice = new GridBagConstraints();
		dicePanel.setLayout(gridBagLayoutDice);
		dicePanel.setPreferredSize(new Dimension(680, 100));
		dicePanel.setMinimumSize(new Dimension(680, 100));
		panelConstraintsDice.fill = GridBagConstraints.NONE;
		panelConstraintsDice.anchor = GridBagConstraints.CENTER;
		panelConstraintsDice.weightx = 1;
		panelConstraintsDice.weighty = 1;
		
		JPanel mainPanel = new JPanel();
		mainPanel.setBorder(new javax.swing.border.LineBorder(new Color(0, 0, 0, 255), 2));
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(menuBar, BorderLayout.NORTH);
		mainPanel.add(mainButtonPanel, BorderLayout.CENTER);
		mainPanel.add(dicePanel, BorderLayout.SOUTH);
		
		ones = new JButton("1");
		twos = new JButton("2");
		threes = new JButton("3");
		fours = new JButton("4");
		fives = new JButton("5");
		sixes = new JButton("6");
		threeOfAKind = new JButton("3X");
		fourOfAKind = new JButton("4X");
		fullHouse = new JButton("FH");
		smallStraight = new JButton("SS");
		largeStraight = new JButton("LS");
		yahtzee = new JButton("5X");
		chance = new JButton("??");
		
		ButtonActionListener onesAL = new ButtonActionListener(ones);
		ButtonActionListener twosAL = new ButtonActionListener(twos);
		ButtonActionListener threesAL = new ButtonActionListener(threes);
		ButtonActionListener foursAL = new ButtonActionListener(fours);
		ButtonActionListener fivesAL = new ButtonActionListener(fives);
		ButtonActionListener sixesAL = new ButtonActionListener(sixes);
		ButtonActionListener threeOfAKindAL = new ButtonActionListener(threeOfAKind);
		ButtonActionListener fourOfAKindAL = new ButtonActionListener(fourOfAKind);
		ButtonActionListener fullHouseAL = new ButtonActionListener(fullHouse);
		ButtonActionListener smallStraightAL = new ButtonActionListener(smallStraight);
		ButtonActionListener largeStraightAL = new ButtonActionListener(largeStraight);
		ButtonActionListener yahtzeeAL = new ButtonActionListener(yahtzee);
		ButtonActionListener chanceAL = new ButtonActionListener(chance);
		
		ones.addActionListener(onesAL);
		twos.addActionListener(twosAL);
		threes.addActionListener(threesAL);
		fours.addActionListener(foursAL);
		fives.addActionListener(fivesAL);
		sixes.addActionListener(sixesAL);
		threeOfAKind.addActionListener(threeOfAKindAL);
		fourOfAKind.addActionListener(fourOfAKindAL);
		fullHouse.addActionListener(fullHouseAL);
		smallStraight.addActionListener(smallStraightAL);
		largeStraight.addActionListener(largeStraightAL);
		yahtzee.addActionListener(yahtzeeAL);
		chance.addActionListener(chanceAL);

		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		labelOnes = new JLabel("0");
		labelTwos = new JLabel("0");
		labelThrees = new JLabel("0");
		labelFours = new JLabel("0");
		labelFives = new JLabel("0");
		labelSixes = new JLabel("0");
		labelThreeOfAKind = new JLabel("0");
		labelFourOfAKind = new JLabel("0");
		labelFullHouse = new JLabel("0");
		labelSmallStraight = new JLabel("0");
		labelLargeStraight = new JLabel("0");
		labelYahtzee = new JLabel("0");
		labelChance = new JLabel("0");
		empty = new JLabel(Integer.toString(rollNumber));
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 0;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(ones, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 0;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelOnes, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 1;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(twos, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 1;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelTwos, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 2;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(threes, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 2;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelThrees, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 3;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(fours, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 3;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelFours, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 4;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(fives, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 4;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelFives, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 5;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(sixes, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 1;
		buttonPanelConstraintsLeft.gridy = 5;
		buttonPanelConstraintsLeft.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutLeft.setConstraints(labelSixes, buttonPanelConstraintsLeft);
		
		buttonPanelConstraintsLeft.gridx = 0;
		buttonPanelConstraintsLeft.gridy = 6;
		buttonPanelConstraintsLeft.gridwidth = 1;
		gridBagLayoutLeft.setConstraints(empty, buttonPanelConstraintsLeft);
		
		leftButtonPanel.add(ones);
		leftButtonPanel.add(labelOnes);
		leftButtonPanel.add(twos);
		leftButtonPanel.add(labelTwos);
		leftButtonPanel.add(threes);
		leftButtonPanel.add(labelThrees);
		leftButtonPanel.add(fours);
		leftButtonPanel.add(labelFours);
		leftButtonPanel.add(fives);
		leftButtonPanel.add(labelFives);
		leftButtonPanel.add(sixes);
		leftButtonPanel.add(labelSixes);
		leftButtonPanel.add(empty);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 0;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(threeOfAKind, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 0;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelThreeOfAKind, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 1;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(fourOfAKind, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 1;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelFourOfAKind, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 2;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(fullHouse, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 2;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelFullHouse, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 3;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(smallStraight, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 3;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelSmallStraight, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 4;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(largeStraight, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 4;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelLargeStraight, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 5;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(yahtzee, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 5;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelYahtzee, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 0;
		buttonPanelConstraintsRight.gridy = 6;
		buttonPanelConstraintsRight.gridwidth = 1;
		gridBagLayoutRight.setConstraints(chance, buttonPanelConstraintsRight);
		
		buttonPanelConstraintsRight.gridx = 1;
		buttonPanelConstraintsRight.gridy = 6;
		buttonPanelConstraintsRight.gridwidth = GridBagConstraints.REMAINDER;
		gridBagLayoutRight.setConstraints(labelChance, buttonPanelConstraintsRight);
		
		rightButtonPanel.add(threeOfAKind);
		rightButtonPanel.add(labelThreeOfAKind);
		rightButtonPanel.add(fourOfAKind);
		rightButtonPanel.add(labelFourOfAKind);
		rightButtonPanel.add(fullHouse);
		rightButtonPanel.add(labelFullHouse);
		rightButtonPanel.add(smallStraight);
		rightButtonPanel.add(labelSmallStraight);
		rightButtonPanel.add(largeStraight);
		rightButtonPanel.add(labelLargeStraight);
		rightButtonPanel.add(yahtzee);
		rightButtonPanel.add(labelYahtzee);
		rightButtonPanel.add(chance);
		rightButtonPanel.add(labelChance);
		
		dice1 = new JButton("D1");
		dice2 = new JButton("D2");
		dice3 = new JButton("D3");
		dice4 = new JButton("D4");
		dice5 = new JButton("D5");
		roll = new JButton("Roll");
		
		ButtonActionListener dice1AL = new ButtonActionListener(dice1);
		ButtonActionListener dice2AL = new ButtonActionListener(dice2);
		ButtonActionListener dice3AL = new ButtonActionListener(dice3);
		ButtonActionListener dice4AL = new ButtonActionListener(dice4);
		ButtonActionListener dice5AL = new ButtonActionListener(dice5);
		ButtonActionListener rollAL = new ButtonActionListener(roll);
		
		dice1.addActionListener(dice1AL);
		dice2.addActionListener(dice2AL);
		dice3.addActionListener(dice3AL);
		dice4.addActionListener(dice4AL);
		dice5.addActionListener(dice5AL);
		roll.addActionListener(rollAL);
		
		dice1.setEnabled(true);
		dice2.setEnabled(true);
		dice3.setEnabled(true);
		dice4.setEnabled(true);
		dice5.setEnabled(true);
		roll.setEnabled(true);
		
		labelDice1 = new JLabel("0");
		labelDice2 = new JLabel("0");
		labelDice3 = new JLabel("0");
		labelDice4 = new JLabel("0");
		labelDice5 = new JLabel("0");
		
		panelConstraintsDice.gridx = 0;
		panelConstraintsDice.gridy = 0;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(labelDice1, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 0;
		panelConstraintsDice.gridy = 1;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(dice1, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 1;
		panelConstraintsDice.gridy = 0;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(labelDice2, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 1;
		panelConstraintsDice.gridy = 1;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(dice2, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 2;
		panelConstraintsDice.gridy = 0;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(labelDice3, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 2;
		panelConstraintsDice.gridy = 1;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(dice3, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 3;
		panelConstraintsDice.gridy = 0;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(labelDice4, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 3;
		panelConstraintsDice.gridy = 1;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(dice4, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 4;
		panelConstraintsDice.gridy = 0;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(labelDice5, panelConstraintsDice);
		
		panelConstraintsDice.gridx = 4;
		panelConstraintsDice.gridy = 1;
		panelConstraintsDice.gridwidth = 1;
		gridBagLayoutDice.setConstraints(dice5, panelConstraintsDice);

		
		panelConstraintsDice.gridx = 0;
		panelConstraintsDice.gridy = 2;
		panelConstraintsDice.gridwidth = 5 * ratio;
		roll.setPreferredSize(new Dimension(600,25));
		gridBagLayoutDice.setConstraints(roll, panelConstraintsDice);
		
		dicePanel.add(labelDice1);
		dicePanel.add(dice1);
		dicePanel.add(labelDice2);
		dicePanel.add(dice2);
		dicePanel.add(labelDice3);
		dicePanel.add(dice3);
		dicePanel.add(labelDice4);
		dicePanel.add(dice4);
		dicePanel.add(labelDice5);
		dicePanel.add(dice5);
		dicePanel.add(roll);
		
		f.setContentPane(mainPanel);
		f.validate();
		f.setVisible(true);
		
	}
	
	private static int diceRoll()
	{
		int dice = (int)(Math.random()*6+1);
		return dice;
	}
	
	private static void selectDice(int i)
	{
		selectedDice[i] = !(selectedDice[i]);
	}
	
	private static void rollCount()
	{
		rollNumber = rollNumber + 1;
		empty.setText(Integer.toString(rollNumber));
		if (rollNumber == 5)
		{
			dice1.setEnabled(true);
			dice2.setEnabled(true);
			dice3.setEnabled(true);
			dice4.setEnabled(true);
			dice5.setEnabled(true);
			roll.setEnabled(true);
			rollNumber = 0;
		}
		else if (rollNumber == 3)
		{
			dice1.setEnabled(false);
			dice2.setEnabled(false);
			dice3.setEnabled(false);
			dice4.setEnabled(false);
			dice5.setEnabled(false);
			roll.setEnabled(false);
		}
	}
	
	private static void playOnes()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 1)
			{
				score = score + 1;
			}
		}
		labelOnes.setText(Integer.toString(score));
		ones.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[0] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playTwos()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 2)
			{
				score = score + 2;
			}
		}
		labelTwos.setText(Integer.toString(score));
		twos.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[1] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playThrees()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 3)
			{
				score = score + 3;
			}
		}
		labelThrees.setText(Integer.toString(score));
		threes.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[2] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playFours()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 4)
			{
				score = score + 4;
			}
		}
		labelFours.setText(Integer.toString(score));
		fours.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[3] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playFives()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 5)
			{
				score = score + 5;
			}
		}
		labelFives.setText(Integer.toString(score));
		fives.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[4] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playSixes()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for(int i = 0; i < 5; i++)
		{
			if(diceHand[i] == 6)
			{
				score = score + 6;
			}
		}
		labelSixes.setText(Integer.toString(score));
		sixes.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[5] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playThreeOfAKind()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		int sameRolls = 0;
		for(int i = 0; i < 5; i++)
		{
			sameRolls = searchArray(diceHand, diceHand[i]);
			if (sameRolls < 3)
			{
				continue;
			}
			else
			{
				for (int j : diceHand)
				{
					score = score + j;
				}
				break;
			}
		}
		
		labelThreeOfAKind.setText(Integer.toString(score));
		threeOfAKind.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[6] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playFourOfAKind()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		int sameRolls = 0;
		for(int i = 0; i < 5; i++)
		{
			sameRolls = searchArray(diceHand, diceHand[i]);
			if (sameRolls < 4)
			{
				continue;
			}
			else
			{
				for (int j = 0; j < 5; j++)
				{
					score = score + diceHand[j];
				}
				break;
			}
		}
		
		labelFourOfAKind.setText(Integer.toString(score));
		fourOfAKind.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[7] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playFullHouse()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		int sameRolls = 0;
		int sameRolls2 = 0;
		for(int i = 0; i < 5; i++)
		{
			sameRolls = searchArray(diceHand, diceHand[i]);
			if (sameRolls == 3)
			{
				for(int j = 0; j < 5; j++)
				{
					sameRolls2 = searchArray(diceHand, j);
					if (sameRolls2 == 2)
					{
						score = 25;
					}
				}
				break;
			}
		}
		labelFullHouse.setText(Integer.toString(score));
		fullHouse.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[8] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playSmallStraight()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		selectionSort(diceHand);
		int sameRolls = 0;
		int sameRolls2 = 0;
		outerloop: for (int i = 0; i < 5; i++)
		{
			sameRolls = searchArray(diceHand, diceHand[i]);
			if (sameRolls == 2)
			{
				for (int j = 0; j < 5; j++)
				{
					sameRolls2 = searchArray(diceHand, diceHand[j]);
					if (sameRolls2 > 1 & diceHand[i] != diceHand[j])
					{
						break outerloop;
					}
					else if(j == 4)
					{
						if (diceHand[0] == 1 & (diceHand[3] == 4 | diceHand[4] == 4))
						{
							score = 30;
						}
						if (diceHand[0] == 2 & (diceHand[3] == 5 | diceHand[4] == 5))
						{
							score = 30;
						}
						if (diceHand[0] == 3 & (diceHand[3] == 6 | diceHand[4] == 6))
						{
							score = 30;
						}
					}
				}
			}
			else if (sameRolls > 2)
			{
				break;
			}
		}
		labelSmallStraight.setText(Integer.toString(score));
		smallStraight.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[9] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playLargeStraight()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		selectionSort(diceHand);
		int sameRolls = 0;
		for (int i = 0; i < 5; i++)
		{
			sameRolls = searchArray(diceHand, diceHand[i]);
			if (sameRolls > 1)
			{
				break;
			}
			if (!(diceHand[0] == 1 & diceHand[4] == 6))
			{
				score = 40;
			}
		}
		labelLargeStraight.setText(Integer.toString(score));
		largeStraight.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[10] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playYahtzee()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		int sameRolls = 0;
		sameRolls = searchArray(diceHand, diceHand[0]);
		if (sameRolls == 5)
		{
			score = 50;
		}
		labelYahtzee.setText(Integer.toString(score));
		yahtzee.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[11] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void playChance()
	{
		int score = 0;
		int[] diceHand = new int[5];
		diceHand[0] = Integer.parseInt(labelDice1.getText());
		diceHand[1] = Integer.parseInt(labelDice2.getText());
		diceHand[2] = Integer.parseInt(labelDice3.getText());
		diceHand[3] = Integer.parseInt(labelDice4.getText());
		diceHand[4] = Integer.parseInt(labelDice5.getText());
		for (int i = 0; i < 5; i++)
		{
			score = score + diceHand[i];
		}
		labelChance.setText(Integer.toString(score));
		chance.setEnabled(false);
		rollNumber = 4;
		rollCount();
		turn++;
		if (turn == 13)
		{
			gameOver();
		}
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		
		keys[12] = false;
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		
		selectedDice = new boolean[5];
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void gameOver()
	{
		int score = 0;
		int[] scores = new int[13];
		scores[0] = Integer.parseInt(labelOnes.getText());
		scores[1] = Integer.parseInt(labelTwos.getText());
		scores[2] = Integer.parseInt(labelThrees.getText());
		scores[3] = Integer.parseInt(labelFours.getText());
		scores[4] = Integer.parseInt(labelFives.getText());
		scores[5] = Integer.parseInt(labelSixes.getText());
		scores[6] = Integer.parseInt(labelThreeOfAKind.getText());
		scores[7] = Integer.parseInt(labelFourOfAKind.getText());
		scores[8] = Integer.parseInt(labelFullHouse.getText());
		scores[9] = Integer.parseInt(labelSmallStraight.getText());
		scores[10] = Integer.parseInt(labelLargeStraight.getText());
		scores[11] = Integer.parseInt(labelYahtzee.getText());
		scores[12] = Integer.parseInt(labelChance.getText());
		for(int i = 0; i < 13; i++)
		{
			score = score + scores[i];
		}
		JPanel popUpPanel = new JPanel();
		gameScore = new JLabel(Integer.toString(score));
		Font currentFont = gameScore.getFont();
		Font newFont = currentFont.deriveFont(50f);
		gameScore.setFont(newFont);
        popUpPanel.add(gameScore);
        popUpPanel.setBackground(Color.LIGHT_GRAY);
        popUpDialog = new JDialog(f, "Final score is: ", true);
        popUpDialog.add(popUpPanel);
        popUpDialog.setSize(250, 150);
        popUpDialog.setLocationRelativeTo(f);
        popUpDialog.setVisible(true);
	}
	
	private static void resetGame()
	{
		labelOnes.setText("0");
		labelTwos.setText("0");
		labelThrees.setText("0");
		labelFours.setText("0");
		labelFives.setText("0");
		labelSixes.setText("0");
		labelThreeOfAKind.setText("0");
		labelFourOfAKind.setText("0");
		labelFullHouse.setText("0");
		labelSmallStraight.setText("0");
		labelLargeStraight.setText("0");
		labelYahtzee.setText("0");
		labelChance.setText("0");
		labelDice1.setText("0");
		labelDice2.setText("0");
		labelDice3.setText("0");
		labelDice4.setText("0");
		labelDice5.setText("0");
		rollNumber = 0;
		turn = 0;
		
		ones.setEnabled(false);	
		twos.setEnabled(false);	
		threes.setEnabled(false);	
		fours.setEnabled(false);	
		fives.setEnabled(false);	
		sixes.setEnabled(false);	
		threeOfAKind.setEnabled(false);	
		fourOfAKind.setEnabled(false);	
		fullHouse.setEnabled(false);	
		smallStraight.setEnabled(false);	
		largeStraight.setEnabled(false);	
		yahtzee.setEnabled(false);	
		chance.setEnabled(false);
		roll.setEnabled(true);
		popUpDialog.setVisible(false);
		
		for (int i = 0; i < 13; i++)
		{
			keys[i] = true;
		}
		
		for (int j = 0; j < 5; j++)
		{
			selectedDice[j] = true;
		}
	}
	
	private static void selectionSort(int[] array)
	{
		for ( int i = 0; i < array.length - 1; i++ )
		{
			int minIndex = i;
			for ( int j = i + 1; j < array.length; j++ )
			{
				if ( array[j] < array[minIndex] )
				{
					minIndex = j;
				}
			}
			if ( minIndex != i)
			{
				int temp = array[i];
				array[i] = array[minIndex];
				array[minIndex] = temp;
			}
		}
	}
	
	private static int searchArray(int[] array, int num)
	{
		int random_int = 0;
		for( int i = 0; i < array.length; i++)
		{
			if(num == array[i])
			{
				random_int++;
			}
		}
		return random_int;
	}
	
	static class ButtonActionListener implements java.awt.event.ActionListener
	{
		private javax.swing.JButton b;
		
		ButtonActionListener(javax.swing.JButton b)
		{
			this.b = b;
		}
		
		public void actionPerformed(java.awt.event.ActionEvent e)
		{
			System.out.println("action performed on " + b.getText() + " button");
			if( b.getText().toLowerCase().equals("1") )
			{
				playOnes();
			}
			if( b.getText().toLowerCase().equals("2") )
			{
				playTwos();
			}
			if( b.getText().toLowerCase().equals("3") )
			{
				playThrees();
			}
			if( b.getText().toLowerCase().equals("4") )
			{
				playFours();
			}
			if( b.getText().toLowerCase().equals("5") )
			{
				playFives();
			}
			if( b.getText().toLowerCase().equals("6") )
			{
				playSixes();
			}
			if( b.getText().toLowerCase().equals("3x") )
			{
				playThreeOfAKind();
			}
			if( b.getText().toLowerCase().equals("4x") )
			{
				playFourOfAKind();
			}
			if( b.getText().toLowerCase().equals("fh") )
			{
				playFullHouse();
			}
			if( b.getText().toLowerCase().equals("ss") )
			{
				playSmallStraight();
			}
			if( b.getText().toLowerCase().equals("ls") )
			{
				playLargeStraight();
			}
			if( b.getText().toLowerCase().equals("5x") )
			{
				playYahtzee();
			}
			if( b.getText().toLowerCase().equals("??") )
			{
				playChance();
			}
			if( b.getText().toLowerCase().equals("d1") )
			{
				selectDice(0);
			}
			if( b.getText().toLowerCase().equals("d2") )
			{
				selectDice(1);
			}
			if( b.getText().toLowerCase().equals("d3") )
			{
				selectDice(2);
			}
			if( b.getText().toLowerCase().equals("d4") )
			{
				selectDice(3);
			}
			if( b.getText().toLowerCase().equals("d5") )
			{
				selectDice(4);
			}
			if( b.getText().toLowerCase().equals("roll") )
			{
				rollCount();
				int[] diceHand = new int[5];
				diceHand[0] = Integer.parseInt(labelDice1.getText());
				diceHand[1] = Integer.parseInt(labelDice2.getText());
				diceHand[2] = Integer.parseInt(labelDice3.getText());
				diceHand[3] = Integer.parseInt(labelDice4.getText());
				diceHand[4] = Integer.parseInt(labelDice5.getText());
				for(int i = 0; i < 5; i++)
				{
					if (selectedDice[i])
					{
						diceHand[i] = diceRoll();
						selectedDice[i] = false;
					}
				}
				labelDice1.setText(Integer.toString(diceHand[0]));
				labelDice2.setText(Integer.toString(diceHand[1]));
				labelDice3.setText(Integer.toString(diceHand[2]));
				labelDice4.setText(Integer.toString(diceHand[3]));
				labelDice5.setText(Integer.toString(diceHand[4]));
	
				ones.setEnabled(keys[0]);	
				twos.setEnabled(keys[1]);	
				threes.setEnabled(keys[2]);	
				fours.setEnabled(keys[3]);	
				fives.setEnabled(keys[4]);	
				sixes.setEnabled(keys[5]);	
				threeOfAKind.setEnabled(keys[6]);	
				fourOfAKind.setEnabled(keys[7]);	
				fullHouse.setEnabled(keys[8]);	
				smallStraight.setEnabled(keys[9]);	
				largeStraight.setEnabled(keys[10]);	
				yahtzee.setEnabled(keys[11]);	
				chance.setEnabled(keys[12]);
			}
		}
	}
	
	static class MenuItemActionListener implements java.awt.event.ActionListener
	{
		private javax.swing.JMenuItem m;
		
		MenuItemActionListener(javax.swing.JMenuItem m)
		{
			this.m = m;
		}
		
		public void actionPerformed(java.awt.event.ActionEvent e)
		{
			System.out.println("action performed on " + m.getText() + " menu item");
			if( m.getText().toLowerCase().equals("exit") )
			{
				System.exit(0);
			}
			if( m.getText().toLowerCase().equals("reset") )
			{
				resetGame();
			}
		}
	}
	
}