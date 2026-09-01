#include<stdio.h>

void mergeSort(int [],int,int,int);
void partition(int [],int ,int);

int main() {
    int arr[50],i,n;
    printf("enter the size of array::");
    scanf("%d",&n);
    printf("enter the element of array :\n");
    for(i=0;i<n;i++){
        printf("enter the [%d] element :",i+1);
        scanf("%d",&arr[i]);

    }
printf("before sorting your array is : \n");
for(i=0;i<n;i++){
    printf("%d",arr[i]);
}
partition(arr,0,n-1);
printf("sorting your array becomes :\n");
for(i=0;i<n;i++){
    printf("%d",arr[i]);
}
return 0;
}

void partition(int arr[],int st,int end){
    int mid;
    if(st<end){
        int mid = (st+end)/2;
        partition(arr,st,mid);
        partition(arr,mid+1,end);
        mergeSort(arr,st,mid,end);

    }
}


void mergeSort(int arr[],int low,int mid,int high){
    int i,mi,k,lo,temp[50];

    lo=low;
    i=low;
    mi=mid+1;

    while((lo<=mid) && (mi<=high)){
        if(arr[lo]<=arr[mi]){
            temp[i]=arr[lo];
            lo++;
        }
        else{
            temp[i]=arr[mi];
            mi++;
        }
        i++;
    }
    if(lo>mid){
        for(k=mi;k<=high;k++){
            temp[i]=arr[k];
            i++;
        }
        }
        else{
            for(k=lo;k<=mid;k++){
                temp[i]=arr[k];
                i++;
             }
        }
        for(k=low;k<=high;k++){
            arr[k] = temp[k];
        }
    }
