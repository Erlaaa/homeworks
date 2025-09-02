import java.util.*;

public class Main {
    public static void main(String[] args) {

        Address kazan = new Address("Россия", "Казань");
        Address moscow = new Address("Россия", "Москва");
        Address berlin = new Address("Германия", "Берлин");
        Address tokyo = new Address("Япония", "Токио");
        Address paris = new Address("Франция", "Париж");


        Map<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(kazan, 200);
        costPerAddress.put(moscow, 180);
        costPerAddress.put(berlin, 500);
        costPerAddress.put(tokyo, 800);
        costPerAddress.put(paris, 600);

        Scanner scanner = new Scanner(System.in);
        double totalCost = 0.0;
        Set<String> uniqueCountries = new HashSet<>(); // для уникальных стран

        while (true) {
            System.out.println("Заполнение нового заказа.");
            System.out.print("Введите страну: ");
            String country = scanner.nextLine().trim();
            if (country.equals("end")) break;

            System.out.print("Введите город: ");
            String city = scanner.nextLine().trim();
            if (city.equals("end")) break;

            System.out.print("Введите вес (кг): ");
            double weight;
            try {
                weight = Double.parseDouble(scanner.nextLine().trim());
                if (weight <= 0) {
                    System.out.println("Вес должен быть положительным числом.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат веса.");
                continue;
            }

            Address address = new Address(country, city);
            if (costPerAddress.containsKey(address)) {
                int costPerKg = costPerAddress.get(address);
                double deliveryCost = costPerKg * weight;
                totalCost += deliveryCost;
                uniqueCountries.add(country); // добавляем страну
                System.out.printf("Стоимость доставки составит: %.0f руб.%n", deliveryCost);
            } else {
                System.out.println("Доставки по этому адресу нет");
            }

            System.out.printf("Общая стоимость всех доставок: %.0f руб.%n", totalCost);
            System.out.printf("Количество уникальных стран: %d%n", uniqueCountries.size());
            System.out.println();
        }

        System.out.println("До свидания!");
    }
}


class Address {
    private final String country;
    private final String city;

    public Address(String country, String city) {
        this.country = country;
        this.city = city;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(country, address.country) &&
                Objects.equals(city, address.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, city);
    }


    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }
}