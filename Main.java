import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Radar radar = new Radar();

        Observation car1 = new Observation(
                "ABC1234",
                LocalDate.now(),
                CarType.PRIVATE,
                94,
                false
        );

        Observation car2 = new Observation(
                "XYZ8888",
                LocalDate.now(),
                CarType.TRUCK,
                55,
                true
        );

        Observation car3 = new Observation(
                "MMM7777",
                LocalDate.now(),
                CarType.TRUCK,
                70,
                true
        );

        radar.observe(car1);
        radar.observe(car2);
        radar.observe(car3);

        radar.getAllPossibleFines();

        System.out.println();

        radar.getAllViolatedRulesCount();
    }
}