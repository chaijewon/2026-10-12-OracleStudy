package com.sist.client;

import javax.swing.*;
import java.awt.*;
import java.time.*;

public class SimpleCalendar extends JFrame {

    private JLabel title;
    private JPanel panel;

    public SimpleCalendar() {

        setTitle("예약 달력");
        setSize(500, 450);
        setLayout(new BorderLayout());

        YearMonth month = YearMonth.now();

        title = new JLabel("", JLabel.CENTER);
        title.setFont(new Font("맑은 고딕", Font.BOLD, 22));

        panel = new JPanel(new GridLayout(0, 7, 5, 5));

        JButton prev = new JButton("이전");
        JButton next = new JButton("다음");

        JPanel top = new JPanel();
        top.add(prev);
        top.add(title);
        top.add(next);

        add(top, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        final YearMonth[] current = {month};

        prev.addActionListener(e -> {
            current[0] = current[0].minusMonths(1);
            draw(current[0]);
        });

        next.addActionListener(e -> {
            current[0] = current[0].plusMonths(1);
            draw(current[0]);
        });

        draw(month);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void draw(YearMonth month) {

        panel.removeAll();

        title.setText(month.getYear() + "년 "
                + month.getMonthValue() + "월");

        String[] days = {
            "일", "월", "화", "수", "목", "금", "토"
        };

        for (String day : days) {
            panel.add(new JLabel(day, JLabel.CENTER));
        }

        int start = month.atDay(1)
                .getDayOfWeek().getValue() % 7;

        for (int i = 0; i < start; i++) {
            panel.add(new JLabel(""));
        }

        for (int i = 1; i <= month.lengthOfMonth(); i++) {

            int day = i;

            JButton btn = new JButton(String.valueOf(day));

            btn.addActionListener(e -> {

                String date = month.getYear() + "-"
                        + month.getMonthValue() + "-"
                        + day;

                String name = JOptionPane.showInputDialog(
                        this, date + " 예약자 이름");

                if (name != null && !name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this, date + "\n예약자: " + name);
                }
            });

            panel.add(btn);
        }

        panel.revalidate();
        panel.repaint();
    }

    public static void main(String[] args) {
        new SimpleCalendar();
    }
}

