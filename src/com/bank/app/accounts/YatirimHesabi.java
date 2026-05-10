package com.bank.app.accounts;

//BankaHesabı sınıfından miras alan YatirimHesabı sınıfını yazdık.
public class YatirimHesabi extends BankaHesabi {
	private String hesapTürü="Yatirim";
	
	public String getHesapTürü() {
		return hesapTürü;
	}

	//YatirimHesabi üreten constructoru tanımladık.
	public YatirimHesabi(double bakiye) {
		super(bakiye);
	}
	//Hesaba para ekleyen metodu tanımladık.
	public void paraEkle(double miktar) {
		if(miktar>0) {
			setBakiye(getBakiye()+miktar);
		}
		else {
			System.out.println("Para eklenecek geçerli bir miktar giriniz.");
		}
	}
	//Hesaptan para çekmemizi sağlayan paraCek metodunu yazdık.
	public void paraCek(double miktar) {
		if(miktar<=getBakiye()) {
			setBakiye(getBakiye()-miktar);
		}
		else {
			System.out.println("Çekilecek para bakiyeden fazla olamaz.");
		}
	}
	//Ata sınıftaki toString() metodunu ezdik.
	@Override
	public String toString() {
		return "Hesap Türü:"+hesapTürü+"\n"+super.toString();
	}

}
