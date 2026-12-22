package JAVA_DSA.ARRAY;

public class countOddnum {
    public static void main(String args[]){
         int  arr[]={23,45,78};
          int count =0;
         for(int i=0;i<arr.length;i++){
            if (arr[i]%2!=0){
                
                 count++;
               
            }
         }
    System.out.println("Total odd numbers-"+ count);
    }
    
}
