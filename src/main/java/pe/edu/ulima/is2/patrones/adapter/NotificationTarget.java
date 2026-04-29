package pe.edu.ulima.is2.patrones.adapter;

public interface NotificationTarget {
    void send(String recipient, String content);
}