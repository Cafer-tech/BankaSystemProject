package com.bank.app.accounts;

import java.util.ArrayList;
import java.util.Random;

//Müşteriye banka hesabı oluşturan BankaHesabı isimli sınıfı tanımladık.
public class BankaHesabi{
	//Rastgele değerler üreten r isimli bir Random nesnesi ürettik.
	protected static final Random r=new java.util.Random();
	//Banka hesabının değişkenlerini tanımladık.
	private String iban;
	private double bakiye;
	//Benzersiz ibanlar üretmek için daha önce kullanılan ibanları kaydeden 
	//kullanılanIbanlar isminde bir ArrayList ürettik.
	private static ArrayList<String> kullanılanIbanlar=new ArrayList<String>();
	
	//Parametreli BankaHesabı constructorunu yazdık.
	public BankaHesabi(double bakiye) {
		this.bakiye=bakiye;
		this.iban=benzersizIbanÜret();	
	}
	//Bakiye ve iban değişkenlerinin setter ve getter metodlarını yazdık.Fakat iban 
	//değişkeninin sonradan değiştirilemez olması için setter metodunu yazmadık.
	public String getIban() {
		return iban;
	}


	public double getBakiye() {
		return bakiye;
	}

	public void setBakiye(double bakiye) {
		this.bakiye = bakiye;
	}
     
	//Benzersiz ibanlar üreten benzersizIbanÜret isimli metodu yazdık.
	private String benzersizIbanÜret() {
		String yeniIban;
		do {
			StringBuilder str=new StringBuilder("TR");
			for(int i=0;i<24;i++) {
				str.append(r.nextInt(10));
			}
			yeniIban=str.toString();
		}while(kullanılanIbanlar.contains(yeniIban));
		kullanılanIbanlar.add(yeniIban);
		return yeniIban;
		
	}
	//Banka hesap bilgilerini yazdıran toString() metodunu yazdık.
	public String toString() {
		return "IBAN:"+iban+"\n"+"Bakiye:"+bakiye;
	}
}
