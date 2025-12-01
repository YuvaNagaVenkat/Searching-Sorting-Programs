public class qus{
  static void sortLinear(int[] arr){
    int i=0;
    int j=arr.length-1;
    int mid=arr.length/2;
    while(i<j){
      while(arr[i]<arr[mid]){
        i++;
      }
      while(arr[j]>=arr[mid]){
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

  static void sortLinear2(int[] arr){
    int x=-1;
    int y=-1;
    for(int i=1;i<arr.length;i++){
      if(arr[i-1]>arr[i]){
        if(x==-1){
          x=i-1;
          y=i;
        }
        else{
          y=i;
        }
      }
    }
    int temp=arr[x];
    arr[x]=arr[y];
    arr[y]=temp;
  }
  public static void main(String[] args) {
    int[] arr={3,8,6,7,5,9,10};
    sortLinear2(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }
  }
}
