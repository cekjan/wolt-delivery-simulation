package observer;

public interface Observer {

    void update(String status);
    void subscribe(Subject subject);
    void unsubscribe(Subject subject);

}
