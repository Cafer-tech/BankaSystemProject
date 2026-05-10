package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

//VadesizHesap sınıfı ürettik.
public class VadesizHesap extends BankaHesabi {
	private String hesapTürü="Vadesiz";
	
	public String getHesapTürü() {
		return hesapTürü;
	}
	
	//Parametreli VadesizHesap constructorunu yazdık.
	public VadesizHesap(double bakiye) {
		super(bakiye);
	}
	//Para transferi gerçekleştirmemizi sağlayan alıcı hesap, gönderen hesap bilgilerini
	//ve gönderilecek para miktarını isteyen metodu yazdık.
	public void paraTransferi(BankaHesabi aliciHesap,BankaHesabi gönderenHesap,
			double miktar) {
		if(miktar<=gönderenHesap.getBakiye()) {
			aliciHesap.setBakiye(aliciHesap.getBakiye()+miktar);
			gönderenHesap.setBakiye(gönderenHesap.getBakiye()-miktar);
		}
		else {
			System.out.println("Yetersiz bakiye! Transfer etmek istediğiniz miktar"
					+ " bakiyeden fazla olamaz.");
		}
	}
	
	//Kredi kartı borcunu ödeyen, kart nesnesini ve ödenecek miktar bilgilerini 
	//alan iki parametreli metodu yazdık.
	public void krediKartiBorcuOdeme(KrediKarti kart,double miktar) {
		if(miktar<=getBakiye()&&miktar<=kart.getGuncelBorc()) {
			setBakiye(getBakiye()-miktar);
			kart.setGuncelBorc(kart.getGuncelBorc()-miktar);
			kart.setKullanilabilirLimit(kart.getKullanilabilirLimit()+miktar);
		}
		else if(miktar>getBakiye()&&miktar>kart.getGuncelBorc()) {
			System.out.println("Girilen miktar kartın bakiyesinden ve güncel borç "
					+ "miktarından fazladır.");
		}
		else if(miktar>getBakiye()) {
			System.out.println("Yetersiz bakiye.");
		}
		else {
			System.out.println("Ödenecek miktar güncel borçtan fazla olamaz.");
		}
	}
	//Ata sınıftaki toString() metodunu ezdik.
	@Override
	public String toString() {
		return "Hesap Türü:"+hesapTürü+"\n"+super.toString();
	}
	

}
