package com.bank.app.main;

import com.bank.app.service.BankaService;
import com.bank.app.people.*;
import com.bank.app.accounts.*;
import com.bank.app.cards.*;

public class Main {
	public static void main(String[] args) {
		BankaService servis = new BankaService();
        
		//Personel oluşturduk.
		BankaPersoneli personel = servis.personelEkle("Fatih", "EROĞLU", 
				"fatiheroglu1453@banka.com", 85795);
		//Müşteri oluşturduk.
		Musteri m = servis.yeniMusteriEkle(personel, "Kasım", "DOĞAN", 
				"kasımdogan@gmail.com", 5554433);
		System.out.println("\nMüşteri Bilgileri:\n" + m.toString());

		//Hesap açma işlemlerini yapıyoruz.
		System.out.println("\nHesap işlemleri:");
		servis.bankaHesapEkle(m, "Vadesiz");
		servis.bankaHesapEkle(m, "Yatirim");
		
		VadesizHesap vh = (VadesizHesap) m.getHesaplar().get(0);
		YatirimHesabi yh = (YatirimHesabi) m.getHesaplar().get(1);
		System.out.println("Açılan Hesaplar:\n"+vh.toString()+"\n"+yh.toString());

		//Vadesiz hesaba para yatırıyoruz.
		System.out.println("\nPara yatırma");
		System.out.print("Yatırılacak miktarı giriniz:"); 
		double miktar = 5000;
		// Para yatırma metodunu çağırdık.
		servis.paraYatir(vh, miktar);
		System.out.println("Güncel Durum:\n" + vh.toString());

		//Para transferi yapıyoruz.
		System.out.println("\nTransfer İşlemi:");
		System.out.println("Transfer etmek istediğiniz miktarı giriniz:"); 
		double tMiktar = 1250;
		
		servis.transferYap(vh, yh, tMiktar);
		System.out.println(vh.toString());
		System.out.println(yh.toString());

		//Müşteriye kredi kartı oluşturuyoruz.
		System.out.println("\nKredi Kartı Oluşturma:");
		System.out.print("Kredi kartı limiti giriniz:"); 
		double limit = 3000;
		// Kredi kartı ekleyen metodu çağırdık.
		servis.musteriyeKrediKartiEkle(m, limit);
		KrediKarti kart = m.getKrediKartlari().get(0);
		System.out.println(kart.toString());

		//Kredi kartının borcunu ödüyoruz.
		System.out.println("\nBorç Ödeme İşlemi:");
		kart.setGuncelBorc(200); 
		//Test için borç atadık.
		System.out.println("\nKartın güncel borcu: " + kart.getGuncelBorc());
		System.out.println("Ödenecek miktar: "); 
		double borcMiktar = 1000;
		//Kredi kartı borcu ödeyen metodu çağırdık.
		servis.krediKartiBorcuOde(vh, kart, borcMiktar);
		System.out.println("\nGüncel Bakiye: " + vh.getBakiye());
		System.out.println("Ödeme Sonrası Kart:\n" + kart.toString());

		//Hesap Silme İşlemi
		System.out.println("\nHesap Silme İşlemi:");
		servis.hesapSil(m, yh);
		
	}
}