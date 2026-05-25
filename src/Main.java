public class Main {
    public static void main(String[] args) {

        Numbers test = new Numbers(2, 10);

        test.sequence();

        test.onlyEven();

        test.onlyOdd();

        test.sequenceWithJump(2);

        test.sequenceWithUnicode(2);

        test.displayRand(10);

        test.displayRandWithUnicode(10);

        test.displayMonths();

        test.displayRandomMonths(10);
    }
}