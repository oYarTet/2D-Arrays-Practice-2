void main(){
    int[] mtx = {1,4,-2,0,8,3};
    System.out.println();

    for(int i=0 ; i<mtx.length ; i++){
        mtx[i]+=5;
    }

    for(int x : mtx){
        System.out.print(x+" ");
    }
    System.out.println();
}