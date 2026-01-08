import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.*;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackingParcels = new ArrayList<>();
    private static final ParcelBox<Parcel> standardParcelBox1 = new ParcelBox<>(80);
    private static final ParcelBox<Parcel> fragileParcelBox2 = new ParcelBox<>(80);
    private static final ParcelBox<Parcel> perishableParcelBox3 = new ParcelBox<>(80);
    private static final List<ParcelBox<Parcel>> boxList = new ArrayList<>();


    public static void main(String[] args) {
        boxList.add(standardParcelBox1);
        boxList.add(fragileParcelBox2);
        boxList.add(perishableParcelBox3);
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            System.out.println("-".repeat(40));

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    packageParcels();
                    break;
                case 3:
                    getBoxInfo();
                    break;
                case 4:
                    sendParcels();
                    break;
                case 5:
                    calculateCosts();
                    break;
                case 6:
                    changeAllStatus();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Упаковать посылки");
        System.out.println("3 — Посмотреть содержимое коробок");
        System.out.println("4 — Отправить посылки");
        System.out.println("5 — Посчитать стоимость доставки");
        System.out.println("6 — Изменить статус отправленных посылок");
        System.out.println("0 — Завершить");
        System.out.print("Ваш выбор: ");
    }

    private static void addParcel() {
        Parcel parcelToAdd;

        System.out.println("Введите тип посылки:");
        System.out.println("1 - для стандартной посылки");
        System.out.println("2 - для хрупкой посылки");
        System.out.println("3 - для скоропортящейся посылки");
        System.out.print("Ваш выбор: ");

        int command = scanner.nextInt();
        scanner.nextLine();
        System.out.println("-".repeat(40));
        if (command > 3 || command < 1) {

            System.out.println("Такие посылки мы не отправляем");
            System.out.println("_".repeat(20));

        } else {

            System.out.print("Опишите посылку: ");
            String parcelDescription = scanner.nextLine();

            System.out.print("Укажите вес посылки: ");
            int parcelWeight = scanner.nextInt();
            scanner.nextLine();
            if (parcelWeight <= 0) {
                System.out.println("Вес посылки не может быть отрицательным или равным нулю");
                System.out.println("_".repeat(20));
                return;
            }

            System.out.print("Укажите адрес доставки: ");
            String deliveryAddressParcel = scanner.nextLine();

            System.out.print("Укажите дату отправки: ");
            int sendDayParcel = scanner.nextInt();
            scanner.nextLine();
            if (sendDayParcel <= 0 || sendDayParcel > 31) {
                System.out.println("Число месяца не может быть меньше 1 или больше 31");
                System.out.println("_".repeat(20));
                return;
            }

            if (command == 1) {
                parcelToAdd = new StandardParcel(parcelDescription, parcelWeight, deliveryAddressParcel, sendDayParcel);

            } else if (command == 2) {
                parcelToAdd = new FragileParcel(parcelDescription, parcelWeight, deliveryAddressParcel, sendDayParcel);
                ;
            } else {

                System.out.print("Введите срок годности посылки: ");
                int timeToLiveParcel = scanner.nextInt();
                scanner.nextLine();
                if (timeToLiveParcel <= 0) {
                    System.out.println("Срок годности не может быть меньше 1-го дня");
                    System.out.println("_".repeat(20));
                    return;
                }

                parcelToAdd = new PerishableParcel(parcelDescription, parcelWeight, deliveryAddressParcel, sendDayParcel, timeToLiveParcel);
            }
            if (parcelToAdd instanceof Trackable t) trackingParcels.add(t);
            allParcels.add(parcelToAdd);
            System.out.println("-".repeat(40));
        }
    }

    private static void packageParcels() {
        System.out.println("Выберите действие:");
        System.out.println("1 - Упаковать первую коробку");
        System.out.println("2 - Упаковать вторую коробку");
        System.out.println("3 - Упаковать третью коробку");
        System.out.println("4 - Упаковать все посылки");
        System.out.print("Ваш выбор: ");

        int command = scanner.nextInt();
        scanner.nextLine();
        if (command == 1) {
            parcelPackage(boxList.get(0));
        } else if (command == 2) {
            parcelPackage(boxList.get(1));
        } else if (command == 3) {
            parcelPackage(boxList.get(2));
        } else if (command == 4) {
            parcelPackage();
        } else {
            System.out.println("Такой команды не существует");
        }
        System.out.println("-".repeat(40));
    }

    private static void getBoxInfo() {
        System.out.println("Выберите действие:");
        System.out.println("1 - Посмотреть содержимое первой коробки");
        System.out.println("2 - Посмотреть содержимое второй коробки");
        System.out.println("3 - Посмотреть содержимое третьей коробки");
        System.out.println("4 - Посмотреть содержимое все коробки");
        System.out.print("Ваш выбор: ");
        int command = scanner.nextInt();
        scanner.nextLine();
        if (command == 1) {
            System.out.println(boxList.get(0));
        } else if (command == 2) {
            System.out.println(boxList.get(1));
        } else if (command == 3) {
            System.out.println(boxList.get(2));
        } else if (command == 4) {
            System.out.println(boxList.get(0));
            System.out.println(boxList.get(1));
            System.out.println(boxList.get(2));
        } else {
            System.out.println("Такой команды не существует");
        }
        System.out.println("-".repeat(40));
    }

    private static void sendParcels() {
        System.out.println("Выберите действие:");
        System.out.println("1 - Отправить коробку со стандартными посылками");
        System.out.println("2 - Отправить коробку с хрупкими посылками");
        System.out.println("3 - Отправить коробку со скоропортящимися посылками");
        System.out.println("4 - Отправить все коробки");
        System.out.print("Ваш выбор: ");

        int command = scanner.nextInt();
        scanner.nextLine();
        if (command == 1) {
            boxList.get(0).getAllParcels();
        } else if (command == 2) {
            boxList.get(1).getAllParcels();
        } else if (command == 3) {
            boxList.get(2).getAllParcels();
        } else if (command == 4) {
            boxList.get(0).getAllParcels();
            boxList.get(1).getAllParcels();
            boxList.get(2).getAllParcels();
        } else {
            System.out.println("Такой команды не существует");
        }
        System.out.println("-".repeat(40));
    }

    private static void calculateCosts() {
        System.out.println("Выберите действие:");
        System.out.println("1 - Узнать стоимость коробки со стандартными посылками");
        System.out.println("2 - Узнать стоимость коробки с хрупкими посылками");
        System.out.println("3 - Узнать стоимость коробки со скоропортящимися посылками");
        System.out.println("4 - Узнать стоимость всех коробок");
        System.out.print("Ваш выбор: ");

        int command = scanner.nextInt();
        scanner.nextLine();
        if (command == 1) {
            boxList.get(0).boxPrice();
        } else if (command == 2) {
            boxList.get(1).boxPrice();
        } else if (command == 3) {
            boxList.get(2).boxPrice();
        } else if (command == 4) {
            calculateAllPrice();
        } else {
            System.out.println("Такой команды не существует");
        }
        System.out.println("-".repeat(40));
    }

    private static void changeAllStatus() {
        System.out.print("Введите новый статус: ");
        String newStatus = scanner.nextLine();
        if (trackingParcels.isEmpty()) {
            System.out.println("Список отслеживаемых посылок пуст");
            System.out.println("-".repeat(40));
            return;
        }
        for (Trackable parcel : trackingParcels) {
            parcel.reportStatus(newStatus);
        }
        System.out.println("Статусы успешно изменены");
        System.out.println("-".repeat(40));
    }


    private static void calculateAllPrice() {
        int totalCost = 0;
        for (ParcelBox<Parcel> box : boxList) {
            for (Parcel parcel : box.getParcelInBox()) {
                totalCost += parcel.calculateDeliveryCost();
            }
        }
        System.out.println("Стоимость всех коробок: " + totalCost);
        System.out.println("-".repeat(40));
    }


    private static void parcelPackage(ParcelBox<Parcel> parcelBox) {
        List<Parcel> listToClear = new ArrayList<>();
        ParcelList type;
        if (allParcels.isEmpty()) {
            System.out.println("Нечем упаковывать коробки");
            System.out.println("-".repeat(40));
            return;
        }

        if (parcelBox.isBoxEmpty()) {
            System.out.println("Это пустая коробка. Выберите какими посылками будете загружать коробку: ");
            System.out.println("1 - Стандартными посылками");
            System.out.println("2 - Хрупкими посылками");
            System.out.println("3 - Скоропортящимися посылками");
            System.out.print("Ваш выбор: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println("-".repeat(40));

            if (choice == 1) {
                type = ParcelList.STANDARD_PARCEL;
            } else if (choice == 2) {
                type = ParcelList.FRAGILE_PARCEL;
            } else if (choice == 3) {
                type = ParcelList.PERISHABLE_PARCEL;
            } else {
                System.out.println("Такого типа посылок нет");
                System.out.println("-".repeat(40));
                return;
            }
        } else {
            type = parcelBox.getType();
        }
        for (Parcel parcel : allParcels) {
            if (parcel.getClass().equals(type.getParcelClass())) {
                try {
                    parcelBox.addParcel(parcel);
                    listToClear.add(parcel);
                } catch (BoxOverload e) {
                    System.out.println(e.getMessage());
                    break;
                }
            }
        }
        if (!listToClear.isEmpty()) {
            allParcels.removeAll(listToClear);
        } else {
            System.out.println("В списке нет подходящих посылок для этой коробки");
        }
        System.out.println("-".repeat(40));
    }

    private static void parcelPackage() {
        List<Parcel> listToClear = new ArrayList<>();
        List<Parcel> leftParcels = new ArrayList<>();
        if (allParcels.isEmpty()) {
            System.out.println("Список всех неупакованных посылок пуст");
            System.out.println("-".repeat(40));
            return;
        }


        for (Parcel parcel : allParcels) {

            ParcelList neededType = ParcelList.getEnumOfParcel(parcel.getClass());
            ParcelBox<Parcel> sameTypeBox = null;
            ParcelBox<Parcel> emptyBox = null;

            for (ParcelBox<Parcel> parcelBox : boxList) {
                if (parcelBox.getType() == neededType) sameTypeBox = parcelBox;
                if (parcelBox.isBoxEmpty()) emptyBox = parcelBox;
            }

            if (sameTypeBox != null) {

                try {
                    sameTypeBox.addParcel(parcel);
                    listToClear.add(parcel);
                } catch (BoxOverload e) {
                    System.out.println(e.getMessage());
                    leftParcels.add(parcel);
                }

            } else if (emptyBox != null) {

                try {
                    emptyBox.addParcel(parcel);
                    listToClear.add(parcel);
                } catch (BoxOverload e) {
                    System.out.println(e.getMessage());
                    leftParcels.add(parcel);
                }
            } else {
                leftParcels.add(parcel);
            }

        }

        if (!listToClear.isEmpty()) {
            allParcels.removeAll(listToClear);
            if (!leftParcels.isEmpty()) {
                System.out.println("Посылки, которые не получилось рассортировать: ");
                for (Parcel parcel : leftParcels) {
                    System.out.println("<" + parcel.getDescription() + ">");
                }
            }
        } else {
            System.out.println("Не удалось упаковать ни одной посылки");
        }
        System.out.println("-".repeat(40));
    }
}