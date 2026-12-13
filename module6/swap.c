#include <stdio.h>

void swap(int *a, int *b){
    int temp = *a;
    *a = *b;
    *b = temp;



}

void broken_swap(int a, int b){
    int temp = a;
    a = b;
    b = temp;

    // Function recieves copies of a and b within this function scope. The addresses of variables in main are different from passed function parameters
}

int main(){

    int x = 10;
    int y = 20;

    printf("Before swap: x = %d, y = %d\n", x, y);
    swap(&x, &y);
    printf("After swap: x = %d, y = %d\n", x, y);

    broken_swap(x, y);
    printf("Broken swap: x = %d, y = %d\n", x, y);
    
    return 0;
}