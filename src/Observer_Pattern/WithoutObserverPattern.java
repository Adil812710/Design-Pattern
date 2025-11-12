package Observer_Pattern;


class DisplayDevice{
    public void showTemperature(float temperature){
        System.out.println("Temperature changed to " + temperature);
    }
}

class WeatherStation1{
    private float temperature;
    private DisplayDevice display;
    public WeatherStation1( DisplayDevice display){
        this.display = display;
    }
    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyDevice();
    }

    public void notifyDevice(){
        display.showTemperature(temperature);
    }
}

public class WithoutObserverPattern {
    static void main(String[] args) {
        DisplayDevice display = new DisplayDevice();
        WeatherStation1 weather = new WeatherStation1(display);
        weather.setTemperature(25);
        weather.notifyDevice();

    }

}
