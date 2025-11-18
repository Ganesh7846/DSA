public class ShortestDist {
    public static float shortestDist(String str){
        int x=0,y=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == 'E'){
                x++;
            }else if(str.charAt(i) == 'W') {
                x--;
            }else if(str.charAt(i) == 'S') {
                y--;
            }else{
                y++;
            }
        }
        float res =(float)Math.sqrt(x*x+y*y);   
        return res;     
    }
    public static void main(String[] args) {
        String str = "WNEENESENNN";
        System.out.println(shortestDist(str));
    }
}
