/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-27
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      int[] freq=new int[256];
      for (int i=0;i<s.length();i++)
      {
          char ch=s.charAt(i);
          if (ch!=' '){
            
            freq[ch]++;
          }
      }
      int max=0;
      char result=' ';
      for (int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch!=' '&&freq[ch]>max)
        {
          max=freq[ch];
          result=ch;
          
        }
      }
      System.out.println(result+":"+max);
    }
}
