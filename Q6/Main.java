class Main {
  public static void main(String[] args) {
    Computer c = new Computer.Builder("500GB", "16GB") // Required args
        .setBluetooth(true) // Optional arg
        .setWifi(true) // Optional arg
        .build(); // finalise
  }
}
