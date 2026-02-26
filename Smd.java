public class Smd {
    public static void main(String[] args) {
        boolean val = true;
        int value_first = 10;
        int value_two = 15;
        if (value_first < value_two) {
            value_first++;
            val = false;
        } else {
            System.out.println("value_first > value_two");
        }
    }
}
