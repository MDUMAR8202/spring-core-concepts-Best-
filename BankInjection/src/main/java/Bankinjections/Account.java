package Bankinjections;

import org.springframework.beans.factory.annotation.Autowired;

public class Account {

	public void open() {
		System.out.println("Account is open");
	}
}
class Bank{
	private Account account;
	void block() {
		account.open();
		System.out.println("Bank Account is blocked");
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}

}
