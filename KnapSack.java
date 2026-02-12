package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

class item{
    float profit;
    float size;
    float ratio;

    public item(int p, int s) {
        profit = p;
        size = s;
        ratio = p/s;
    }
}
public class KnapSack {
    public static void main(String[] args) {
        item[] items = {
            new item(30 , 10),
            new item(40 , 50),
            new item(100 , 50),
            new item(80 , 10),
            new item(30 , 40),
            new item(60 , 50),
    };
        float capacity = 200;
        float ans = maxProfit(items , capacity);
        System.out.println("Max profit : "+ ans);
    }

      static float maxProfit(item[] items , float capacity){
          float sum = 0;
          int n = items.length;
          float[] ratio = new float[n];

            for (int i = 0; i < n ; i++) {
                items[i].ratio = (items[i].profit) / (items[i].size);
            }

          Arrays.sort(items, (i1, i2) -> Float.compare(i2.ratio, i1.ratio));

          for (int i = 0; i < items.length; i++) {
              if ( (items[i].size) <= capacity) {
                  sum += items[i].profit;
                  capacity -=items[i].size;
              }
              else{
                  sum += items[i].profit*(capacity/items[i].size);
                  break;
              }
          }
          return sum;
      }
}
