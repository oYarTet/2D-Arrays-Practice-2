void main(){
    int[][] mtx = {
        {1,2,3},
        {4,5,6}
    };
    System.out.println();

    for(int[] x : mtx){
        for(int y : x){
            System.out.print(y+" ");
        }
        System.out.println();
    }
    System.out.println();
}
