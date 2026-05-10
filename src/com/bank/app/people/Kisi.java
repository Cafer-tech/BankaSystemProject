package com.bank.app.people;

import java.util.Random;
//Kisi isimli bir ata sınıf oluşturduk.
public class Kisi {
	//Sınıfın değişkenlerini tanımladık.
	private String ad;
	private String soyad;
	private String email;
	private int telefonNumarasi;
	//Protected yaparak sadece alt sınıfların kullanmasını sağladık.Static sayesinde 
	//ise r yi kullanacak olan nesnelerin aynı r yi kullanmalarını sağlıyoruz.
	//(RAM den tasarruf)
	protected static final Random r=new java.util.Random();
	
	//Kisi isimli 4 tane parametre alan parametreli constructoru ürettik.
	public Kisi(String ad,String soyad,String email,int telefonNumarasi) {
		this.ad=ad;
		this.soyad=soyad;
		this.email=email;
		this.telefonNumarasi=telefonNumarasi;
	}
	
	//Setter ve getter metodlarını ürettik.Kullanıcının e-mail ve telefon numarasını
	//değiştirebilme ihtimalinden dolayı onların setter metodlarını da ürettik.
	public String getAd() {
		return ad;
	}


	public String getSoyad() {
		return soyad;
	}

	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public int getTelefonNumarasi() {
		return telefonNumarasi;
	}


	public void setTelefonNumarasi(int telefonNumarasi) {
		this.telefonNumarasi = telefonNumarasi;
	}

    //Kullanıcı bilgilerini yazdıran toString() metodunu yazdık.
	public String toString() {
		return ("Adı: "+ad+" "+"Soyadı:"+soyad+"\n"+"Email: "+email+"\n"+
	    "Telefon Numarası: "+telefonNumarasi);
	}

}
