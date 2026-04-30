public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int firstFriday = 1;
        for (int date = firstFriday; date <= 31; date += 7) {
            System.out.println("Сегодня пятница, " + date + "-e число. Необходимо подготовить отчет");
        }
        System.out.println("Задание 2");
        int distance = 0;
        int marathonDistance = 42195;
        int step = 500;
        do {
            distance += step;
            int remaining = marathonDistance - distance;
            if (remaining > 0) {
                System.out.println("Держитесь! Осталось " + remaining + " метров");
            }
        } while (distance < marathonDistance);
        // версия на  for
        for (int dist = step; dist <= marathonDistance; dist += step) {
            int remaining = marathonDistance - dist;
            if (remaining > 0) {
                System.out.println("Держитесь! Осталось " + remaining + " метров");
            }
        }
        System.out.println("Задание 3");
        int budget = 3500;
        int days = 0;
        int dailyCost = 100;
        while (true) {
            int nextDay = days + 1;
            if (nextDay % 5 == 0) {
                days++;
            } else {
                if (budget >= dailyCost) {
                    budget -= dailyCost;
                    days++;
                } else {
                    break;
                }
            }
        }
        System.out.println("Вам хватит на " + days + " дней парковки");
        // второй вариант for
        for (int currentDay = 1; budget >= dailyCost; currentDay++) {
            days = currentDay;
            if (currentDay % 5 == 0) {
                continue;
            }
            budget -= dailyCost;
        }
        System.out.println("Вам хватит на " + days + " дней парковки");
        System.out.println("Задание 4");
        int month = 0;
        int total = 0;
        while (true) {
            month++;
            total = total + 15000;
            if (month % 6 == 0) {
                total = (int) (total + total * 0.07);
            }
            System.out.println("Месяц " + month + ": " + total + " ₽");
            if (total >= 12000000) {
                System.out.println("Цель достигнута за " + month + " месяцев!");
                break;
            }
        }
        System.out.println("Задание 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats < 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка прервана на 2 минуты.");

                if (overheats >= 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;  // ← Выход из цикла при 3 перегревах
                }
                minute += 2;
                System.out.println("Зарядка возобновлена");
                continue;
            }
            charge += 2;
            if (charge > 100) charge = 100;
            System.out.println("Минута " + minute + ": заряд " + charge + "%");
        }

        System.out.println("Время зарядки составило " + minute + " минут");


    }


}

