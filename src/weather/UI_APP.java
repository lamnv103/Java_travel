package weather;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

public class UI_APP extends JPanel {

    private static final long serialVersionUID = 1L;

    // Các thành phần UI
    private JComboBox<String> comboBox;
    private JLabel dateLabel, cityLabel, countryLabel, weatherLabel, tempLabel, pressureLabel, cloudLabel, windLabel, humidityLabel;
    private JButton searchButton, prevButton, nextButton;

    public UI_APP() {
		setBounds(0, 103, 1183, 673);
		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);
        setBackground(new Color(240, 248, 255)); // Màu nền nhẹ (AliceBlue)

        // Tiêu đề
        JLabel titleLabel = new JLabel("🌤️ Weather Forecast");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        titleLabel.setBounds(30, 10, 500, 50);
        titleLabel.setForeground(new Color(25, 25, 112));
        add(titleLabel);

        // Chọn thành phố
        JLabel lblCity = new JLabel("Chọn thành phố:");
        lblCity.setFont(new Font("Arial", Font.BOLD, 16));
        lblCity.setBounds(600, 20, 150, 30);
        add(lblCity);

        String[] cities = {
        	    "Hà Nội", "Đà Nẵng", "Hồ Chí Minh", "Cần Thơ", "Hải Phòng", "Huế",
        	    "Nha Trang", "Buôn Ma Thuột", "Vũng Tàu", "Đà Lạt", "Pleiku", "Vinh",
        	    "Quảng Ngãi", "Nam Định", "Thái Bình", "Phan Thiết", "Long Xuyên", "Rạch Giá",
        	    "Bạc Liêu", "Cà Mau", "Tây Ninh", "Biên Hòa", "Bình Dương", "Thủ Dầu Một",
        	    "Sóc Trăng", "Trà Vinh", "Hạ Long", "Lạng Sơn", "Sơn La", "Điện Biên"
        	};
        comboBox = new JComboBox<>(cities);
        comboBox.setBounds(730, 20, 200, 30);
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        add(comboBox);

        searchButton = new JButton("Tìm");
        searchButton.setBounds(950, 20, 70, 30);
        searchButton.setBackground(new Color(100, 149, 237));
        searchButton.setForeground(Color.WHITE);
        add(searchButton);

        // Panel thông tin thời tiết
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(null);
        infoPanel.setBounds(30, 80, 1120, 200); // Tăng chiều cao để thoáng hơn
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Thông tin thời tiết"));
        add(infoPanel);

        // Các nhãn thông tin
        dateLabel = new JLabel("Ngày: ");
        dateLabel.setBounds(20, 30, 300, 25);
        infoPanel.add(dateLabel);

        cityLabel = new JLabel("Thành phố: ");
        cityLabel.setBounds(350, 30, 200, 25);
        infoPanel.add(cityLabel);

        countryLabel = new JLabel("Quốc gia: ");
        countryLabel.setBounds(600, 30, 150, 25);
        infoPanel.add(countryLabel);

        weatherLabel = new JLabel("Thời tiết: ");
        weatherLabel.setBounds(20, 70, 300, 25);
        infoPanel.add(weatherLabel);

        tempLabel = new JLabel("Nhiệt độ: ");
        tempLabel.setBounds(20, 110, 300, 25);
        infoPanel.add(tempLabel);

        pressureLabel = new JLabel("Áp suất: ");
        pressureLabel.setBounds(20, 150, 300, 25);
        infoPanel.add(pressureLabel);

        cloudLabel = new JLabel("Mây: ");
        cloudLabel.setBounds(400, 70, 200, 25);
        infoPanel.add(cloudLabel);

        windLabel = new JLabel("Gió: ");
        windLabel.setBounds(400, 110, 200, 25);
        infoPanel.add(windLabel);

        humidityLabel = new JLabel("Độ ẩm: ");
        humidityLabel.setBounds(400, 150, 200, 25);
        infoPanel.add(humidityLabel);

        // Các nút điều hướng
        prevButton = new JButton("⟨⟨ Trước");
        prevButton.setBounds(400, 300, 120, 40);
        prevButton.setBackground(new Color(211, 211, 211));
        add(prevButton);

        nextButton = new JButton("Tiếp ⟩⟩");
        nextButton.setBounds(560, 300, 120, 40);
        nextButton.setBackground(new Color(211, 211, 211));
        add(nextButton);

        // Thêm sự kiện cho nút Tìm
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCity = (String) comboBox.getSelectedItem();
                updateWeather(selectedCity);
            }
        });
    }

private void updateWeather(String city) {
    try {
        String apiKey = "8e1a8ecbf03d0587c703e8d2e0cf63bd";
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8.toString());
        String urlString = "http://api.openweathermap.org/data/2.5/weather?q=" + encodedCity + "&appid=" + apiKey + "&units=metric";
        
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String response = in.readLine();
        in.close();

        JSONObject json = new JSONObject(response);
        String date = new java.util.Date().toString();
        String weather = json.getJSONArray("weather").getJSONObject(0).getString("description");
        double temp = json.getJSONObject("main").getDouble("temp");
        int pressure = json.getJSONObject("main").getInt("pressure");
        int humidity = json.getJSONObject("main").getInt("humidity");
        double windSpeed = json.getJSONObject("wind").getDouble("speed");
        int cloudiness = json.getJSONObject("clouds").getInt("all");
        String country = json.getJSONObject("sys").getString("country");

        dateLabel.setText("Ngày: " + date);
        cityLabel.setText("Thành phố: " + city);
        countryLabel.setText("Quốc gia: " + country);
        weatherLabel.setText("Thời tiết: " + weather);
        tempLabel.setText("Nhiệt độ: " + temp + "°C");
        pressureLabel.setText("Áp suất: " + pressure + " hPa");
        cloudLabel.setText("Mây: " + cloudiness + "%");
        windLabel.setText("Gió: " + windSpeed + " m/s");
        humidityLabel.setText("Độ ẩm: " + humidity + "%");

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi lấy dữ liệu thời tiết!");
    }
}

}