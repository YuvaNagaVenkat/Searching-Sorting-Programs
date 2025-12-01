public class BinarySerch {
  static boolean binarySearch(int[] a,int t){
    int st=0;
    int end=a.length-1;
    while(st<=end){
      int mid=(st+end)/2;
      if(a[mid]==t) return true;
      else if(t>a[mid]) st=mid+1;
      else if(t<a[mid]) end=mid-1;
    }
    return false;
  }
  static boolean binarySearchRec(int[] a,int t,int st,int end){
    if(st>end){
      return false;
    }
    int mid=(st+end)/2;
    if(a[mid]==t){
      return true;
    }
    else if(t>a[mid]){
      return binarySearchRec(a,t,mid+1,end);
    }
    else{
     return binarySearchRec(a,t,st,mid-1);
    }
  }
  public static void main(String[] args) {
    int[] a={1,2,3,4,5,6};

    int target=0;
    while(target!=11){
      boolean b=binarySearchRec(a,target,0,a.length-1);
      System.out.printf("%d exists in arr: %b\n",target,b);
      target++;
    }
  }
}
