public class Smd {
    public static void main(String[] args) {
        int res = 0;
        var val = true;
        int value_first = 10;
        int value_two = 15;
        for (int i = 0; i < value_first; i++) {
            if (value_first < value_two) {
                value_first++;
                val = false;
            } else {
                val = true;
            }
            res += value_first*2;
        }
        if (res > 64 && res < 1000) {
            System.out.println(res + " - значение выражения");

        }
    }
}
