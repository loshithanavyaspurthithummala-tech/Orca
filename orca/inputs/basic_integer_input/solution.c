#include <stdio.h>

int main() {
int number;
if(scanf("%d",&number)!=1)
{
    printf("invalid input/n");
    return 1;
}
printf("%d\n",number);
    return 0;
}