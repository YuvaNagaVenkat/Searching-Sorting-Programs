import java.util.*;
public class MoveAllZero {
  public static void main(String[] args) {
    int[] arr={0,0,1,0,2};
    int n=arr.length;
    for(int i=0;i<n-1;i++){
      boolean res=false;
      for(int j=0;j<n-i-1;j++){
        if(arr[j]==0 && arr[j+1]!=0){
          int temp=arr[j];
          arr[j]=arr[j+1];
          arr[j+1]=temp;
          res=true;
        }
      }
      if(res==false){
        break;
      }
    }
    for(int i=0;i<n;i++){
      System.out.print(arr[i]+" ");
    }
  }
}
