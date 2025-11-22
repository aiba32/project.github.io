public class BankAccount {
    private double amount; // баланс в сомах

    public BankAccount() {
        this.amount = 0.0;
    }

    public double getAmount() {
        return amount;
    }

    public void deposit(double sum) {
        if (sum < 0) {
            System.out.println("Нельзя положить отрицательную сумму.");
            return;
        }
        amount += sum;
        System.out.println("На счёт зачислено: " + sum + " сом. Текущий баланс: " + amount + " сом.");
    }

    // now accepts double to avoid loss of precision
    public void withDraw(double sum) throws LimitException {
        if (sum < 0) {
            System.out.println("Нельзя снять отрицательную сумму.");
            return;
        }
        if (sum > amount) {
            // бросаем исключение и передаём текущий остаток
            throw new LimitException("Недостаточно средств на счёте!", amount);
        }
        amount -= sum;
        System.out.println("Со счёта снято: " + sum + " сом. Остаток: " + amount + " сом.");
    }
}