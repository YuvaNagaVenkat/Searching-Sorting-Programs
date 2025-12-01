public class Insertion {
  static void insertionSort(int[] arr){
    int n=arr.length;
    for(int i=1;i<n;i++){
      int j=i;
      while(j!=0 && arr[j-1]>arr[j]){
        int temp=arr[j-1];
        arr[j-1]=arr[j];
        arr[j]=temp;
        j--;
      }
    }
  }
  public static void main(String[] args) {
    int[] arr={5,4,3,2,1};
    insertionSort(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }
  }
}
