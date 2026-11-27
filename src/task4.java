void main(){
    int[] mtx = {8,3,5,3,9,2,6};
    System.out.println();

    int mn = mtx[0];
    int mni = 0;

    for(int i=1 ; i< mtx.length ; i++){
        if(mtx[i] < mn){
            mn = mtx[i];
            mni = i;
        }
    }

    System.out.println("Min: "+mn+" index: "+mni);
}