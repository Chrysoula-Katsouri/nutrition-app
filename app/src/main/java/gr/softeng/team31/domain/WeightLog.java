package gr.softeng.team31.domain;

public class WeightLog {

        private final String date;
        private final double weight; // σε kg

        public WeightLog(String date, double weight) {
            this.date = date;
            this.weight = weight;
        }

        // Getters
        public double getWeight() { return weight; }
        public String getDate() { return date; }
    }

