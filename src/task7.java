void main(){
    int[] mtx = {3,8,5,2,7,4,9,6};
    System.out.println();

    int[] cop = new int[mtx.length];
    int cnt=0;

    for(int x : mtx){
        if(x%2==0){
            cop[cnt]=x;
            cnt++;
        }
    }

    for(int i=0 ; i<cnt ; i++){
        System.out.print(cop[i]+" ");
    }

}