package baitap4;

import org.json.JSONObject;

public class SensorData {
    private int id;
    private int packetNo;
    private double temperature;
    private double humidity;
    private int tds;
    private double pH;

    public SensorData(int id, int packetNo) {
        this.id = id;
        this.packetNo = packetNo;
        this.temperature = 20 + Math.random() * 10;
        this.humidity = 40 + Math.random() * 20;   
        this.tds = 800 + (int)(Math.random() * 400); 
        this.pH = 4.5 + Math.random() * 2;         
    }

    public String toJsonString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("packet_no", packetNo);
        json.put("temperature", temperature);
        json.put("humidity", humidity);
        json.put("tds", tds);
        json.put("pH", pH);
        return json.toString();
    }
}