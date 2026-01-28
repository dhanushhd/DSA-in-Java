package org.example;

public class Interview {



    public static void ans() {

        int [] colcost = {2,3,8};
        int[] rowcost = {2,1,3,6};

        int startx = 0;
        int starty = 1;

        int endx = 2;
        int endy = 2;
        int ans = 0;
        // traverse row
        for(int i =startx;i<endx;i++) {
            ans = ans + rowcost[i];
        }

        // travesre column
        for(int j = starty; j<=endy;j++) {
            ans= ans + colcost[j];
        }

        System.out.println(ans
        );

    }

    public static void main(String[] args) {
        ans();
    }




}
