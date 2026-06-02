/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DAO;

import com.Model.Car;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {

    private String jdbcURL =
            "jdbc:mysql://localhost:3306/carshop";

    private String jdbcUsername = "root";
    private String jdbcPassword = "admin";

    private static final String INSERT_SQL =
            "INSERT INTO CarPricelist(Brand,Model,Cyclinder,Price) VALUES(?,?,?,?)";

    private static final String SELECT_BY_ID =
            "SELECT * FROM CarPricelist WHERE Car_id=?";

    private static final String SELECT_ALL =
            "SELECT * FROM CarPricelist";

    private static final String DELETE_SQL =
            "DELETE FROM CarPricelist WHERE Car_id=?";

    private static final String UPDATE_SQL =
            "UPDATE CarPricelist SET Brand=?, Model=?, Cyclinder=?, Price=? WHERE Car_id=?";

    protected Connection getConnection() {

        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    jdbcURL,
                    jdbcUsername,
                    jdbcPassword);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }

    public void insertCar(Car car) throws SQLException {

        try (Connection connection = getConnection();
             PreparedStatement ps =
             connection.prepareStatement(INSERT_SQL)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getCyclinder());
            ps.setDouble(4, car.getPrice());

            ps.executeUpdate();
        }
    }

    public Car selectCar(int id) {

        Car car = null;

        try (Connection connection = getConnection();
             PreparedStatement ps =
             connection.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                int cyclinder = rs.getInt("Cyclinder");
                double price = rs.getDouble("Price");

                car = new Car(id, brand, model,
                        cyclinder, price);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return car;
    }

    public List<Car> selectAllCars() {

        List<Car> cars = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement ps =
             connection.prepareStatement(SELECT_ALL)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("Car_id");

                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                int cyclinder = rs.getInt("Cyclinder");
                double price = rs.getDouble("Price");

                cars.add(new Car(id, brand,
                        model, cyclinder, price));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cars;
    }

    public boolean updateCar(Car car)
            throws SQLException {

        boolean rowUpdated;

        try (Connection connection = getConnection();
             PreparedStatement ps =
             connection.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getCyclinder());
            ps.setDouble(4, car.getPrice());
            ps.setInt(5, car.getCar_id());

            rowUpdated = ps.executeUpdate() > 0;
        }

        return rowUpdated;
    }

    public boolean deleteCar(int id)
            throws SQLException {

        boolean rowDeleted;

        try (Connection connection = getConnection();
             PreparedStatement ps =
             connection.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);

            rowDeleted = ps.executeUpdate() > 0;
        }

        return rowDeleted;
    }
}
