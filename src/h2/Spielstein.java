package h2;

public class Spielstein {
public int currentRow;
public int currentCol;
public Spielbrett brett;

public int getCurrentRow() {
	return currentRow;
}
public void setCurrentRow(int currentRow) {
	this.currentRow = currentRow;
}
public int getCurrentCol() {
	return currentCol;
}
public void setCurrentCol(int currentCol) {
	this.currentCol = currentCol;
}
public Spielbrett getBrett() {
	return brett;
}
public void setBrett(Spielbrett brett) {
	this.brett = brett;
}

public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
  currentRow=indexRow;	
  currentCol=indexCol;
  this.brett=brett;

}

  private boolean movesOut() {
	   Feld feld=brett.getBrett()[currentRow][currentCol];
	   char dir=feld.getDirection();
	   int dim= brett.getDim();
	   
	   switch(dir) {
	   case 'U' :
		   return currentRow-1<0;
	   case 'D' :
		   return currentRow +1 >=dim;
	   case 'L':
		   return currentCol-1<0;
	   case 'R' :
		   return currentCol +1>= dim;
		   default :
			   return false;
	   }
  }

  public void go(int n) {
	 
	  for(int i=0;i <n ;i++) {
		  Feld feld=brett.getBrett()[currentRow][currentCol];  
		  if(feld.isBoese()) {
			  continue;
		  }
		  
		  if(movesOut()) {
			  continue;
		  }
		  
		  switch(feld.getDirection()) {
		   case 'U' :
			    currentRow--;
			    break;
		   case 'D' :
			   currentRow++;
			   break;
		   case 'L':
			   currentCol--;
			   break;
		   case 'R' :
			   currentCol ++;
					   break;
			 
		   } 
	  }
	 
	  
  }

}
