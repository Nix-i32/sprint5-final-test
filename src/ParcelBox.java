import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private int currentWeight;
    private final List<T> parcelInBox;
    private ParcelList type = null;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
        this.currentWeight = 0;
        this.parcelInBox = new ArrayList<>();
    }

    //Добавил также, что коробку можно использовать для других посылок, если коробку полностью опусташили
    public void addParcel(T parcel) {
        if (parcel.getWeight() + this.currentWeight > this.maxWeight) {
            String msg = "Если добавить посылку <" + parcel.getDescription()
                    + ">, то коробка будет перегружена. Выберите другую коробку или освободите место в этой";
            throw new BoxOverload(msg);
        }

        ParcelList parcelType = ParcelList.getEnumOfParcel(parcel.getClass());
        if (this.parcelInBox.isEmpty()) {
            this.type = parcelType;
        } else if (this.type != parcelType) {
            return;
        }

        this.parcelInBox.add(parcel);
        this.currentWeight += parcel.getWeight();
        parcel.packageItem();
    }

    //Вначале думал, что метод должен опустошать коробку, только потом понял, что он должен давать описание.
    //Сохранил функционал опустошения, добавил функционал просмотра коробки переопредели toString
    public List<T> getAllParcels() {
        if (this.parcelInBox.isEmpty()) {
            System.out.println("В коробке нет посылок");
            return Collections.emptyList();
        }

        List<T> unloadedBox = new ArrayList<>(this.parcelInBox);

        for (T parcel : this.parcelInBox) {
            parcel.deliver();
        }

        System.out.println("Вы выгрузили всю коробку");
        this.currentWeight = 0;
        this.parcelInBox.clear();
        this.type = null;
        return unloadedBox;
    }

    public void boxPrice() {
        if (this.parcelInBox.isEmpty()) {
            System.out.println("Коробка пуста");
            return;
        }

        int parcelsPrice = 0;
        for (Parcel parcel : this.parcelInBox) {
            System.out.println("Стоимость <" + parcel.getDescription() + "> равна " + parcel.calculateDeliveryCost());
            parcelsPrice += parcel.calculateDeliveryCost();
        }
        System.out.println("Стоимость всей коробки: " + parcelsPrice);
    }

    @Override
    public String toString() {
        if (this.parcelInBox.isEmpty()) return "Это пустая коробка. Она может хранить до "
                + getMaxWeight() + " единиц веса.";
        String boxDescription = "Описание посылок из коробки:\n";
        int boxCount = 1;
        for (T parcel : parcelInBox) {
            boxDescription += boxCount + ". " + parcel.getDescription();
            boxCount++;
            if ((boxCount - 1) < this.parcelInBox.size())  boxDescription += "\n";
        }
        return boxDescription;
    }


    public boolean isBoxEmpty() {
        return this.parcelInBox.isEmpty();
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public ParcelList getType() {
        return type;
    }

    public List<T> getParcelInBox() {
        return parcelInBox;
    }
}