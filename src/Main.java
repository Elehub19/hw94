//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void yearLeap(int year) {
        if (year < 1584) {
            System.out.println("Год должен быть больше 1584" + "\n");
            return;
        }
        if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.println(year + " год является високосным" + "\n");
        } else {
            System.out.println(year + " год не является високосным" + "\n");
        }
    }

    public static void main(String[] args) {

        System.out.println("Задача 1" + "\n");

        int year = 2021;
        yearLeap(year);


    }
}


public class Main {

    public static void versionDevice(int clientOS1, int clientDeviceYear){
        if (clientOS1 == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке" + "\n");
        } else if (clientOS1 == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите обычную версию приложения для iOS по ссылке" + "\n");
        } else if (clientOS1 == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке" + "\n");
        } else if (clientOS1 == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите обычную версию приложения для Android по ссылке" + "\n");
        } else {
            System.out.println("Нет ответа" + "\n");
        }
    }
    public static void main(String[] args) {
        System.out.println("Задача 2" + "\n");
        int clientOS1 = 0;
        int clientDeviceYear = 2014;
        versionDevice(clientOS1, clientDeviceYear);
    }
}


public class Main {
    public static void deliveryCard(int deliveryDistance) {

        int deliveryDays = 0;
        if (deliveryDistance < 0) {
            System.out.println("Некорректное значение, введите значение больше 0" + "\n");
            return;
        }
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет" + "\n");
            return;
        }
        if (deliveryDistance >= 0 && deliveryDistance <= 20) {
            deliveryDays += 1;
        }
        if (deliveryDistance > 20 && deliveryDistance <= 60) {
            deliveryDays += 2;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            deliveryDays += 3;
        }
        System.out.println("Потребуется дней: " + deliveryDays + "\n");
    }

    public static void  main (String[] args) {
        System.out.println("Задача 3" + "\n");
        int deliveryDistance = 12;
        deliveryCard(deliveryDistance);
    }
}
