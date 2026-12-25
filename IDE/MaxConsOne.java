public class MaxConsOne {
    public static void main(String[] args) {
         int count = 0;
         int max = 0; // pointer so that we can track the no of maxm cons 1s
          

         {
            for (int i = 0; i < args.length; i++) {
             if (args[i].equals("1")) { // agar 1 aa gya to increase kr doo
                
                    count++;
                    if (count > max) { 
                        max = count;
        }
                } else {
               count = 0;
                }
      }
         }
         System.out.println(max);
    }
}
