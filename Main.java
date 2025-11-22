// Main.java
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Положить 20000 сом
        account.deposit(20000);

        // Пытаться снимать по 6000 сом, пока не останется
        while (true) {
            try {
                account.withDraw(6000);
            } catch (LimitException e) {
                // Если попытка снять больше чем есть — e.getRemainingAmount() даст остаток
                System.out.println("Ошибка: " + e.getMessage());
                double remaining = e.getRemainingAmount();
                if (remaining > 0) {
                    System.out.println("Снимаем остаток: " + remaining + " сом.");
                    try {
                        account.withDraw(remaining); // сейчас should pass
                    } catch (LimitException ex) {
                        // на практике сюда не попадём, но обработка оставлена из соображений безопасности
                        System.out.println("Не удалось снять остаток: " + ex.getMessage());
                    }
                } else {
                    System.out.println("Остаток равен нулю, ничего не снимаем.");
                }
                System.out.println("Баланс теперь: " + account.getAmount() + " сом.");
                System.out.println("Операции завершены.");
                break; // выйти из бесконечного цикла
            }
        }
    }
}