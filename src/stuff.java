public class stuff {
    static void prntmtx(int[] mtx){
        for(int x : mtx){
            System.out.print(x+" ");
        }
        System.out.println();
    }
    static void prntmtx(int[][] mtx){
        for (int[] x : mtx){
            for (int y : x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
