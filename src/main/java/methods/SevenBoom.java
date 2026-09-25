package methods;

    public class SevenBoom {

        public static String sevenBoom(int[] numbers) {

            for (int number : numbers) { //goes through every value in the numbers array and assigns it to the variable number

                if (String.valueOf(number).contains("7")) {
                    return "BOOOOOOM!!!!";
                }
            }

            return "No boom here :/"; //no boom
        }
    }