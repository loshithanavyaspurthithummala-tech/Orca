#include <stdio.h>

int search(int arr[], int n, int target) {
    int l = 0, r = n - 1;
    while (l <= r) {
        int m = (l + r) / 2;
        if (arr[m] == target) return m;
        else if (arr[m] < target) l = m + 1;
        else r = m - 1;
    }
    return -1;
}

int main() {
    int arr[10000], n = 0, target;
    while (scanf("%d", &arr[n]) == 1) {
        char c = getchar();
        n++;
        if (c == '\n') break;
    }
    scanf("%d", &target);
    printf("%d\n", search(arr, n, target));
    return 0;
}

