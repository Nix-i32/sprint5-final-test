public class PerishableParcel extends Parcel {
    private final int timeToLive;

    PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired(int currentDay) {
        return getTimeToLive() + getSendDay() < currentDay;
    }

    public int getTimeToLive() {
        return timeToLive;
    }

    @Override
    public String toString() {
        return super.toString() + "Срок годность посылки " + this.timeToLive + " суток.";
    }
}