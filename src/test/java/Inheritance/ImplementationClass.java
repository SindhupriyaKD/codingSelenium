package Inheritance;

public class ImplementationClass
{
    public static void main(String[] args)
    {
        Payment card =new Card();
        Payment upi =new UPI();
        card.pay();
        upi.pay();
    }
}
