package com.bank.app.service;

import com.bank.app.people.*;
import com.bank.app.accounts.*;
import com.bank.app.cards.*;
import java.util.ArrayList;

// Banka işlemlerinin iş mantığını yöneten BankaService isminde sınıf oluşturduk.
public class BankaService {
    // Bankadaki personelleri tutan bir ArrayList oluşturduk.
    private ArrayList<BankaPersoneli> personeller;
    
    //BankaService nesnesi ürettik.
    public BankaService() {
        this.personeller = new ArrayList<>();
    }

    // Sisteme yeni bir banka personeli ekleyen metodu yazdık.
    public BankaPersoneli personelEkle(String ad, String soyad, String email, int tel) {
        BankaPersoneli yeniPersonel = new BankaPersoneli(ad, soyad, email, tel);
        personeller.add(yeniPersonel);
        return yeniPersonel;
    }

    // Belirli bir personele yeni bir müşteri atayan metodu yazdık.
    public Musteri yeniMusteriEkle(BankaPersoneli personel, String ad, String soyad, String email, int tel) {
        Musteri yeniMusteri = new Musteri(ad, soyad, email, tel);
        personel.musteriEkle(yeniMusteri);
        return yeniMusteri;
    }

    // Müşteriye hesap açan metodu yazdık.
    public void bankaHesapEkle(Musteri musteri, String hesapTuru) {
        musteri.hesapEkle(hesapTuru);
    }
    
    // Müşterinin silmek isteği hesabı silen metodu yazdık.
    public void hesapSil(Musteri musteri, BankaHesabi hesap) {
        musteri.hesapSil(hesap);
    }

    // Müşteriye kredi kartı tanımlayan metodu yazdık.
    public void musteriyeKrediKartiEkle(Musteri musteri, double limit) {
        musteri.krediKartiEkle(limit);
    }
    
 // Müşterinin kredi kartını silen metodu yazdık.
    public void krediKartiSil(Musteri musteri, KrediKarti kart) {
        musteri.krediKartiSil(kart);
    }
   
 // Kredi kartının borcunu ödeyen metodu yazdık.
    public void krediKartiBorcuOde(VadesizHesap hesap, KrediKarti kart, double miktar) {
        hesap.krediKartiBorcuOdeme(kart, miktar);
    }

    // Bir hesaba para yatırmayı sağlayan metodu yazdık.
    public void paraYatir(BankaHesabi hesap, double miktar) {
        if (hesap instanceof YatirimHesabi) {
            ((YatirimHesabi) hesap).paraEkle(miktar);
        } else {
            hesap.setBakiye(hesap.getBakiye() + miktar);
        }
    }

    // Vadesiz hesabı kullanarak para transferi işlemini başlatan metodu yazdık.
    public void transferYap(VadesizHesap gonderen, BankaHesabi alici, double miktar) {
        gonderen.paraTransferi(alici, gonderen, miktar);
    }

    // Tüm personelleri listelemek için kullanılan metodu yazdık.
    public ArrayList<BankaPersoneli> getPersoneller() {
        return personeller;
    }

}