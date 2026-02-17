public class LinearSearch {

    public static void main(String[] args){
        int arr[] = { 1,2,3,4,5,1,3,5,2,5,7,6};
        int arr2d[][] = {
            {1,4,3,5,7},
            {4,7,3,7,4},
            {8,3,8,3,6},
            {6,3,8,3,6},
            {9,0,1,9,3} };
        //Search1Element1d(arr , 5);    
        //Search1stAndLastElement(arr , 5,false);
        //Search1stAndLastElement(arr , 5,true);
        //StoreIndexesOfSameElementInArray(arr , 3);
        //FindMaxElement(arr);
        //FindMinElement(arr);
        //Search1element2d(arr2d,3 , false);
        //Search1element2d(arr2d,3 , true);
        //MultipleIndexesOfAnElement(arr2d ,3);
        //MaxSumOfSubarray(arr2d);



    }

    public static void Search1Element1d(int arr[] , int target){

        int index =-1;
        for(int i =0;i<arr.length;i++){
            
            if(arr[i] ==target){
                index =i;
                break;
            }
        }
        if(index ==-1){
            System.out.println("Element is not present");
        }
        else{
            System.out.println("Element is present at index "+ index);
        }
    }

    public static void Search1stAndLastElement(int arr[], int target ,boolean findlast){
        int index = -1;

        for(int i =0 ;i<arr.length;i++){
            if(arr[i] == target){
                index =i;
                if(findlast ==false){
                    break;
                }
            }
        }
        if(index == -1){
            System.out.println("Element is not present");
        }
        else{
            System.out.println("Element is present at index " + index);
        }


    }

    public static void StoreIndexesOfSameElementInArray(int arr[],int target){
        int index = -1;
        int k =0;
        int newarr []= new int [arr.length] ;
        for(int i =0;i<arr.length;i++){
            if(arr[i] == target){
                newarr[k]= i;
                k++;
            }
        }
        if(k==0){
            System.out.println("No such element is present");
        }
        else{
            for(int i =0;i<k;i++){
                System.out.println("new array of indexes of the element :" + newarr[i]);
            }
        }

    }

    public static void FindMaxElement(int arr[]){
        int max = arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max){
                max =arr[i];
            }
        }
        System.out.println("Maximmim element is : " + max);


    }   

    public static void FindMinElement(int arr[]){
        int min = arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]<min){
                min =arr[i];
            }
        }
        System.out.println("Minimun element is : "+min);

    }

    public static void Search1element2d(int arr2d[][], int target ,boolean findlast){
        int OuterIndex = -1;
        int InnerIndex = -1;
        for(int i =0;i<arr2d.length;i++){
            boolean found =false;
            for(int j=0 ; j<arr2d[i].length ;j++){
                if(arr2d[i][j]== target){
                    OuterIndex = i;
                    InnerIndex = j;
                    if(findlast ==false){
                        found  = true;
                        break;
                    }
                }
            }
            if(found  ==true){
                break;
            }

            }
        if(OuterIndex ==-1){
            System.out.println("no such element is present");
        }
        else{
            System.out.println("Element is present at: "+ OuterIndex + " " +InnerIndex);
        }

        
    }

    public static void MultipleIndexesOfAnElement(int arr2d[][] , int target){

        int size =0;
        for(int i=0;i<arr2d.length;i++){
            size =size+ arr2d[i].length;
        }
        int newarr2d[][] = new int[size][2];
        int k =0;
        for(int i=0;i<arr2d.length;i++){
            for(int j=0;j<arr2d[i].length;j++){
                if(arr2d[i][j] == target){
                    newarr2d[k][0] = i;
                    newarr2d[k][1] = j;
                    k++;
                }
            }  
        }
        if(k==0){
            System.out.println("Element is not present at array");
        }
        else{
            for(int i =0;i<k;i++){
                System.out.println(newarr2d[i][0]+"  "+newarr2d[i][1]);
            }   
        }
    }     

    public static void MaxSumOfSubarray(int arr2d[][]){
        int max = Integer.MIN_VALUE;
        int resIndex = -1;
        for(int i =0 ;i<arr2d.length;i++){
            int sum =0; 
            for(int j = 0;j<arr2d[i].length;j++){
                sum  =sum + arr2d[i][j];
            }
            if(sum>max){
                max = sum;
                resIndex = i;
            }


        }
        System.out.println("Maximum subarray is " +max + " at "+ resIndex );



    }
}









    

