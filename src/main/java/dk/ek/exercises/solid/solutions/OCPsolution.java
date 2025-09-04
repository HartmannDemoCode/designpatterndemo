package dk.ek.exercises.solid.solutions;

import java.util.HashMap;
import java.util.Map;

public class OCPsolution {

    public class OCP {
        public static void main(String[] args) {
            DiscountCalculator calculator = new DiscountCalculator();

            // Register discount policies
            calculator.addPolicy("student", new StudentDiscount());
            calculator.addPolicy("senior", new SeniorDiscount());
            calculator.addPolicy("regular", new NoDiscount());

            // Usage
            double studentPrice = calculator.calculate("student", 100);
            double seniorPrice = calculator.calculate("senior", 100);
            double regularPrice = calculator.calculate("regular", 100);

            System.out.println("Student Price: " + studentPrice);
            System.out.println("Senior Price: " + seniorPrice);
            System.out.println("Regular Price: " + regularPrice);
        }
    }

    // Abstraction
    private static interface DiscountPolicy {
        double applyDiscount(double price);
    }

    // Concrete implementations
    private static class StudentDiscount implements DiscountPolicy {
        public double applyDiscount(double price) {
            return price * 0.9;
        }
    }

    private static class SeniorDiscount implements DiscountPolicy {
        public double applyDiscount(double price) {
            return price * 0.8;
        }
    }

    private static class NoDiscount implements DiscountPolicy {
        public double applyDiscount(double price) {
            return price;
        }
    }

    // Calculator delegates to policies
    private static class DiscountCalculator {
        private final Map<String, DiscountPolicy> policies = new HashMap<>();

        public void addPolicy(String type, DiscountPolicy policy) {
            policies.put(type, policy);
        }

        public double calculate(String type, double price) {
            DiscountPolicy policy = policies.get(type);
            if (policy == null) {
                throw new IllegalArgumentException("Unknown discount type: " + type);
            }
            return policy.applyDiscount(price);
        }
    }

}
