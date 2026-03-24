public class Main {
    public static void main(String args[]) {
        int[] num = {4,3,6,2};
        int length = num.length;
        for(int i = 0;i<length-1;i++){
            int min = i;
            for(int z = i + 1;z<length;z++){
                if(num[z]<num[min]){
                    min = z;
                }
                int j = num[min];
                num[min] = num[i];
                num[i] = j;
            }
        }



        for(int iterator: num){
            System.out.print(iterator);
        }
        System.out.println(" ");

        int first = num[0];
        // System.out.println(first);
        // System.out.println(length);
        int i = 0;

        while(i<length){
            int pivot = num[length-1-i];
            // System.out.println(pivot);
            for(int loop = 0; loop < length - 1; loop++){
                if(num[loop] > pivot){
                    int z = num[loop];
                    num[loop] = num[loop+1];
                    num[loop+1] = z;
                }
            }




            i++;
        }

        for(int iterator: num){
            System.out.print(iterator);
        }
    }
}