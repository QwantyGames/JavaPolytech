
public class FerryTicket {

    private static final double LONG_CAR_LENGTH = 5.0;
    private static final double LONG_CAR_MULTIPLIER = 1.5;

    private final String passengerName;
    private double basePrice;
    private String ticketType;
    private CarPlace appliedOption = null;

    // Основной конструктор
    public FerryTicket(String passengerName, double basePrice,
                       String ticketType) {

        if (passengerName == null || passengerName.isBlank()) {
            throw new IllegalArgumentException("Введите имя пассажира");
        }

        if (basePrice < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }

        this.passengerName = passengerName;
        this.basePrice = basePrice;
        setTicketType(ticketType);
    }

    // Дополнительный конструктор
    public FerryTicket(String passengerName, double basePrice) {
        this(passengerName, basePrice, "Пешеход");
    }

    // Расчет базовой стоимости с учетом тарифа
    public double calculateFinalPrice() {

        double coefficient = switch (ticketType) {
            case "Пешеход" -> 1.0;
            case "С мотоциклом" -> 2.0;
            case "С легковым авто" -> 3.5;
            default -> throw new IllegalArgumentException(
                    "Неизвестный тип билета");
        };

        return basePrice * coefficient;
    }

    // Перегрузка №1: добавление места для автомобиля
    public double calculateFinalPrice(CarPlace option) {
        this.appliedOption = option;

        if (option == null) {
            return calculateFinalPrice();
        }

        return calculateFinalPrice() + option.getPrice();
    }

    // Перегрузка №2: добавление транспортного средства
    public double addVehicle(CarPlace c) {
        return calculateFinalPrice(c);
    }

    // Перегрузка №3: добавление автомобиля с учетом длины
    public double addVehicle(CarPlace c, double length) {

        if (c == null) {
            throw new IllegalArgumentException("Место для автомобиля не задано");
        }

        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Длина автомобиля должна быть положительной");
        }

        this.appliedOption = c;

        double vehiclePrice = c.getPrice();

        if (length > LONG_CAR_LENGTH) {
            vehiclePrice *= LONG_CAR_MULTIPLIER;
        }

        return calculateFinalPrice() + vehiclePrice;
    }

    // Геттеры
    public String getPassengerName() {
        return passengerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTicketType() {
        return ticketType;
    }

    public CarPlace getAppliedOption() {
        return appliedOption;
    }

    // Сеттеры
    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.basePrice = basePrice;
    }

    public void setTicketType(String ticketType) {
        if (ticketType == null) {
            throw new IllegalArgumentException("Тип билета не задан");
        }

        switch (ticketType) {
            case "Пешеход", "С мотоциклом", "С легковым авто" ->
                    this.ticketType = ticketType;
            default -> throw new IllegalArgumentException(
                    "Неверный тип билета: " + ticketType);
        }
    }
}
