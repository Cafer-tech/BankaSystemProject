package com.bank.app.cards;

import java.util.ArrayList;
import java.util.Random;
//KrediKarti isminde sınıfı tanımladık.
public class KrediKarti{
	//Değişkenleri tanımladık.
	protected static Random r=new java.util.Random();
	private String kartNumarasi;
	private double limit;
	private double guncelBorc;
	private double kullanilabilirLimit;
	private static ArrayList<String> benzersizNumaralar=new ArrayList<String>();
	
	//GETTER ve SETTER METODLARI
	
	public double getLimit() {
		return limit;
	}
	public String getKartNumarasi() {
		return kartNumarasi;
	}
	public void setLimit(double limit) {
		this.limit = limit;
	}
	public double getGuncelBorc() {
		return guncelBorc;
	}
	public void setGuncelBorc(double guncelBorc) {
		this.guncelBorc = guncelBorc;
	}
	public double getKullanilabilirLimit() {
		return kullanilabilirLimit;
	}
	public void setKullanilabilirLimit(double kullanilabilirLimit) {
		this.kullanilabilirLimit = kullanilabilirLimit;
	}
	
	//KrediKarti constructorunu yazdık.
	public KrediKarti(double limit,double guncelBorc) {
		this.limit=limit;
		this.guncelBorc=guncelBorc;
		this.kartNumarasi=benzersizKrediKartNumarası();
		this.kullanilabilirLimit=limit-guncelBorc;
	}

	//Benzersiz kart numaraları üreten metodu yazdık.
	public String benzersizKrediKartNumarası() {
		String yeniNumara;
		do {
			StringBuilder str=new StringBuilder();
			for(int i=0;i<16;i++) {
				str.append(r.nextInt(10));	
			}
			yeniNumara=str.toString();
		}while(benzersizNumaralar.contains(yeniNumara));
		benzersizNumaralar.add(yeniNumara);
		return yeniNumara;
	}
	//Kredi Kart bilgilerini yazdıran toString() metodunu yazdık.
	public String toString() {
		return "Kart numarası:"+kartNumarasi+"\nKart Limiti:"+limit+"\nGüncelBorç:"+
	guncelBorc+"\nKullanılabilir Limit:"+kullanilabilirLimit;
	}

}
