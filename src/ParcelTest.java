import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParcelTest {

    @Test
    void StandardParcelPriceCalculate() {
        StandardParcel parcel = new StandardParcel("Посылка с одеждой", 5,
                "Топоркова 13", 7);
        assertEquals(10, parcel.calculateDeliveryCost(), "Разные цены");
    }

    @Test
    void FragileParcelPriceCalculate() {
        FragileParcel parcel = new FragileParcel("Посылка со стеклянной фигуркой", 4,
                "Топоркова 24", 15);
        assertEquals(16, parcel.calculateDeliveryCost(), "Разные цены");
    }

    @Test
    void PerishableParcelPriceCalculate() {
        PerishableParcel parcel = new PerishableParcel("Бабушкины пирожки", 2,
                "Топоркова 40", 19, 3);
        assertEquals(6, parcel.calculateDeliveryCost(), "Разные цены");
    }

    @Test
    void IsExpiredFalseBeforeExpiry() {
        PerishableParcel parcel = new PerishableParcel("Пирожки", 2, "Топоркова 40", 19, 3);
        assertFalse(parcel.isExpired(21), "На 21-й день не должна быть просрочена");
    }

    @Test
    void IsExpiredFalseOnBoundary() {
        PerishableParcel parcel = new PerishableParcel("Пирожки", 2, "Топоркова 40", 19, 3);
        assertFalse(parcel.isExpired(22), "Граница: на 22-й день (19+3) ещё не просрочена");
    }

    @Test
    void IsExpiredTrueAfterExpiry() {
        PerishableParcel parcel = new PerishableParcel("Пирожки", 2, "Топоркова 40", 19, 3);
        assertTrue(parcel.isExpired(23), "На 23-й день должна быть просрочена");
    }
}