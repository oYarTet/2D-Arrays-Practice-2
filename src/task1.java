void main(){
    int[] mtx = {4,7,9,2,5,8,1,6};
    System.out.println();

    System.out.println("Only with even indexes: ");
    for(int i=0 ; i<mtx.length ; i+=2){
        System.out.print(mtx[i]+" ");
    }
}