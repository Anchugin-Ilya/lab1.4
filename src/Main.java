public static double sumSeries() {
    double sum = 0.0;
    int n = 2;
    double epsilon = 1e-6;
    while (true) {
        double term = 1.0 / (n * n + n - 2);
        if (term < epsilon) {
            break;
        }
        sum += term;
        n++;
    }
    return sum;
}

public static void main(String[] args) {
    double result = sumSeries();
    System.out.println("Сумма ряда: " + result);
}