void main(){
    int[] mtx = {6,9,3,8,6,10,2,7};
    System.out.println();

    int n=mtx[0];
    int cnt=0;
    for(int x : mtx){
        if(x>n)cnt++;
    }

    System.out.println("Count: "+cnt);
}