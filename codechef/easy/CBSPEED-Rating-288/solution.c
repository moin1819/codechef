#include <stdio.h>

int main() {
    int x, y;
    
    // Read the threshold limit (x) and current speed (y)
    scanf("%d %d", &x, &y);
    
    // Check if the current speed is greater than the threshold limit
    if (y > x) {
        printf("YES\n");
    } else {
        printf("NO\n");
    }

    return 0;
}