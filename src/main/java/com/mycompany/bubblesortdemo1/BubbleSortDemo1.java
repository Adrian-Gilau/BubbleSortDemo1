/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bubblesortdemo1;

/**
 *
 * @author User
 */
public class BubbleSortDemo1 {

    public static void main(String[] args) {
       
        // Create an array containing product prices
        int[] prices = {80, 50, 30, 90, 10};
        
        System.out.println("Prices before sorting:");
        
        for (int price:prices)
        {
            System.out.println("R" + price + "");
            
        }
        
        // The outer loop controls how many sorting passes are made
        for (int pass=0; pass < prices.length -1; pass++)
        {
              boolean swapped = false; // This variable records whether a swap happened during the current pass
              
              // inner loop compares neighbouring values
              for(int index=0; index < prices.length - pass - 1; index++)
              {
                  // single selection: price[index] is the current value
                  // prices[index + 1] is the next value
                  if (prices[index] > prices[index + 1])
                  {
                      int temp = prices[index]; // store the current value temporarily
                      prices[index] = prices[index+1];
                      prices[index+1] = temp;
                      swapped = true; // record the swap
                  }
              }
              // Display the output after sorting
              //System.out.println("Prices after sorting:");
              //for (int price:prices)
              //{
              //    System.out.println("R" + price + "");
              //}
              
        }
        // Display the output after sorting
              System.out.println("Prices after sorting:");
              for (int price:prices)
              {
                  System.out.println("R" + price + "");
              }
    }
}
