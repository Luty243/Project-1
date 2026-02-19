import static java.lang.IO.print;
import static java.lang.IO.println;

//Повторение
void main() {

    task1();
    task2();
    task3();
    task4();
    task5();
}

private void task1() {
    // Алгоритм:
    // Задано число a
    // 1. Если а > 0 выведете сообщение "А больше нуля", иначе - выведете сообщение "А меньше нуля",
    System.out.println("Задание 1");
    int a = 0;
    if(a>0) {
        println("A > 0");
    }
    else if(a==0)
        {
            println("A = 0");
        }
    else{
        println("A < 0");
    }

}
private void task2() {
    // Алгоритм:
    // Задано число pi = 3.24;
    // Задано число radius = 0.350;
    // Задано число distance1 = 503;
    // Задано число distance2 = 415;
    // Задано число distance3 = 824;
    // Задано число distance4 = 699;
    // Задано число distance5 = 727;
    // Задано число distance6 = 180;
    // 1. Найдите длину окружности whellLen = 2 * pi * radius
    // 2. Найдите общую длину пути, сложив все distance =
    // 3. Найдите количество оборотов колеса n = distance / whellLen
         {
             System.out.println("Задание 2");
            double pi = 3.24;
            double radius = 0.350;

            double distance1 = 503;
            double distance2 = 415;
            double distance3 = 824;
            double distance4 = 699;
            double distance5 = 727;
            double distance6 = 180;

            double wheelLen = 2 * pi * radius;
            double distance = distance1 + distance2 + distance3+ distance4 + distance5 + distance6;
            double n = distance / wheelLen;

            System.out.println("Длина окружности колеса: " + wheelLen);
            System.out.println("Общая длина пути: " + distance);
            System.out.println("Количество оборотов: " + n);
        }
    }

private void task3() {
    // Алгоритм:
    // Задано число pi = 3.24;
    // Задано число radius = 0.350;
    // Набор расстояний задан массивом distances = { 503, 415, 824, 699, 727, 180}
    // 1. Найдите длину окружности wheelLen = 2 * pi * radius
    // 2. Найдите общую длину пути, сложив все distance =
    // 3. Найдите количество оборотов колеса n = distance / wheelLen
    // Решите задачу вручную сложив расстояния
    // distance = distances[0] + distances[1] + ... + distances[5]
    System.out.println("Задание 3");
    double pi = 3.24;
    double radius = 0.350;
    double[] distances ={503, 415, 824, 699, 727, 180};

    double WheelLen = 2 * pi * radius;
    double distance = distances[0] + distances[1] + distances[2] + distances[3]+ distances[4] + distances[5];
    double n = distance / WheelLen;

    System.out.println("Длина окружности колеса: " + WheelLen);
    System.out.println("Общая длина пути: " + distance);
    System.out.println("Количество оборотов: " + n);

        }
private void task4() {
    // Алгоритм:
    // Задано число pi = 3.24;
    // Задано число radius = 0.350;
    // Набор расстояний задан массивом distances = { 503, 415, 824, 699, 727, 180}
    // 1. Найдите длину окружности wheelLen = 2 * pi * radius
    // 2. Найдите общую длину пути, сложив все distance =
    // 3. Найдите количество оборотов колеса n = distance / wheelLen
    // Решите задачу используя для получения суммы расстояний цикл for
    // float distance = 0;
    // for(int i = ??; i < distances.length; i++){
    //      distance = distance + distances[i]
    // }
            System.out.println("Задание 4");

            double pi = 3.24;
            double radius = 0.350;

            double[] distances = {503, 415, 824, 699, 727, 180};

            double wheelLen = 2 * pi * radius;
            double distance = 0;

            for (int i = 0; i < distances.length; i++)
            {
                distance = distance + distances[i];
            }

            double n = distance / wheelLen;

            System.out.println("Длина окружности: " + wheelLen);
            System.out.println("Общий путь: " + distance);
            System.out.println("Количество оборотов: " + n);
        }
private void task5() {
    // Алгоритм:
    // Задано исходные размеры a = 55,0 и b = 22.3;
    // Имеется массив коэффициентов k = { 3.14, 2, 6.25, 8.93}
    // Найдите массу детали, которая вычисляется по формуле
    // m = квадрат выражения (( K[1] * a + k[0] * b) * k[3] + k[2] )
    {
        System.out.println("Задание 5");
            double a = 55.0;
            double b = 22.3;

            double[] k = {3.14, 2, 6.25, 8.93};

            double e = (k[1] * a + k[0] * b) * k[3] + k[2];

            double m = e * e;

            System.out.println("Масса детали: " + m);
    }
}