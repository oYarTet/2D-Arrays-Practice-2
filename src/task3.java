void main(){
    int[] mtx = {9,10,17,25,20,3,11,30};

    int cnt=0;
    for(int x : mtx){
        if (x>=10 && x<=20){
            cnt++;
        }
    }

    System.out.println("Count: " +  cnt);
}