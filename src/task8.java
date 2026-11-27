void main(){
    int[] mtx = {18,20,22,19,21,24,16};
    System.out.println();

    double avg=0;
    int above=0;

    for(int x : mtx){
        avg+=x;
    }
    avg/=mtx.length;
    for(int x : mtx){
        if(x>avg)above++;
    }

    System.out.println("Average: "+avg+"; above: "+above);
}