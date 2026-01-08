public abstract class Parcel {

    private final String description;
    private final int weight;
    private final String deliveryAddress;
    private final int sendDay;
    private final int price;

    Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.price = ParcelList.getEnumOfParcel(this.getClass()).getPrice();
    }

    public void packageItem() {
        System.out.println("Посылка <" + getDescription() + "> упакована.");
    }

    public void deliver() {
        System.out.println("Посылка <" + getDescription() + "> доставлена по адресу " + getDeliveryAddress() + ".");
    }

    public int calculateDeliveryCost() {
        return getWeight() * getPrice();
    }

    @Override
    public String toString() {
        return "Это <" + ParcelList.getEnumOfParcel(this.getClass()).getDescription() + ">."
                + " Описание: <" + getDescription() + ">."
                + " Посылка весит " + getWeight() + " единиц. Цена за единицу веса " + getPrice() + "."
                + " Адрес доставки: <" + getDeliveryAddress() + ">."
                + " Посылка была отправлена " + getSendDay() + "-го.";
    }

    public String getDescription() {
        return description;
    }

    public int getWeight() {
        return weight;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }

    public int getPrice() {
        return price;
    }
}