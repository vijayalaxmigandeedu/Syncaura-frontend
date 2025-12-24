/*
add money 10000
movie 500
popcorn 300
cooldrinks 100
petrol 100
parking 30
biryani 500
cashback 15%
shopping 3000
cashback 10%
icecream 300
*/
class Paytm
{
    public static void main(String[] args)
    {
        double wallet=10000;
        int movie=500;
        int popcorn=300;
        int cooldrinks=100;
        int petrol=100;
        int parking=30;
        int biryani=500;
        double cb1=500 *0.15;
        int shopping=3000;
        double cb2=3000 *0.1;
        int icecream=300;
        wallet=wallet- movie;
        wallet=wallet-popcorn;
        wallet=wallet-cooldrinks;
        wallet=wallet-petrol;
        wallet=wallet-parking;
        wallet=wallet-biryani;
        wallet=wallet+cb1;
        wallet=wallet-shopping;
        wallet=wallet-cb2;
        wallet=wallet-icecream;
        System.out.println("balance +clr Rs "+wallet);

    }
}
