

public class Validparanthethis {
    public static void main(String args[]){

        String s="(}";
        System.out.println(validparanthethis(s));
    }
    public static boolean validparanthethis(String s){
        while (true){
            if (s.contains("()")){
                s=s.replace("()","");
            }
            else if (s.contains("{}")) {
                s=s.replace("{}","");
            }
            else if (s.contains("[]")) {
                s=s.replace("[]","");

            }
            else {
                return s.isEmpty();
            }
        }
    }
}
