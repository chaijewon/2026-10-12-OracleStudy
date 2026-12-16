package com.sist.client;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.*;

public class CalendarReservation extends JFrame {

    private JPanel calendarPanel;
    private JLabel monthLabel;

    private JTextField nameField;
    private JTextField timeField;
    private JTextField contentField;

    private JLabel selectedDateLabel;
    private JTextArea reservationArea;

    private YearMonth currentMonth;
    private LocalDate selectedDate;

    // 날짜별 예약 데이터 저장
    private Map<LocalDate, ArrayList<String>> reservations
            = new HashMap<>();

    public CalendarReservation() {

        setTitle("달력 예약 관리 프로그램");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        currentMonth = YearMonth.now();
        selectedDate = LocalDate.now();

        // 상단 월 이동
        JPanel topPanel = new JPanel();

        JButton prevButton = new JButton("◀ 이전 달");
        JButton nextButton = new JButton("다음 달 ▶");

        monthLabel = new JLabel();
        monthLabel.setFont(new Font("맑은 고딕", Font.BOLD, 22));

        prevButton.addActionListener(e -> {
            currentMonth = currentMonth.minusMonths(1);
            drawCalendar();
        });

        nextButton.addActionListener(e -> {
            currentMonth = currentMonth.plusMonths(1);
            drawCalendar();
        });

        topPanel.add(prevButton);
        topPanel.add(monthLabel);
        topPanel.add(nextButton);

        add(topPanel, BorderLayout.NORTH);

        // 달력 영역
        calendarPanel = new JPanel(
                new GridLayout(0, 7, 5, 5));

        add(calendarPanel, BorderLayout.CENTER);

        // 예약 입력 영역
        JPanel bottomPanel = new JPanel(
                new GridLayout(0, 2, 5, 5));

        selectedDateLabel = new JLabel();

        nameField = new JTextField();
        timeField = new JTextField("14:00");
        contentField = new JTextField();

        JButton saveButton = new JButton("예약 등록");
        JButton deleteButton = new JButton("예약 삭제");

        reservationArea = new JTextArea(5, 30);
        reservationArea.setEditable(false);

        bottomPanel.add(new JLabel("선택 날짜"));
        bottomPanel.add(selectedDateLabel);

        bottomPanel.add(new JLabel("예약자"));
        bottomPanel.add(nameField);

        bottomPanel.add(new JLabel("예약 시간"));
        bottomPanel.add(timeField);

        bottomPanel.add(new JLabel("예약 내용"));
        bottomPanel.add(contentField);

        bottomPanel.add(saveButton);
        bottomPanel.add(deleteButton);

        bottomPanel.add(new JLabel("예약 목록"));
        bottomPanel.add(new JScrollPane(reservationArea));

        add(bottomPanel, BorderLayout.SOUTH);

        // 예약 등록
        saveButton.addActionListener(e -> saveReservation());

        // 예약 삭제
        deleteButton.addActionListener(e -> deleteReservation());

        drawCalendar();
        updateReservationList();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 달력 출력
    private void drawCalendar() {

        calendarPanel.removeAll();

        monthLabel.setText(
                currentMonth.getYear() + "년 "
                + currentMonth.getMonthValue() + "월");

        String[] days = {
                "일", "월", "화", "수", "목", "금", "토"
        };

        for (String day : days) {
            JLabel label = new JLabel(day, JLabel.CENTER);
            label.setFont(new Font("맑은 고딕", Font.BOLD, 16));
            calendarPanel.add(label);
        }

        LocalDate firstDay = currentMonth.atDay(1);

        int startDay = firstDay.getDayOfWeek().getValue() % 7;

        int lastDay = currentMonth.lengthOfMonth();

        // 첫 날짜 전 빈 공간
        for (int i = 0; i < startDay; i++) {
            calendarPanel.add(new JLabel(""));
        }

        // 날짜 버튼 생성
        for (int i = 1; i <= lastDay; i++) {

            final int day = i;

            LocalDate date = currentMonth.atDay(day);

            JButton button = new JButton(
                    String.valueOf(day));

            button.setFont(new Font("맑은 고딕", Font.BOLD, 16));

            if (reservations.containsKey(date)) {
                button.setText(day + " ●");
            }

            if (date.equals(selectedDate)) {
                button.setBackground(Color.CYAN);
            }

            button.addActionListener(e -> {

                selectedDate = date;

                selectedDateLabel.setText(date.toString());

                drawCalendar();
                updateReservationList();
            });

            calendarPanel.add(button);
        }

        calendarPanel.revalidate();
        calendarPanel.repaint();
    }

    // 예약 등록
    private void saveReservation() {

        String name = nameField.getText();
        String time = timeField.getText();
        String content = contentField.getText();

        if (name.isEmpty() || content.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "예약 정보를 입력하세요.");
            return;
        }

        String reservation =
                name + " / " + time + " / " + content;

        reservations
                .computeIfAbsent(
                        selectedDate,
                        k -> new ArrayList<>())
                .add(reservation);

        JOptionPane.showMessageDialog(
                this, "예약이 등록되었습니다.");

        nameField.setText("");
        contentField.setText("");

        drawCalendar();
        updateReservationList();
    }

    // 예약 삭제
    private void deleteReservation() {

        ArrayList<String> list =
                reservations.get(selectedDate);

        if (list == null || list.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "삭제할 예약이 없습니다.");
            return;
        }

        String[] items = list.toArray(new String[0]);

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "삭제할 예약을 선택하세요.",
                "예약 삭제",
                JOptionPane.PLAIN_MESSAGE,
                null,
                items,
                items[0]);

        if (selected != null) {
            list.remove(selected);

            if (list.isEmpty()) {
                reservations.remove(selectedDate);
            }

            drawCalendar();
            updateReservationList();
        }
    }

    // 예약 목록 출력
    private void updateReservationList() {

        selectedDateLabel.setText(selectedDate.toString());

        reservationArea.setText("");

        ArrayList<String> list =
                reservations.get(selectedDate);

        if (list != null) {
            for (String item : list) {
                reservationArea.append(item + "\n");
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CalendarReservation();
        });
    }
}

