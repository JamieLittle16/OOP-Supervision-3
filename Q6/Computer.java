public class Computer {
  private final String HDD; // Required
  private final String RAM; // Required
  private final boolean bluetooth; // Optional
  private final boolean wifi; // Optional

  private Computer(Builder builder) {
    this.HDD = builder.HDD;
    this.RAM = builder.RAM;
    this.bluetooth = builder.bluetooth;
    this.wifi = builder.wifi;
  }

  // Getters only (No Setters)
  public String getHDD() {
    return HDD;
  }

  public String getRAM() {
    return RAM;
  }

  public boolean getBluetooth() {
    return bluetooth;
  }

  public boolean getWifi() {
    return wifi;
  }

  // Static Inner Class: The Builder
  public static class Builder {
    // Same fields as the outer class
    private String HDD;
    private String RAM;
    private boolean bluetooth = false; // Default value
    private boolean wifi = false; // Default value

    public Builder(String HDD, String RAM) {
      this.HDD = HDD;
      this.RAM = RAM;
    }

    public Builder setBluetooth(boolean bluetooth) {
      this.bluetooth = bluetooth;
      return this; // Returning 'this' enables chaining
    }

    public Builder setWifi(boolean wifi) {
      this.wifi = wifi;
      return this; // Returning 'this' enables chaining
    }

    public Computer build() {
      return new Computer(this);
    }
  }
}
