void main() {
//  Task 1
    {
        System.out.println("Task 1");
        int firstFriday = 5;
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + i + "-е число. " +
                        "Необходимо подготовить отчет");
            }
        }
    }


//  Task 2.1
    {
        System.out.println("Task 2.1");
        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " +
                    (42195 - distance) + " метров");
            distance = distance + 500;
        } while (distance <= 42195);
    }


//  Task 2.2
    {
        System.out.println("Task 2.2");
        int i = 0;
        for (; i <= 42195; i = i + 500) {
            System.out.println("Держитесь! Осталось " + (42195 - i) + " метров");
        }
    }


//  Task 3.1
    {
        System.out.println("Task 3.1");
        int budget = 1000;
        int day = 1;
        int remainDays;
        while (budget >= 0 && day >= 0) {
            day++;
            if (day % 5 == 0) {
                remainDays = budget / 100;
                System.out.println("Сегодня бесплатный день! Остаток бюджета: "
                        + budget + " рублей. Этого хватит на " + remainDays + " дней.");
                continue;
            } else {
                budget = budget - 100;
                remainDays = budget / 100;
            }
            System.out.println("Остаток бюджета: " + budget + " рублей. " +
                    "Этого хватит на " + remainDays + " дней.");
        }
    }


//  Task 3.2
    {
        System.out.println("Task 3.2");
        int budget = 1450;
        int day = 1;
        int remainDays;
        for (; day >= 0 && budget >= 0; day++) {
            if (day % 5 == 0) {
                remainDays = budget / 100;
                System.out.println("Сегодня бесплатный день! Остаток бюджета: "
                        + budget + " рублей. Этого хватит на " + remainDays + " дней.");
                continue;
            } else {
                budget = budget - 100;
                remainDays = budget / 100;
            }
            System.out.println("Остаток бюджета: " + budget + " рублей. " +
                    "Этого хватит на " + remainDays + " дней.");
        }


    }


//  Task 4
    {
        System.out.println("Task 4");
        int month = 0;
        double total = 0;
        while (total < 12_000_000) {
            month++;
            total = total + 15000;

            if (month % 6 == 0) {
                total = total * 1.07;
            }
            System.out.println("Месяц: " + month + ". Сумма: " + String.format("%.2f", total));
            if (total >= 12_000_000) {
                break;
            }
        }
    }


//  Task 5
    {
        System.out.println("Task 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            charge += 2;
            if (minute % 10 == 0) {
                overheats++;
                minute += 2;
                System.out.println("Устройство перегрелось, зарядка прерывана на 2 минуты.");
                continue;
            }
            if (overheats == 3 || charge == 100) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%.");
                break;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут.");
    }


}

