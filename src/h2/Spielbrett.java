package h2;

public class Spielbrett {
public Feld[][] brett;
public int dim;

  public Feld[][] getBrett(){
	return brett;
  }
  public void setBrett(Feld[][] brett) {
	  this.brett=brett;
  }
  
  public int getDim() {
	  return dim;
  }
  public void setDim(int dim) {
	  this.dim=dim;
  }
  
  public Spielbrett(int dim) {
	this.dim=dim;  
	brett= new Feld[dim][dim];
  }
  
  
  
  
  
  
}
