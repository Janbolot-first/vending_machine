package util;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor {
  private int amount;

  public CardAcceptor(int amount) {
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
      System.out.print("Введите номер карты: ");
        String cardNumber = scanner.nextLine();
        System.out.print("Введите одноразовый пароль: ");
        String code = scanner.nextLine();
        System.out.print("Введите сумму: ");
      int add = scanner.nextInt();

      if (!cardNumber.isEmpty() && !code.isEmpty() && add > 0) {
        amount += add;
        System.out.println("Карта принята, баланс пополнен на " + add);
      } else {
        System.out.println("404 / Ошибка ввода данных");
      }
  }
}
