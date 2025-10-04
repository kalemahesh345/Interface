//class loginException extends Exception{
//    public loginException(String massege){
//        super(massege);
//        System.out.println("Soory for Inconvinince");
//    }
//}



public class bank {
    public static void main(String[] args) //throws loginException
    {
//        String username ="dreamsGuider";
//        try{
//        if (username == "dreamsGuider" ){
//            throw new loginException("login succefully");
//        }
//        else {
//            throw new loginException(" Enter Valid  username");
//        }
//        }catch (Exception e) {
//        System.out.println(e.getMessage());
//    }
//        System.out.println("Code sucessfully executed");


        int a[]={32,36,37,64,32,54,67};
        int b[]={12,34,0,14,14,16,};

        for(int i=0;i<a.length;i++){
            try {
                System.out.println(a[i]/b[i]);
            }catch (Exception e){
                System.out.println("This class student dose not allowed in prodeuct");
            }
        }
        System.out.println("All student is read for");


    }
}