public class LotteryNumberAnalyzer {
    public class LotteryAnalyzer {
        public static void main(String[] args) {
            String[] winningNumbers = {"12-34-56-78-90", "33-44-11-66-22", "01-02-03-04-05"};

            double highestAvg = 0;
            String bestTicket = "";

            for (String ticket : winningNumbers) {
                System.out.println("Analyzing: " + ticket);
                String digitsOnly = ticket.replace("-", "");
                int[] numbers = new int[digitsOnly.length()];
                int sum = 0;

                for (int i = 0; i < digitsOnly.length(); i++) {
                    numbers[i] = Character.getNumericValue(digitsOnly.charAt(i));
                    sum += numbers[i];
                }

                double avg = (double) sum / numbers.length;
                System.out.println("Digit Sum: " + sum + ", Digit Average: " + avg);

                if (avg > highestAvg) {
                    highestAvg = avg;
                    bestTicket = ticket;
                }
            }

            System.out.println("The winning number with the highest average is: " + bestTicket + " with an average of " + highestAvg);
        }
    }

}
