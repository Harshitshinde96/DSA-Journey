// import java.util.*;

public class LinearSearch{

    public static int linSearch(String numbers[], String key){
        for(int i =0; i< numbers.length ; i++){
            if(numbers[i].equals(key)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        // int numbers[]= {2, 4, 8, 10, 12, 14, 16, 18, 20};
        String menu[] = {"Dosa", "Idli", "Frooti", "Samosa", "Kachori"};
        // int key = 1;
        String key = "Samosa";

        int indexOfKey = linSearch(menu, key);

        if(indexOfKey== -1 ){
            System.out.println("Key not found!!");
        }else{
            System.out.println("Index of key:- "+indexOfKey);
        }
    }
}