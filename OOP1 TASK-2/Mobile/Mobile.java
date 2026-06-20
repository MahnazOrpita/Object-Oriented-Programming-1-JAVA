public class Mobile 
{
    private String mobileOwnerName;
    private String mobileNumber;
    private double mobileBalance;
    private String mobileOSName;
    private boolean lock;

    public Mobile()
	{
        // Default constructor
    }

    public Mobile(String mobileOwnerName, String mobileNumber, double mobileBalance, String mobileOSName)
	{
        this.mobileOwnerName = mobileOwnerName;
        this.mobileNumber = mobileNumber;
        this.mobileBalance = mobileBalance;
        this.mobileOSName = mobileOSName;
        this.lock = false; // By default, the phone is unlocked
    }

    public String getMobileOwnerName() 
	{
        return mobileOwnerName;
    }

    public void setMobileOwnerName(String mobileOwnerName)
	{
        this.mobileOwnerName = mobileOwnerName;
    }

    public String getMobileNumber()
	{
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber)
	{
        this.mobileNumber = mobileNumber;
    }

    public double getMobileBalance()
	{
        return mobileBalance;
    }

    public void setMobileBalance(double mobileBalance)
	{
        this.mobileBalance = mobileBalance;
    }

    public String getMobileOSName() 
	{
        return mobileOSName;
    }

    public void setMobileOSName(String mobileOSName) 
	{
        this.mobileOSName = mobileOSName;
    }

    public boolean isLock() 
	{
        return lock;
    }

    public void setLock(boolean lock) 
	{
        this.lock = lock;
    }

    public void ShowInfo() 
	{
        System.out.println("Mobile Owner: " + mobileOwnerName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Mobile Balance: " + mobileBalance + " taka");
        System.out.println("Mobile OS: " + mobileOSName);
        System.out.println("Phone Lock: " + (lock ? "Locked" : "Unlocked"));
    }

    public void Recharge(int amount) 
	{
        if (!lock)
			{
            mobileBalance += amount;
            System.out.println("Recharged " + amount + " taka. New balance: " + mobileBalance + " taka");
        } 
		else
		{
            System.out.println("Phone is locked. Unlock it to recharge.");
        }
    }

    public void CallSomeone(int timeDuration)
	{
        if (!lock)
			{
            double cost = timeDuration * 0.5;
            if (mobileBalance >= cost)
				{
                mobileBalance -= cost;
                System.out.println("Call cost: " + cost + " taka. New balance: " + mobileBalance + " taka");
                }
				else
					{
                     System.out.println("Insufficient balance to make the call.");
                    }
        } 
		else 
		{
            System.out.println("Phone is locked. Unlock it to make a call.");
        }
    }

   
}
