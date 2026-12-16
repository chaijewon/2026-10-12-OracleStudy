package com.sist.client;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class RestaurantReservation extends JFrame {

    // 맛집 선택
    JComboBox<String> restaurant;

    // 날짜 선택
    JComboBox<Integer> year;
    JComboBox<Integer> month;
    JComboBox<Integer> day;

    // 시간 선택
    JComboBox<String> time;

    // 인원 선택
    JComboBox<Integer> people;

    public RestaurantReservation() {

        setTitle("맛집 예약 시스템");
        setSize(450, 400);
        setLayout(new GridLayout(6, 2, 10, 10));

        // 1. 맛집 목록
        restaurant = new JComboBox<>(new String[]{
            "한식당",
            "스시 전문점",
            "이탈리안 레스토랑",
            "고기 전문점"
        });

        // 2. 날짜 선택
        LocalDate today = LocalDate.now();

        year = new JComboBox<>();
        month = new JComboBox<>();
        day = new JComboBox<>();

        // 년도
        for (int i = today.getYear();
             i <= today.getYear() + 1; i++) {
            year.addItem(i);
        }

        // 월
        for (int i = 1; i <= 12; i++) {
            month.addItem(i);
        }

        // 일
        for (int i = 1; i <= 31; i++) {
            day.addItem(i);
        }

        year.setSelectedItem(today.getYear());
        month.setSelectedItem(today.getMonthValue());
        day.setSelectedItem(today.getDayOfMonth());

        // 3. 예약 시간
        time = new JComboBox<>(new String[]{
            "11:00", "12:00", "13:00",
            "17:00", "18:00", "19:00", "20:00"
        });

        // 4. 예약 인원
        people = new JComboBox<>();

        for (int i = 1; i <= 10; i++) {
            people.addItem(i);
        }

        // 화면에 컴포넌트 배치
        add(new JLabel("맛집 선택"));
        add(restaurant);

        add(new JLabel("예약 날짜"));
        
        JPanel datePanel = new JPanel();

        datePanel.add(year);
        datePanel.add(new JLabel("년"));

        datePanel.add(month);
        datePanel.add(new JLabel("월"));

        datePanel.add(day);
        datePanel.add(new JLabel("일"));

        add(datePanel);

        add(new JLabel("예약 시간"));
        add(time);

        add(new JLabel("예약 인원"));
        add(people);

        // 예약 버튼
        JButton btn = new JButton("예약하기");

        add(new JLabel(""));
        add(btn);

        // 예약 이벤트
        btn.addActionListener(e -> {

            String restaurantName =
                    restaurant.getSelectedItem().toString();

            String date = year.getSelectedItem() + "-"
                    + month.getSelectedItem() + "-"
                    + day.getSelectedItem();

            String selectedTime =
                    time.getSelectedItem().toString();

            String selectedPeople =
                    people.getSelectedItem() + "명";

            String message =
                    "맛집 : " + restaurantName + "\n"
                    + "날짜 : " + date + "\n"
                    + "시간 : " + selectedTime + "\n"
                    + "인원 : " + selectedPeople;

            JOptionPane.showMessageDialog(
                    this, message, "예약 확인",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {

        new RestaurantReservation();
    }
}

