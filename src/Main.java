void main() {
//  Task 1
    {
        System.out.println("Task 1");
        int firstFriday = 5;
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
            }
        }
    }


//  Task 2.1
    {
        System.out.println("Task 2.1");
        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (42195 - distance) + " метров");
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
        while (budget > 0) {
            day ++;
            if (day % 5 == 0) {
                System.out.println("Бесплатный день");
                continue;
            } else {
                budget = budget - 100;
                System.out.println("Дней осталось: " + day + ". Денег осталось: " + budget + " рублей.");
            }
        }

    }
}
