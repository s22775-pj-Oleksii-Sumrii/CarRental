package com.example.CarRental;

public class Car {
    private String marka;
    private String model;
    private String vin;
    private Type type;

    public Car(String marka, String model, String vin, Type type) {
        this.marka = marka;
        this.model = model;
        this.vin = vin;
        this.type = type;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Car{" +
                "marka='" + marka + '\'' +
                ", model='" + model + '\'' +
                ", vin='" + vin + '\'' +
                ", type=" + type +
                '}';
    }
}
