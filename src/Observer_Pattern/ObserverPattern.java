package Observer_Pattern;

import java.util.ArrayList;
import java.util.List;

//Observer interface
interface Observer{
     void update(float temperature);
}

// Subject Interface
interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

// WeatherStation concrete class for the Subject

class WeatherStation implements Subject {
    private float temperature;
    private List<Observer> observersList;
    WeatherStation(){
        observersList = new ArrayList<>();
    }
    @Override
    public void registerObserver(Observer observer) {
        observersList.add(observer);
    }

    @Override
    public void removeObserver(Observer o) {
        observersList.remove(o);
    }
    @Override
    public void notifyObservers() {
        for (Observer observer : observersList) {
            observer.update(temperature); // runtime polymorphism
        }

    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

}

class DisplayOnDevice implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("Display On Device" + temperature);

    }
}
class MobileDevice implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("Mobile Device " + temperature);
    }

}



public class ObserverPattern {
    static void main() {
        // created a publisher
        WeatherStation weather = new WeatherStation();

        //create subscribers
        DisplayOnDevice display = new DisplayOnDevice();
        MobileDevice mobile = new MobileDevice();

        //attach devices
        weather.registerObserver(display);
        weather.registerObserver(mobile);

        //Set temp
        weather.setTemperature(25);

        // notify them all





    }
}
