public class FirstOccurance {
  static int firstOccurance(int[] arr,int t){
    int st=0;
    int end=arr.length-1;
    int fo=-1;
    while(st<=end){
      int mid=st+(end-st)/2;
      if(arr[mid]==t){
        fo=mid;
        end=mid-1;
      }
      else if(t>arr[mid]){
        st=mid+1;
      }
      else{
        end=mid-1;
      }
    }
    return fo;
  }
  public static void main(String[] args) {
    int[] arr={2,5,5,5,6,6,8,8,9,9};
    int target=19;
    System.out.println(firstOccurance(arr,target));
  }
}
