import java.util.*;

class Account 
{
  private double balance = 10000;
  public synchronized void withdraw(double amount)
  {
    IO.println("Son is Going to withdraw");

    while(amount>this.balance)
    {
      IO.println("Insuficient Balance, Waiting for Deposit ");
      try{
        this.wait();
        IO.println("Got notification...");
      }

      catch(Exception e)
      {
        e.printStackTrace();
      }
    }
    this.balance -=amount;
    IO.println(amount+"amount withdraw successfully, Remaining balance is :"+this.balance);
  }

  public synchronized void deposit(double amount)
  {
    IO.println(" Going for Deposit Money");
    this.balance += amount;
    IO.println("After deposit  " +amount+   "available balance is :"+this.balance);
    notify();
  }
}




public class Main {
    public static void main(String[] args) 
    {
      Account acc = new Account();
      Thread son = new Thread ()
      {
        public void run ()
        {
          acc.withdraw(15000);
        }
      };
      son.start();
      
      Thread dad = new Thread ()
      {
        public void run ()
        {
          acc.deposit(2000);
        }
      };
      dad.start();
      

      try{
        Thread.sleep(1000);
      }
      catch( Exception e)
      {
        e.printStackTrace();
      }

      Thread friend = new Thread()
      {
        public void run()
        {
          acc.deposit(5000);
        }
      };

      friend.start();
    }
}
