import org.example.Slowa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SlowaTest {

    @Test
    public void testPierwszaPolowa() {
        Slowa s = new Slowa();
        String tekst = "vJrwpWtwJgWrhcsFMMfFFhFp";
        Assertions.assertEquals("vJrwpWtwJgWr", s.pierwszaPolowa(tekst));
    }

    @Test
    public void testDrugaPolowa() {
        Slowa s = new Slowa();
        String tekst = "vJrwpWtwJgWrhcsFMMfFFhFp";
        Assertions.assertEquals("hcsFMMfFFhFp", s.drugaPolowa(tekst));
    }

    @Test
    public void testZleSpakowanyZnak() {
        Slowa s = new Slowa();
        String tekst = "vJrwpWtwJgWrhcsFMMfFFhFp";
        Assertions.assertEquals('p', s.zleSpakowanyZnak(tekst));
    }

    @Test
    public void testSumaPriorytetow() {
        Slowa s = new Slowa();
        List<String> linie = List.of(
                "vJrwpWtwJgWrhcsFMMfFFhFp",
                "jqHRNqRjqzjGDLGLrsFMfFZSrLrFZsSL",
                "PmmdzqPrVvPwwTWBwg",
                "wMqvLMZHhHMvwLHjbvcjnnSBnvTQFn",
                "ttgJtRGJQctTZtZT",
                "CrZsJsPPZsGzwwsLwLmpwMDw"
        );
        Assertions.assertEquals(157, s.sumaPriorytetow(linie));
    }
}
