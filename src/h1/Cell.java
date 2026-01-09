package h1;

public class Cell {
  public int indexRow;
  public int indexCol;
  public boolean alive;
  public int numLivingNeighbors;
  public boolean isAliveNextGen;
  
  public int getIndexRow() {
	  return indexRow;
  }
  public int getIndexCol() {
	  return indexCol;
  }
  public int getNumLivingNeighbors() {
	  return numLivingNeighbors;
  }
  public boolean isAlive() {
	  return alive;
  }
  public boolean isIsAliveNextGen() {
	  return isAliveNextGen;
  }

  public void setIndexRow(int indexRow) {
	this.indexRow=indexRow;  
  }
   public void setIndexCol(int indexCol) {
	  this.indexCol=indexCol;
   }
  public void setNumLivingNeighbors(int numLivingNeighbors) {
	  this.numLivingNeighbors=numLivingNeighbors;
  }
  public void setAlive(boolean alive) {
	  this.alive=alive;
  }  
  public void setIsAliveNextGen(boolean isAliveNextGen) {
	this.isAliveNextGen=isAliveNextGen;  
  }
  
  
  
public Cell(int indexRow, int indexCol, boolean alive) {
  this.indexRow=indexRow;	
  this.indexCol=indexCol;
  this.alive=alive;
}

public Cell(int indexRow, int indexCol) {
  this.indexRow=indexRow;	
  this.indexCol=indexCol;
}

public void countLivingNeighbors(Cell[][] gridArray) {
	numLivingNeighbors=0;
	for(int i=indexRow-1;i<=indexRow+1;i++) {
		for(int j=indexCol-1;j<=indexCol+1;j++) {
			if(i<0 || j<0|| i>=gridArray.length|| j>=gridArray[i].length) {
				continue;
			}
			if(i== indexRow && j==indexCol) {
				continue;
			}
			if(gridArray[i][j].alive) numLivingNeighbors++;
		}
	}
	decideNextStatus();
}

   private void decideNextStatus() {
     if(isAliveNextGen)	{
	if(numLivingNeighbors==2|| numLivingNeighbors==3) {
		isAliveNextGen =true;	
	}else {
		isAliveNextGen=false;
	}
     }else {
	if(numLivingNeighbors ==3) {
		isAliveNextGen =true;
	}else {
		isAliveNextGen	=false;
	}
      }
   }

}
