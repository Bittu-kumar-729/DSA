#include <stdio.h>
#include <stdlib.h>

#define MAX 5  // Maximum size of the circular queue

struct CircularQueue {
    int arr[MAX];
    int front;
    int rear;
};

// Initialize queue
void initQueue(struct CircularQueue* q) {
    q->front = -1;
    q->rear = -1;
}

// Check if queue is full
int isFull(struct CircularQueue* q) {
    return (q->rear + 1) % MAX == q->front;
}

// Check if queue is empty
int isEmpty(struct CircularQueue* q) {
    return q->front == -1;
}

// Insert element
void enqueue(struct CircularQueue* q, int value) {
    if (isFull(q)) {
        printf("Queue is full! Cannot insert %d.\n", value);
        return;
    }

    if (q->front == -1) // first element
        q->front = 0;

    q->rear = (q->rear + 1) % MAX;
    q->arr[q->rear] = value;
    printf("%d inserted into queue.\n", value);
}

// Delete element
int dequeue(struct CircularQueue* q) {
    if (isEmpty(q)) {
        printf("Queue is empty!\n");
        return -1;
    }

    int val = q->arr[q->front];

    if (q->front == q->rear) { // single element
        q->front = q->rear = -1;
    } else {
        q->front = (q->front + 1) % MAX;
    }

    printf("Deleted element: %d\n", val);
    return val;
}

// Peek front
int peekFront(struct CircularQueue* q) {
    if (isEmpty(q)) {
        printf("Queue is empty!\n");
        return -1;
    }
    return q->arr[q->front];
}

// Display queue
void display(struct CircularQueue* q) {
    if (isEmpty(q)) {
        printf("Queue is empty!\n");
        return;
    }

    printf("Circular Queue elements: ");
    int i = q->front;
    while (1) {
        printf("%d ", q->arr[i]);
        if (i == q->rear)
            break;
        i = (i + 1) % MAX;
    }
    printf("\n");
}

// Main function
int main() {
    struct CircularQueue q;
    initQueue(&q);

    int choice, val;

    do {
        printf("\n--- Circular Queue Menu ---\n");
        printf("1. Enqueue (Insert)\n");
        printf("2. Dequeue (Delete)\n");
        printf("3. Peek Front\n");
        printf("4. Display Queue\n");
        printf("5. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter value to insert: ");
                scanf("%d", &val);
                enqueue(&q, val);
                break;

            case 2:
                dequeue(&q);
                break;

            case 3:
                val = peekFront(&q);
                if (val != -1)
                    printf("Front element: %d\n", val);
                break;

            case 4:
                display(&q);
                break;

            case 5:
                printf("Exiting...\n");
                break;

            default:
                printf("Invalid choice! Try again.\n");
        }

    } while (choice != 5);

    return 0;
}