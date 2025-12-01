public class Radix {
  public static void countSort(int[] arr,int place){
    int[] count=new int[10];
    
    
    for(int i=0;i<arr.length;i++){
      count[(arr[i]/place)%10]++;
    }


    for(int i=1;i<count.length;i++){
      count[i]=count[i]+count[i-1];
    }

    int[] output=new int[arr.length];
    for(int i=arr.length-1;i>=0;i--){
      int idx=count[(arr[i]/place)%10]-1;
      output[idx]=arr[i];
      count[(arr[i]/place)%10]--;
    }
    
    for(int i=0;i<arr.length;i++){
      arr[i]=output[i];
    }
  }
  public static void radixSort(int[] arr){
    int max=0;
    for(int i:arr){
      if(i>max){
        max=i;
      }
    }
    for(int place=1;max/place>0;place*=10){
      countSort(arr,place);
    }
  }
  public static void main(String[] args) {
    int[] arr={43,453,626,894,0,3};
    radixSort(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }

  }
}
