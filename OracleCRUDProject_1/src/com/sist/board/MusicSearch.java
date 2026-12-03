package com.sist.board;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MusicSearch extends JFrame {

    JTextField tf;
    JTable table;
    DefaultTableModel model;

    String[][] music = {
        {"1", "Dynamite", "BTS", "POP"},
        {"2", "좋은 날", "아이유", "발라드"},
        {"3", "Supernova", "aespa", "댄스"},
        {"4", "사건의 지평선", "윤하", "발라드"},
        {"5", "Love Lee", "AKMU", "POP"},
        {"6", "Hype Boy", "NewJeans", "댄스"},
        {"7", "벚꽃 엔딩", "버스커버스커", "발라드"},
        {"8", "Ditto", "NewJeans", "POP"}
    };

    public MusicSearch() {

        setTitle("MUSIC SEARCH");
        setSize(750, 550);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(
            new Color(25, 32, 48)
        );

        // 상단 검색 영역
        JPanel top = new JPanel(new FlowLayout());
        top.setBackground(new Color(25, 32, 48));

        JLabel title = new JLabel("MUSIC SEARCH");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("맑은 고딕",
                Font.BOLD, 22));

        tf = new JTextField(20);
        JButton btn = new JButton("검색");
        JButton allBtn = new JButton("전체 목록");

        top.add(title);
        top.add(tf);
        top.add(btn);
        top.add(allBtn);

        add(top, BorderLayout.NORTH);

        // 음악 목록
        String[] columns = {
            "번호", "곡 제목", "가수", "장르"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("맑은 고딕",
                Font.PLAIN, 13));

        table.getTableHeader().setBackground(
            new Color(70, 80, 110)
        );
        table.getTableHeader().setForeground(
            Color.WHITE
        );

        table.setBackground(new Color(35, 45, 65));
        table.setForeground(Color.WHITE);
        table.setSelectionBackground(
            new Color(100, 80, 160)
        );

        JScrollPane scroll =
            new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        // 하단 영역
        JLabel bottom = new JLabel(
            "  음악 검색 프로그램"
        );
        bottom.setForeground(Color.WHITE);
        bottom.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        add(bottom, BorderLayout.SOUTH);

        // 전체 목록 출력
        showMusic(music);

        // 검색 버튼
        btn.addActionListener(e -> search());

        // Enter 검색
        tf.addActionListener(e -> search());

        // 전체 목록 버튼
        allBtn.addActionListener(e -> {
            tf.setText("");
            showMusic(music);
        });

        setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 전체 음악 출력
    public void showMusic(String[][] data) {

        model.setRowCount(0);

        for (String[] row : data) {
            model.addRow(row);
        }
    }

    // 음악 검색
    public void search() {

        String keyword =
            tf.getText().trim().toLowerCase();

        model.setRowCount(0);

        for (String[] row : music) {

            String title = row[1].toLowerCase();
            String singer = row[2].toLowerCase();
            String genre = row[3].toLowerCase();

            if (title.contains(keyword)
                    || singer.contains(keyword)
                    || genre.contains(keyword)) {

                model.addRow(row);
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MusicSearch();
        });
    }
}
