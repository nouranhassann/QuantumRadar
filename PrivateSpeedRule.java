public class PrivateSpeedRule implements Rule {

    @Override
    public Violation check(Observation observation) {

        if (observation.getCarType() != CarType.PRIVATE) {
            return null;
        }

        if (observation.getSpeed() > 80) {

            return new Violation(
                    "speed of " + observation.getSpeed()
                            + " exceeded max allowed 80",
                    300
            );
        }

        return null;
    }

    @Override
    public String getRuleName() {
        return "Private Speed Rule";
    }
}