package vezbe;

public class Auto {
	
	private int brzina;
	private String marka;
	private boolean ukljucen;
	
	public int getBrzina() {
		return brzina;
	}
	
	public String getMarka() {
		return marka;
		
	}
	
	public boolean isUkljucen() {
		return ukljucen;
	}
	
	
	public void setBrzina (int brzina) {
		this.brzina = brzina;
	}
	
	public void setMarka (String marka) {
		this.marka = marka;
	}
	
	public void isUkljucen (boolean ukljucen) {
		this.ukljucen = ukljucen;
	}
	
	
	
	public void ubrzaj (int brzina) {
		if (this.ukljucen) {
			this.brzina += brzina;
		}
	}	
		
	public void stani() {
		if (this.ukljucen) {
			if (this.brzina <50) {
				System.out.println("Auto ce se zaustaviti za 4 sekunde");
			}
			else if (this.brzina >= 50 && this.brzina <= 100) { 
				System.out.println ("Auto ce se zaustaviti za 8 sekundi");
			}
			
			else  {
				System.out.println ("Auto ce se zaustaviti za 12 sekundi");
			}
		}
		
	}
	
	public void oAutu() {
		System.out.println("Maka automobila" + "this.marka");
		
		if (this.ukljucen) {
			System.out.println ("Auto je ukljucen" , "Trenutna brzina" + this.brzina);
			
		}

		
		}

}
