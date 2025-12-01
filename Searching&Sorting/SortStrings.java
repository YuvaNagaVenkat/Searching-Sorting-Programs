public class SortStrings{
  static void SortStr(String[] arr){
    int n=arr.length;
    for(int i=0;i<n-1;i++){
      int min=i;
      for(int j=i+1;j<n;j++){
        if(arr[min].compareTo(arr[j])>0){
          min=j;
        }
      }
      if(min!=i){
        String temp=arr[min];
        arr[min]=arr[i];
        arr[i]=temp;
      }
    }
  }
  public static void main(String[] args) {
    String[] arr={"apple","box","bat","ant"};
    SortStr(arr);
    for(String i:arr){
      System.out.print(i+" ");
    }
  }
}