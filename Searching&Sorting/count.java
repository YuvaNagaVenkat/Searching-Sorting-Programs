public class count{
  static void basicCountSort(int[] arr){
    int max=0;
    for(int i:arr){
      if(i>max){
        max=i;
      }
    }
    int[] c=new int[max+1];
    for(int i=0;i<arr.length;i++){
      c[arr[i]]++;//c[1]++ c[4]++ c[5]++ c[2]++ c[2]++ c[5]++
    }

    for(int i=1;i<c.length;i++){
      c[i]=c[i]+c[i-1];
    }
    
    int[] output=new int[arr.length];
    for(int i=arr.length-1;i>=0;i--){
      int idx=c[arr[i]]-1;
      output[idx]=arr[i];
      c[arr[i]]--;
    }
    
    for(int i=0;i<arr.length;i++){
      arr[i]=output[i];
    }
    

  }
  public static void main(String[] args) {
    int[] arr={1,4,5,2,2,5};
    basicCountSort(arr);
    for(int i:arr){
      System.out.print(i+" ");
    }
    
  }
}