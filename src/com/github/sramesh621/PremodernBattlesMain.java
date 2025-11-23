package com.github.sramesh621;

public class PremodernBattlesMain
  {
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Maximized Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setContentPane(new PremodernBattlePanel());
        frame.setVisible(true);
    }
  }
