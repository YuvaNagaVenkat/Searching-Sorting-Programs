public class RaceTrack {
  static boolean isMinDistance(int[] arr,int mid,int m){
    int noOfKids=1;
    int distance=arr[0];
    for(int i=1;i<arr.length;i++){
      if(arr[i]-distance>=mid){
        noOfKids+=1;
        distance=arr[i];
      }
    }
    if(noOfKids<m){
      return false;
    }
    return true;
  }

  public static int raceTrack(int[] arr,int m){
    int st=1;
    int end=arr[arr.length-1]-arr[0];
    int ans=-1;
    while(st<=end){
      int mid=st+(end-st)/2;
      if(isMinDistance(arr,mid,m)){
        ans=mid;
        st=mid+1;
      }
      else{
        end=mid-1;
      }
    }
    return ans;
  }
  public static void main(String[] args) {
    int[] arr={1,2,4,8,9};
    int m=3;
    System.out.println(raceTrack(arr,m));
  }
}
