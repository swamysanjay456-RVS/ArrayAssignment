public class ATMPinValidate {
    static void main(String[] args) {
        int correctpin=4521;
        while(correctpin>0) {
            if(correctpin==1234)
                {
                    System.out.println("Invalid Pin Number 2 attempts remaining");
                    break;
                } else if (correctpin==0000) {
                System.out.println("Invalid Pin Number 1 attempts remaining");
                break;
            } else if (correctpin==4521) {
                System.out.println("Access granted!");
                break;
            }else{
                System.out.println("Card blocked. contact your bank");

            }

        }
        }

    }

