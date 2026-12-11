package util;

import java.util.Scanner;

public class CoinAcceptor implements PaymentAcceptor {
  private int amount;

  public CoinAcceptor(int amount) {
    this.amount = amount;
  }

  @Override
    public int getAmount() {
        return amount;
    }

  @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void topUp() {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Введите сумму монет: ");
      int add = scanner.nextInt();
      if (add > 0) {
        amount += add;
        System.out.println("Баланс пополнен на " + add);
      } else {
        System.out.println("Сумма должна быть больше 0");
      }
  }
}
