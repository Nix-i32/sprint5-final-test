public enum ParcelList {
    STANDARD_PARCEL(2, StandardParcel.class, "Стандартная посылка"),
    PERISHABLE_PARCEL(3, PerishableParcel.class, "Скоропортящаяся посылка"),
    FRAGILE_PARCEL(4, FragileParcel.class, "Хрупкая посылка");

    private final int price;
    private final Class<? extends Parcel> parcelClass;
    private final String description;

    ParcelList(int price, Class<? extends Parcel> parcelClass, String description) {
        this.price = price;
        this.parcelClass = parcelClass;
        this.description = description;
    }

    public static ParcelList getEnumOfParcel(Class<? extends Parcel> parcelClass) {
        for (ParcelList type : values()) {
            if (type.getParcelClass().equals(parcelClass)) return type;
        }
        return STANDARD_PARCEL;
    }

    public Class<? extends Parcel> getParcelClass() {
        return parcelClass;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }
}