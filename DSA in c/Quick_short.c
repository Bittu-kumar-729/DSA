
/*
#include<stdio.h>
void swap(int *a,int *b){
    int t=*a;
    *a=*b;
    *b=t;
}
int partition(int array[],int low,int high)
{
    int pivot=array[high];
    int i=(low-1);
    for(int j=low;j<high;j++){
        if(array[j]<=pivot){
            i++;
            swap(&array[i],&array[j]);

        }
    }
swap(&array[i+1],&array[high]);
return i+1;
}

void quicksort(int array[],int low,int high){
    if(low<high){
        int pi=partition(array,low,high);
        quicksort(array,low,pi-1);
        quicksort(array,pi+1,high);
    }
}

void printArray(int array[],int size){
    for(int i=0;i<size;i++){
        printf("%d",array[i]);
    }
    printf("\n");
}




int main(){
    int data[]={8,7,2,1,0,9,6};
    int n=sizeof (data)/sizeof (data[0]);
    printf("unsorted array\n");
    quicksort(data,0,n-1);
    printf("sorted array in ascending ordeer:\n");
    printArray(data,n);
}




void create Quick_short( int n) 
{ 
int i; 
node * new node; 
node * temp; 
for( i = 0 ; i < n ; i+ +) 
{ 
new node = get node(); 
if(start = = NULL) 
{ 
start = new node; 
} 
else 
{ 
temp = start; 
while(temp - > next ! = NULL) 
temp = temp - > next; 
temp - > next = new node; 
} 
} 
}*/

#include <stdio.h>
#include <stdlib.h>

// Define node structure
struct Node {
    int data;
    struct Node* next;
};

// Head pointer for the list
struct Node* start = NULL;

// Function to create linked list with n nodes
void create(int n) {
    int i, val;
    struct Node* newnode;
    struct Node* temp;

    for (i = 0; i < n; i++) {
        newnode = (struct Node*)malloc(sizeof(struct Node));
        if (newnode == NULL) {
            printf("Memory allocation failed\n");
            return;
        }

        printf("Enter data for node %d: ", i + 1);
        scanf("%d", &val);
        newnode->data = val;
        newnode->next = NULL;

        if (start == NULL) {
            start = newnode; // First node
        } else {
            temp = start;
            while (temp->next != NULL) {
                temp = temp->next;
            }
            temp->next = newnode; // Attach at end
        }
    }
}

// Function to display the linked list
void display() {
    struct Node* temp = start;
    printf("Linked List: ");
    while (temp != NULL) {
        printf("%d -> ", temp->data);
        temp = temp->next;
    }
    printf("NULL\n");
}

int main() {
    int n;
    printf("Enter number of nodes: ");
    scanf("%d", &n);

    create(n);
    display();

    return 0;
}
