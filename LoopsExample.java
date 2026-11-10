class LoopsExample {

    public static void main(String[] args) {
        
        // initialization
        int i=1;

        // condition 
        while(i<=10){

            System.out.println("Hello World");

            // updation
            i++;
        }

        // find sum of 1 to 5

        int j=1;
        int sum =0;
        while(j<=5){
             sum =sum+j;
            j++;
        }
        System.out.println("total Sum :"+sum);

        // checking even odd 

        int k=1;

        while(k<=10){
            if(k%2==0){
                System.out.println("k :"+ k + "is even");
                
            }else{
                System.out.println("k :"+ k + "is odd");
            }
            k++;
        }


        // multiplication using while loop

        int num =5;
        int m=1;
        
        while(m<=10){
            System.out.println(num+" X "+m+" ="+(num*m));
            m++;
        }
    }
    
}
