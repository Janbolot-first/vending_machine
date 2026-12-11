package util;

public interface PaymentAcceptor {
  int getAmount();
  void setAmount(int amount);
  void topUp();
}
