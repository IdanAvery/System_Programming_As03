package assig3_3;

public class SlicerThread extends Thread {
	
	private int amount;
	private SlicerMachine slicer;
	
	SlicerThread(int amount, SlicerMachine slicer){
		this.amount = amount;
		this.slicer =slicer;
		
	}
	@Override
	public void run(){
		for(int i=0;i < amount ;i++) {
			slicer.sliceVegetables();
		}
	}

}
