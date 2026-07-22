#include <stdio.h>

int main() {
    int A, B;
    scanf("%d %d", &A, &B);

    int found = 0; 

    for (int i = A; i <= B; i++) {
        if (i % 2 == 0) {
            printf("%d ", i);
            found = 1;
        }
    }

    if (!found) {
        printf(" ");
    }

    return 0;
}
