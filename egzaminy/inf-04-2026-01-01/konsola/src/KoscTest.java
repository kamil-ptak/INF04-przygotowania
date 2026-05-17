import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class KoscTest {
    @Test
    void czyJestWZakresie(){
        Kosc kosc = new Kosc();
        kosc.czyDostepna = true;

        kosc.rzutKoscia();

        assertTrue(kosc.liczbaOczek >= 1, "Wylosowana wartość jest mniejsza niż 1");
        assertTrue(kosc.liczbaOczek <= 6, "Wylosowana wartość jest większa niż 6");
    }

    @Test
    void czyZmieniaWartosciKiedyNiedostepna(){
        Kosc kosc = new Kosc();
        kosc.liczbaOczek = 4;
        kosc.czyDostepna = false;

        kosc.rzutKoscia();

        assertEquals(4, kosc.liczbaOczek, "Wartość kości uległa zmianie mimo braku dostępności");
    }
}