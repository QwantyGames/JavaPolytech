
public class FerryTerminal {

    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Фиксация оплаты
    public static void registerPayment(double amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Сумма оплаты не может быть отрицательной");
        }

        totalOrdersCount++;
        totalRevenue += amount;
    }

    // Геттеры статистики
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Вывод статистики
    public static void printGlobalStats() {

        System.out.println("\n========== СТАТИСТИКА ПАРОМНОГО ТЕРМИНАЛА ==========");
        System.out.println("Количество оплаченных билетов: "
                + getTotalOrdersCount());

        System.out.printf("Общая выручка: %.2f руб.%n",
                getTotalRevenue());

        System.out.println("===================================================");
    }

    public static void main(String[] args) {

        // Создаем дополнительную услугу
        CarPlace carPlace = new CarPlace(
                "Место для автомобиля", 2000.0);

        // Создаем три билета разными конструкторами
        FerryTicket ticket1 = new FerryTicket(
                "Александр",  2000.0);

        FerryTicket ticket2 = new FerryTicket(
                "Иван", 4000.0, "С мотоциклом");

        FerryTicket ticket3 = new FerryTicket(
                "Дмитрий", 5000.0, "С легковым авто");

        System.out.println("========== БИЛЕТЫ НА ПАРОМ ==========\n");

        // Билет №1: пешеход
        double price1 = ticket1.calculateFinalPrice();

        System.out.println("Пассажир: " + ticket1.getPassengerName());
        System.out.println("Тип билета: " + ticket1.getTicketType());
        System.out.printf("Стоимость: %.2f руб.%n\n", price1);

        registerPayment(price1);

        // Билет №2: мотоцикл
        double price2 = ticket2.addVehicle(carPlace);

        System.out.println("Пассажир: " + ticket2.getPassengerName());
        System.out.println("Тип билета: " + ticket2.getTicketType());
        System.out.printf("Стоимость с транспортом: %.2f руб.%n\n",
                price2);

        registerPayment(price2);

        // Билет №3: автомобиль длиной 6 метров
        double price3 = ticket3.addVehicle(carPlace, 6.0);

        System.out.println("Пассажир: " + ticket3.getPassengerName());
        System.out.println("Тип билета: " + ticket3.getTicketType());
        System.out.println("Длина автомобиля: 6 метров");
        System.out.printf("Стоимость с транспортом: %.2f руб.%n\n",
                price3);

        registerPayment(price3);

        // Демонстрация второго способа расчета
        System.out.println("========== ДОПОЛНИТЕЛЬНЫЙ РАСЧЕТ ==========");

        double additionalPrice =
                ticket3.calculateFinalPrice(carPlace);

        System.out.printf("Цена через calculateFinalPrice(CarPlace): %.2f руб.%n",
                additionalPrice);

        // Итоговая статистика
        printGlobalStats();
    }
}
