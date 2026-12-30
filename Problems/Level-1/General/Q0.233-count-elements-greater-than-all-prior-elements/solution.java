/**
 * Problem: Q0.233 - Count Elements Greater Than All Prior Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int[] a=new int[n];
      for(int i=0;i<n;i++)
        {
          a[i]=sc.nextInt();
        }
      int count=1;
      for (int i=1;i<n;i++)
        {
          int flag=1;

          for(int j=0;j<i;j++)
            {
              if(a[i]<=a[j])
              {
                flag=0;
              }
            }
            if (flag==1){
              count++;
            }
          
        }
      System.out.println(count);
    }
}
