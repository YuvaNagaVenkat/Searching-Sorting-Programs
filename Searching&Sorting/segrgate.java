public class segrgate {
  static void segregateArray(int[] arr){
   int i=0;
   int j=arr.length-1;
   while(i<j){
    while(arr[i]<0){
      i++;
    }
    while(arr[j]>=0){
      j--;
    }
    if(i<j){
      int temp=arr[i];
      arr[i]=arr[j];
      arr[j]=temp;
      i++;
      j--;
    }
   }
  }
  public static void main(String[] args) {
    int arr[]={19,-20,7,-4,-13,11,-5,3,0};
    segregateArray(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }
  }
}
