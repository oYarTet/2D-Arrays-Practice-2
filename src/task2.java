void main(){
    int[] mtx = {3, -2, 0, 7, -4, 5};

    int sum=0;
    for(int x : mtx){
        if(x>0)sum+=x;
    }
    System.out.println("Sum: "+sum);
}