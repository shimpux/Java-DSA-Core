public class dowhile {
    public static void main(String[] args) {
        int i = 11;
        do { // Runs at least once, even if the condition is false
            System.out.println(i);
            i++;
        } while (i < 11);
    }
}
