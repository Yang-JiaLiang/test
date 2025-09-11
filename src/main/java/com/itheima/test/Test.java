package com.itheima.test;

public class Test {
    public static void main(String[] args) {
        int  arr[][] = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
                };

        System.out.println(minPath(arr));
    }
    public static int minPath(int[][] arr) {
        if(arr.length ==0 || arr ==null) {
            return 0;
        }

        int m =arr.length;
        int n =arr[0].length;
        int[][] dp =new  int [m][n];

        dp[0][0] =arr[0][0];

        // 第一列
        for(int i=1;i<m;i++) {
            dp[i][0] =dp[i-1][0] +arr[i][0];
        }

        // 第一行
        for (int j =1;j<n;j++) {
            dp[0][j] =dp[0][j-1] +arr[0][j];
        }

        for (int i =1;i<m;i++) {
            for(int j=1;j<n;j++) {
                dp[i][j] =Math.min(dp[i-1][j],dp[i][j-1])+ arr[i][j];
            }
        }
        return dp[m-1][n-1];

    }
}
