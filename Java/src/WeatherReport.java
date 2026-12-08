public class WeatherReport {

    public static void main() {

        TemperatureProvider ObjTempProvider=  new TemperatureProvider();

        int stroe=ObjTempProvider.getTemperature();

        System.out.println(stroe);
    }

}

class TemperatureProvider {

    public int getTemperature() {
        return 35;
    }
}
