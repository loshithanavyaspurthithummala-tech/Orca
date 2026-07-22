#include <stdio.h>
#include<stdlib.h>

int main()
{
    double num;

    if(scanf("%lf",&num)!=1)
    {
        printf("invalid");
        return 1;
    }
printf("%.2f\n",num);
return 0;
}