public class SmartLight extends SmartDevice implements Adjustable {

    private int brightness;

    public SmartLight(String deviceName) {
        super(deviceName);
        brightness = 0;
    }

    @Override
    public void turnOn() {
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
    public void setLevel(int level) {
        if (!isOn) {
            System.out.println("Cannot adjust: Device is OFF.");
            return;
        }

        brightness = level;
    }

    @Override
    public void performSelfDiagnostic() {
        System.out.println("Checking LED health...");
    }
}
