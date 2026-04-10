public class EcoRules {

    public static class PlantRules {
        public double baseGrowth = 0.0001;
        public double waterBoost = 0.01;
        public double plantBoost = 0.005;
        public double forestBoost = 0.0005;
    }

    public static class ForestRules {
        public double baseGrowth = 5.0E-8;
        public double plantBoost = 0.00001;
        public double forestBoost = 0.005;
        public double waterBoost = 0.002;
    }

    public static class FireRules {
        public double ignitionChance = 3.0E-8;
        public double fireBoost = 0.008;
        public double MaxAge = 10;
    }

    public final PlantRules plant = new PlantRules();
    public final ForestRules forest = new ForestRules();
    public final FireRules fire = new FireRules();
}