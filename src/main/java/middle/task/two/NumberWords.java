package middle.task.two;

public final class NumberWords {
    private static final String[] SMALL = {
            "", "один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять",
            "десять", "одиннадцать", "двенадцать", "тринадцать", "четырнадцать", "пятнадцать",
            "шестнадцать", "семнадцать", "восемнадцать", "девятнадцать"
    };
    private static final String[] TENS = {
            "", "", "двадцать", "тридцать", "сорок", "пятьдесят",
            "шестьдесят", "семьдесят", "восемьдесят", "девяносто"
    };

    private NumberWords() {
    }

    public static String spell(int number) {
        if (number < 1 || number > 100) {
            throw new IllegalArgumentException("Число должно быть от 1 до 100.");
        }
        if (number == 100) {
            return "сто";
        }
        if (number < 20) {
            return SMALL[number];
        }
        int units = number % 10;
        String tens = TENS[number / 10];
        return units == 0 ? tens : tens + " " + SMALL[units];
    }
}
