public class SmartThermostat extends SmartDevice implements Adjustable {

    private int temperature;

    public SmartThermostat(String deviceName) {
        super(deviceName);
        temperature = 70;
    }

    @Override
    public void setLevel(int level) {
        if (level >= 60 && level <= 80) {
            temperature = level;
        }
    }

    @Override
    public void turnOn() {
        System.out.println("HVAC System Starting...");

        if (!isOn) {
            isOn = true;
            activeDevicesCount++;
        }
    }

    @Override
    public void turnOff() {
        if (isOn) {
            isOn = false;
            activeDevicesCount--;
        }
    }

    @Override
    public void performSelfDiagnostic() {
        System.out.println("Checking thermostat system...");
    }
}
