import java.util.Arrays;
import java.util.Random;

/**
 * @overview A program that performs the coffee tin game on a
 *    tin of beans and displays results on the standard output.
 *
 */
public class CoffeeTinGame {
    /** Constant value for the green bean */
    private static final char GREEN = 'G';
    /** Constant value for the blue bean */
    private static final char BLUE = 'B';
    /** Constant for removed beans */
    private static final char REMOVED = '-';
    /** The null character */
    private static final char NULL = '\u0000';
    /** Random generator */
    private static final Random RANDOM = new Random();
    /** BeansBag: An extra bag of available beans */
    private static final char[] BeansBag = new char[30];

    static {
        for (int i = 0; i < 10; i++) BeansBag[i] = BLUE;
        for (int i = 10; i < 20; i++) BeansBag[i] = GREEN;
        for (int i = 20; i < 30; i++) BeansBag[i] = REMOVED;
    }

    public static void main(String[] args) {
        char[][] tins = {
                {BLUE, BLUE, BLUE, GREEN, GREEN},
                {BLUE, BLUE, BLUE, GREEN, GREEN, GREEN},
                {GREEN},
                {BLUE},
                {BLUE, GREEN}
        };

        for (char[] tin : tins) {
            int greens = 0;
            for (char bean : tin) {
                if (bean == GREEN) greens++;
            }
            final char last = (greens % 2 == 1) ? GREEN : BLUE;
            System.out.printf("%nTIN (%d Gs): %s %n", greens, Arrays.toString(tin));
            char lastBean = tinGame(tin);
            System.out.printf("tin after: %s %n", Arrays.toString(tin));
            if (lastBean == last) {
                System.out.printf("last bean: %c%n", lastBean);
            } else {
                System.out.printf("Oops, wrong last bean: %c (expected: %c)%n", lastBean, last);
            }
        }
    }

    public static char tinGame(char[] tin) {
        while (hasAtLeastTwoBeans(tin)) {
            char[] twoBeans = takeTwo(tin);
            updateTin(tin, twoBeans[0], twoBeans[1]);
        }
        return anyBean(tin);
    }

    public static int randInt(int n) {
        return RANDOM.nextInt(n);
    }

    public static char takeOne(char[] tin) {
        while (true) {
            int index = randInt(tin.length);
            if (tin[index] != REMOVED) {
                char bean = tin[index];
                tin[index] = REMOVED;
                return bean;
            }
        }
    }

    public static char getBean(char[] beansBag, char beanType) {
        while (true) {
            int index = randInt(beansBag.length);
            if (beansBag[index] == beanType) {
                beansBag[index] = REMOVED;
                return beanType;
            }
        }
    }

    public static void updateTin(char[] tin, char beanOne, char beanTwo) {
        if (beanOne == beanTwo) {
            putIn(tin, getBean(BeansBag, BLUE));
        } else {
            putIn(tin, getBean(BeansBag, GREEN));
        }
    }

    private static boolean hasAtLeastTwoBeans(char[] tin) {
        int count = 0;
        for (char bean : tin) {
            if (bean != REMOVED) count++;
            if (count >= 2) return true;
        }
        return false;
    }

    private static char[] takeTwo(char[] tin) {
        return new char[]{takeOne(tin), takeOne(tin)};
    }

    private static void putIn(char[] tin, char bean) {
        for (int i = 0; i < tin.length; i++) {
            if (tin[i] == REMOVED) {
                tin[i] = bean;
                break;
            }
        }
    }

    private static char anyBean(char[] tin) {
        for (char bean : tin) {
            if (bean != REMOVED) return bean;
        }
        return NULL;
    }
}
