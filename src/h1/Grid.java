package h1;

public class Grid {
	public Cell[][] gridArray;
	public int aliveCount;
	
	public Cell[][] getGridArray(){
	return gridArray;	
	}
	
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray=gridArray;
	}

	public Grid(Cell[] cells, int gridRows, int gridCols) {
		gridArray=new Cell[gridRows][gridCols];
		for(int i=0;i<gridRows;i++ ) {
			for(int j=0; j<gridCols;j++) {
				gridArray[i][j]= new Cell(i,j,false);
			}
		}
		for(int i=0; i<cells.length;i++) {
			if(cells[i].indexRow<gridRows && cells[i].indexCol<gridCols) {
				gridArray[cells[i].indexRow][cells[i].indexCol].alive=true; 
			}
		}
	}
	
	public void computeNextGen(){
	 Cell[][]	dummyArray=new Cell[gridArray.length][gridArray[0].length];
	 
	 for(int i=0;i<gridArray.length;i++ ) {
			for(int j=0; j<gridArray[i].length;j++) {
				 aliveCount=0;
				for(int k=-1; k<2; k++) {
					if(k+i>=0 && k+i<gridArray.length) {
						if(k!=0) {
						  if(gridArray[k+i][j].alive) aliveCount++;	
						}
						if(j-1>=0) {
						  if(gridArray[k+i][j-1].alive) aliveCount++;  
						}
		                 if(j+1<gridArray[i].length ) {
		                	 if(gridArray[k+i][j+1].alive) aliveCount++;	  
						}	
					}
					
				}
			  if(gridArray[i][j].alive )	{
				 if(aliveCount>3 || aliveCount<2) {
					dummyArray[i][j]= new Cell(i,j,false);
					
				 }else {
					 dummyArray[i][j]= new Cell(i,j,true); 
				 }
			  }else {
				  if(aliveCount==3) {
						dummyArray[i][j]= new Cell(i,j,true);
						
					 }else {
						 dummyArray[i][j]= new Cell(i,j,false); 
					 }  
			  }
			}
		
		
	    }
	 gridArray=dummyArray;
	}
	
	public void computeGeneration(int n) {
		 Cell[][]	dummyArray=new Cell[gridArray.length-1][gridArray[0].length];
		for(int l=0;l<n;l++) {
			for(int i=0;i<gridArray.length;i++ ) {
				for(int j=0; j<gridArray[i].length;j++) {
					 aliveCount=0;
					for(int k=-1; k<2; k++) {
						if(k+i>=0 && k+i<gridArray.length) {
							if(k!=0) {
							  if(gridArray[k+i][j].alive) aliveCount++;	
							}
							if(j-1>=0) {
							  if(gridArray[k+i][j-1].alive) aliveCount++;  
							}
			                 if(j+1<gridArray[0].length) {
			                	 if(gridArray[k+i][j+1].alive) aliveCount++;	  
							}	
						}
						
					}
				  if(gridArray[i][j].alive )	{
					 if(aliveCount>3 || aliveCount<2) {
						dummyArray[i][j]= new Cell(i,j,false);
					 }else {
						 dummyArray[i][j]= new Cell(i,j,true);
					 }
				  }else {
					  if(aliveCount==3) {
							dummyArray[i][j]= new Cell(i,j,true);
						 }else {
							 dummyArray[i][j]= new Cell(i,j,false);
						 }  
				  }
				}
			}
		}
		gridArray=dummyArray;
	}
	
	
	
	
}
