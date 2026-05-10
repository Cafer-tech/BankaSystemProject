package com.bank.app.people;

import java.util.ArrayList;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
//Kisi sınıfından miras alan Musteri sınıfını tanımladık.
public class Musteri extends Kisi {
	private String musteriNumarasi;
	
	//Müşterinin banka hesaplarını, BankaHesabı nesnelerini tutan hesaplar adında bir 
	//ArrayList tanımladık.
	private ArrayList<BankaHesabi> hesaplar;
	
	//Müşterinin kredi kartlarını, KrediKarti nesnelerini tutan krediKartlari adında bir 
	//ArrayList tanımladık.
	private ArrayList<KrediKarti> krediKartlari;
	
	//Benzersiz müşteri numaraları üretmek için daha önce kullanılan müşteri numaralarını
	//tutan bir ArrayList tanımladık.
	private static ArrayList<Integer> kullanılanMüşteriNumaraları=new ArrayList<Integer>();
	
	
	//Parametreli Musteri nesnesini üreten constructoru yazdık.
	public Musteri(String ad,String soyad,String email,int telefonNumarasi) {
		super(ad, soyad, email, telefonNumarasi);
		this.hesaplar=new ArrayList<BankaHesabi>();
		this.krediKartlari=new ArrayList<KrediKarti>();
		this.musteriNumarasi=benzersizMüsteriNumarasiUret();
	}
	
	//GETTER METODLARI
	public String getMusteriNumarasi() {
		return musteriNumarasi;
	}

	public ArrayList<BankaHesabi> getHesaplar() {
		return hesaplar;
	}

	public ArrayList<KrediKarti> getKrediKartlari() {
		return krediKartlari;
	}

	//Müşteriye Vadesiz ve Yatırım hesabı  ekleyen hesapEkle metodunu yazdık.
	public void hesapEkle(String hesapTürü) {
		if(hesapTürü.equals("Vadesiz")) {
			hesaplar.add(new VadesizHesap(0));
		}
		else if(hesapTürü.equals("Yatirim")) {
			hesaplar.add(new YatirimHesabi(0));
		}
		else {
			System.out.println("Lütfen geçerli bir hesap türü giriniz.");
		}
	}
	//Müşteriye kredi kartı ekleyen krediKartiEkle isimli metodu yazdık.
    public void krediKartiEkle(double limit) {
    	krediKartlari.add(new KrediKarti(limit, 0));
	
    }
    //Müşterinin silmek istediği banka  hesabını silen hesapSil isimli metodu yazdık.
    //Fakat müşterinin hesabında para varsa bu parayı çekmesini veya başka bir yere 
    //aktarmasını istiyoruz.
    public void hesapSil(BankaHesabi hesap) {
		if(hesap.getBakiye()>0) {
			System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
		}
		else {
			hesaplar.remove(hesap);
			System.out.println("Hesabınız silindi.");
		}
	}
    //Müşterinin silmek istediği kredi kartını silen krediKartiSil isimli metodu yazdık.
    //Fakat kredi kartının ödenmemiş borcu varsa müşteriden önce onu ödemesini istiyoruz.
    public void krediKartiSil(KrediKarti kart) {
    	if(kart.getGuncelBorc()>0) {
    		System.out.println("Lütfen öncelikle ödenmemiş borcunuzu ödeyiniz.");
    	}
    	else {
			krediKartlari.remove(kart);
		}
    }
    //Benzersiz müşteri numaraları üreten metodu yazdık.
    private String benzersizMüsteriNumarasiUret() {
    	int yeniMüşteriNumarasi=r.nextInt(1000000000)+1000000;
	    while(kullanılanMüşteriNumaraları.contains(yeniMüşteriNumarasi)) {
	    	yeniMüşteriNumarasi=r.nextInt(1000000000)+1000000;
	    }
	    kullanılanMüşteriNumaraları.add(yeniMüşteriNumarasi);
	  
	    return String.valueOf(yeniMüşteriNumarasi);
    }
    //Ata sınıftaki toString() metodunu ezen yeni bir toString() metodunu tanımladık.
    @Override
    public String toString() {
    	return super.toString()+"\nMüşteri Numarası:"+musteriNumarasi;
    }
}