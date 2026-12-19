package assig3_3;

public class TomatoesThread extends Thread {
	private SlicerMachine slicer;
	private int amount;

	TomatoesThread(SlicerMachine slicer, int amount) {
		this.slicer = slicer;
		this.amount = amount;
	}

	@Override
	public void run() {
		for (int i = 0; i < amount * 3; i++) {
			slicer.addOneTomato();
		}
	}
}
