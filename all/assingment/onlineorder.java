//class InvalidQuantityException extends Exception{
//    public InvalidQuantityException (String meassge){
//        super(meassge);
//    }
//}
//class order{
//    public void placorder(int quantity)throws InvalidQuantityException{
//        if(quantity < 1 || quantity < 10){
//            throw new InvalidQuantityException("quantity must be between 1 and 10");
//        }
//        else {
//            System.out.println("order placed for quantity: "+quantity);
//        }
//    }
//}
//
//
//
//public class onlineorder {
//    public static void main(String[] args){
//        order o=new order();
//        try {
//            o.placorder(10);
//        }catch (InvalidQuantityException e){
//            System.out.println("order error:"+e.getMessage());
//        }
//    }
//}
