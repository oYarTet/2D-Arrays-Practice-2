void main(){
    int[][] mtx = {
            {0,2,3},
            {4,0,6},
            {0,8,0}
    };
    System.out.println();

    int cnt = 0;

    for(int[] x : mtx){
        for(int y : x){
            if(y==0)cnt++;
        }
    }

    System.out.println("Zeros: "+cnt);
}