 class LogicalOperator {

    public static void main(String[] args) {
        
        int age =20;
        boolean hasIdCard=true;

        System.out.println(age>=18 && hasIdCard);
        System.out.println(age>=18 || hasIdCard);
        System.out.println(!hasIdCard);

        // ternory Operator

        int agE=20;
        String res=agE>=18?"adult" : "Minor";
        System.out.println(res);
    }
    
}
