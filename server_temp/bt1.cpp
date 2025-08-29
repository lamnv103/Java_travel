#include <stdio.h>

#define MAX 1000

int main() {
    int n;
    double a[MAX], x;
    double sumA = 0, countA = 0;
    double sumSmall = 0, countSmall = 0;
    double sumBig = 0, countBig = 0;

    printf("Nhap so luong phan tu (n < 1000): ");
    scanf("%d", &n);

    printf("Nhap %d so thuc:\n", n);
    for (int i = 0; i < n; i++) {
        scanf("%lf", &a[i]);

        // Cach a
        if (a[i] > 0) {
            sumA += a[i];
            countA++;
        }

        // Cach b
        if (a[i] < 0.01) {
            sumSmall += a[i];
            countSmall++;
        } else {
            sumBig += a[i];
            countBig++;
        }
    }

    // In ket qua cach a
    double avgA = countA > 0 ? sumA / countA : 0;
    printf("\na) Average = %.4lf\n", avgA);

    // Cach b
    double avg1 = countSmall > 0 ? sumSmall / countSmall : 0;
    double avg2 = countBig > 0 ? sumBig / countBig : 0;
    printf("b) Average1 = %.4lf; Average2 = %.4lf\n", avg1, avg2);

    // Cach c: nhap lai va xu ly truc tiep tung so
    sumSmall = sumBig = 0;
    countSmall = countBig = 0;

    printf("\nNhap lai %d so thuc (cach c):\n", n);
    for (int i = 0; i < n; i++) {
        scanf("%lf", &x);
        if (x < 0.01) {
            sumSmall += x;
            countSmall++;
        } else {
            sumBig += x;
            countBig++;
        }
    }
    avg1 = countSmall > 0 ? sumSmall / countSmall : 0;
    avg2 = countBig > 0 ? sumBig / countBig : 0;
    printf("c) Average1 = %.4lf; Average2 = %.4lf\n", avg1, avg2);

    return 0;
}

