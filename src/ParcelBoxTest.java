import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ParcelBoxTest {
    ParcelBox<Parcel> box;
    StandardParcel parcelInRangeOfWeight;
    StandardParcel parcelOutOfRange;
    StandardParcel parcelOnRangeEdge;
    StandardParcel parcelInRangeOfWeightInHalf;
    FragileParcel fragileParcel;

    @BeforeEach
     void createBoxAndParcels() {
        box = new ParcelBox<>(90);

        parcelInRangeOfWeight = new StandardParcel("Маленькая посылка с одеждой", 5,
                "Топоркова 13", 7);
        parcelInRangeOfWeightInHalf = new StandardParcel("Маленькая посылка с одеждой", 50,
                "Топоркова 13", 7);
        parcelOutOfRange = new StandardParcel("Огромная посылка с одеждой", 999,
                "Топоркова 13", 7);
        parcelOnRangeEdge = new StandardParcel("Большая посылка с одеждой", 90,
                "Топоркова 13", 7);
        fragileParcel = new FragileParcel("Посылка со стелком", 45,
                "Топоркова 13", 7);
    }

    @Test
    void addInBox_ParcelWithWeightOverMax() {
        assertThrows(BoxOverload.class, () -> box.addParcel(parcelOutOfRange),
                "Должно выбросить BoxOverload при перегрузе");

        assertTrue(box.isBoxEmpty(), "Коробка должна остаться пустой");
        assertEquals(0, box.getCurrentWeight(), "Вес коробки должен остаться 0");
    }

    @Test
    void addInBox_ParcelWithWeighInRange() {
        box.addParcel(parcelInRangeOfWeight);

        assertFalse(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(1, box.getParcelInBox().size(), "Должна быть 1 посылка в коробке");
        assertEquals(5, box.getCurrentWeight(), "Текущий вес должен увеличиться на вес посылки");
        assertSame(parcelInRangeOfWeight, box.getParcelInBox().get(0), "В коробке должна лежать" +
                " именно эта посылка");
    }

    @Test
    void addInBox_ParcelWithWeighOnRangeEdge() {
        box.addParcel(parcelOnRangeEdge);

        assertFalse(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(1, box.getParcelInBox().size(), "Должна быть 1 посылка в коробке");
        assertEquals(90, box.getCurrentWeight(), "Текущий вес должен увеличиться на вес посылки");
        assertSame(parcelOnRangeEdge, box.getParcelInBox().get(0), "В коробке должна лежать" +
                " именно эта посылка");
    }

    @Test
    void addInBox_ParcelWithWeighInRange_AndThen_AddParcelWithWeightOverMax() {
        box.addParcel(parcelInRangeOfWeight);
        assertThrows(BoxOverload.class, () -> box.addParcel(parcelOutOfRange),
                "Должно выбросить BoxOverload при перегрузе");


        assertFalse(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(1, box.getParcelInBox().size(), "Должна быть только одна посылка," +
                " которую добавили первой");
        assertEquals(5, box.getCurrentWeight(), "Текущий вес должен увеличиться" +
                " на вес первой посылки");
        assertSame(parcelInRangeOfWeight, box.getParcelInBox().get(0), "В коробке должна лежать" +
                " только первая посылка");
    }

    @Test
    void addInBox_ParcelWithWeighInRange_AndThen_sendAllBox() {
        box.addParcel(parcelInRangeOfWeight);
        box.addParcel(parcelInRangeOfWeightInHalf);
        box.getAllParcels();

        assertTrue(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(0, box.getCurrentWeight(), "Текущий вес должен должен равняться 0");
    }

    @Test
    void addInBox_Parcel_AndThen_addInBox_ParcelWithDifferentType() {
        box.addParcel(parcelInRangeOfWeight);
        box.addParcel(fragileParcel);

        assertFalse(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(1, box.getParcelInBox().size(), "Должна быть только одна посылка," +
                " которую добавили первой");
        assertEquals(5, box.getCurrentWeight(), "Текущий вес должен увеличиться" +
                " на вес первой посылки");
        assertSame(parcelInRangeOfWeight, box.getParcelInBox().get(0), "В коробке должна лежать" +
                " только первая посылка");
        assertEquals(ParcelList.getEnumOfParcel(parcelInRangeOfWeight.getClass()), box.getType(), "Тип коробки" +
                " и первой посылки должны совпадать");
    }


    @Test
    void addInBox_Parcel_Then_sendAllBox_AndThen_UseBoxForNewTypeParcel() {
        box.addParcel(parcelInRangeOfWeight);
        box.getAllParcels();
        box.addParcel(fragileParcel);

        assertFalse(box.isBoxEmpty(), "Коробка должна быть пустой после отправки");
        assertEquals(1, box.getParcelInBox().size(), "Должна быть только одна посылка," +
                " которую добавили второй");
        assertEquals(45, box.getCurrentWeight(), "Текущий вес должен увеличиться" +
                " на вес второй посылки");
        assertSame(fragileParcel, box.getParcelInBox().get(0), "В коробке должна лежать" +
                " только вторая посылка");
        assertEquals(ParcelList.getEnumOfParcel(fragileParcel.getClass()), box.getType(), "Тип коробки" +
                " и второй посылки должны совпадать");
    }
}