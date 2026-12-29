

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:43:34 PM
 */
public class VendorWallet {

	private Integer walletId;
	private Decimal balance;
	private Decimal totalEarnings;
	public CashoutRequest m_CashoutRequest;

	public VendorWallet(){

	}

	public void finalize() throws Throwable {

	}
	public Decimal calculateBalance(){
		return 0;
	}

	/**
	 * 
	 * @param amount
	 */
	public void recordEarning(Decimal amount){

	}

	/**
	 * 
	 * @param amout
	 */
	public void requestCashout(Decimal amout){

	}
}//end VendorWallet