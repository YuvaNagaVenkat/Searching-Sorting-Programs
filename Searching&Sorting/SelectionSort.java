public class SelectionSort {
  static void selection(int[] arr){
    int n=arr.length;
    for(int i=n-1;i>=1;i--){
      int max=i;
      for(int j=i-1;j>=0;j--){
        if(arr[max]<arr[j]){
          max=j;
        }
      }
      if(max!=i){
        int temp=arr[max];
        arr[max]=arr[i];
        arr[i]=temp;
      }
    }
  }
  public static void main(String[] args) {
    int[] arr={5,4,3,21,2};
    selection(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }
  }
}
