#include<stdio.h>
//#include<conio.h>
#include<stdlib.h>
#include<malloc.h>
struct node{
    int data;
    struct node *next;
};
struct node *start = NULL;
struct node *create_11(struct node*);
struct node *display(struct node*);
struct node *insertAtBeginning(struct node*);
struct node *insertAtEnd(struct node*);
struct node *insertAfterNum(struct node*);
struct node *insertBeforeNum(struct node*);



int main(){
    int option;
    do{
        printf("\n\n ****main menu****");
        printf("\n 1. create a list");
        printf("\n 2. display the list");
        printf("\n 3. Insert at Beginning");
        printf("\n 4. Insert at end");
        printf("\n 5. Insert after any node");
        printf("\n 6. Insert before any number");
        printf("\n 7. Exit");
        printf("\n\n enter your option");
        scanf("%d",&option);
        
        switch(option){
            case 1 : 
                start = create_11(start);
                printf("linked list is created");
                break;
            case 2 : 
                start = display(start);
                break;
            case 3 :
                start = insertAtBeginning(start);
                break;
            case 4:
                start = insertAtEnd(start);
                break;
            case 5:
                start = insertAfterNum(start);
                break;
            case 6:
                start = insertBeforeNum(start);
                break;
            default:
                printf("\n invalid choice:"); 
        }
    }while(option != 7);
     //getch();
     return 0;
}


struct node *create_ll(struct node *start){
    struct node *new_node, *ptr;
    int num;
    printf("\n Enter -1 to 'end'");
    printf("\n Enter the data");
    scanf("%d",&num);
    while(num !=-1){
        new_node = (struct node*) malloc(sizeof(struct node));
        new_node -> data = num;
        if(start == NULL){
            new_node ->next = NULL;
            start= new_node;
        }
    
    
     else {
        ptr = start;
        while(ptr -> next != NULL){
            ptr = ptr -> next;
        }
        ptr -> next = new_node;
        new_node -> next = NULL;

    }
    printf("\n Enter the data : ");
    scanf("%d",&num);
    }
    return start;

}


struct node *display(struct node *start){
    struct node *ptr;
    ptr = start;
    while(ptr != NULL){
        printf(" %d ->", ptr -> data);
        ptr = ptr -> next;

    }
    printf("NULL");
    return start;
}

struct node *insertAtBeginning(struct node *start){
    struct node *new_node;
    int num;
    printf("\n enter the data :");
    scanf("%d",&num);
    new_node=(struct node*)malloc(sizeof(struct node));
    new_node -> data = num;
    new_node -> next = start;
    start = new_node;
    return start;
}


struct node *insertAtEnd(struct node *start){
    struct node *ptr ,*new_node;
    int num;
    printf("\n enter the data :");
    scanf("%d",&num);
    new_node=(struct node*)malloc(sizeof(struct node));
    new_node -> data = num;
    new_node -> next = NULL;
    ptr = start;
    while(ptr -> next != NULL){
        ptr = ptr -> next;
    }
    ptr -> next = new_node;
    return start;
}


struct node *insertAfterNum(struct node *start){
    struct node *ptr ,*prePtr ,*new_node;
    int num,numAfter;
    printf("\n enter the previous numberof new node :");
    scanf("%d",&numAfter);
    printf("Enter the data");
    scanf("%d",&num);
    new_node=(struct node*)malloc(sizeof(struct node));
    new_node -> data = num;
    prePtr = NULL;
    ptr = start;
    while(ptr != NULL && ptr -> data != numAfter){
        prePtr=ptr;
        ptr = ptr -> next;
    }
    prePtr = ptr;
    ptr = ptr->next;
    prePtr->next=new_node;
    new_node->next=ptr;
    return start;
}





struct node *insertBeforeNum(struct node *start){
    struct node *ptr ,*prePtr ,*new_node;
    int num, numBefore;
    printf("\n enter the next number of new node :");
    scanf("%d",&numBefore);
    printf("Enter the data");
    scanf("%d",&num);
    new_node=(struct node*)malloc(sizeof(struct node));
    new_node -> data = num;
    prePtr = NULL;
    ptr = start;
    while(ptr != NULL && ptr -> data != numBefore){
        prePtr=ptr;
        ptr = ptr -> next;
    }
    prePtr = ptr;
    prePtr->next=new_node;
    new_node->next=ptr;
    return start;
}
