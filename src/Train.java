public class Train {
    private int trainId;
    private String name;
    private String source;
    private String destination;
    private int seatsAvailable;

    public Train(int trainId, String name, String source, String destination, int seatsAvailable) {
        this.trainId = trainId;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.seatsAvailable = seatsAvailable;
    }

    public int getTrainId() { return trainId; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeatsAvailable() { return seatsAvailable; }

    public void bookSeats(int seats) { this.seatsAvailable -= seats; }
    public void cancelSeats(int seats) { this.seatsAvailable += seats; }

    @Override
    public String toString() {
        return "Train{" +
                "trainId=" + trainId +
                ", name='" + name + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", seatsAvailable=" + seatsAvailable +
                '}';
    }
}
