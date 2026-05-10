package com.bank.app.people;

import java.util.ArrayList;
//Kisi sınıfından miras alan Banka Personeli sınıfını tanımladık.
public class BankaPersoneli extends Kisi {
	//Benzersiz personel ID leri oluşturmak için kullanılanIdler isminde bir ArrayList
	//ürettik.
	public static ArrayList<Integer> kullanılanIdler=new ArrayList<Integer>();
	
	private String personelID;
	
	//Banka personelinin sorumlu olduğu müşterileri tutan bir ArrayList oluşturduk.
	private ArrayList<Musteri> musteriler;
	
	//4 parametreli banka personeli nesnesi üreten parametreli bir constructor yazdık.
	public BankaPersoneli(String ad,String soyad,String email,int telefonNumarasi) {
		super(ad, soyad, email, telefonNumarasi);
		this.musteriler=new ArrayList<Musteri>();
		this.personelID=benzersizPersonelIDUret();
	}
	
	//GETTER METODLAR
	public String getPersonelID() { 
		return personelID;
		}
    public ArrayList<Musteri> getMusteriler() { 
    	return musteriler;
    	}
	
	//Benzersiz personel ID lerini üreten metodu yazdık.
    private String benzersizPersonelIDUret() {
    	int yeniID=r.nextInt(1000000000)+1000000;
	    while(kullanılanIdler.contains(yeniID)) {
	    	yeniID=r.nextInt(1000000000)+1000000;
	    }
	    kullanılanIdler.add(yeniID);
	  
	    return String.valueOf(yeniID);
    }
    public void musteriEkle(Musteri musteri) {
        this.musteriler.add(musteri);
    }
	//Ata sınıftaki toString() metodunu ezen yeni bir toString() metodu yazdık.
	@Override
	public String toString() {
		return super.toString()+"\nPersonel ID:"+personelID;
	}
}
