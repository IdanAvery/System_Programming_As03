package assig3_3;

public class OnionThread extends Thread {
	private SlicerMachine slicer;
	private int amount;

	OnionThread(SlicerMachine slicer, int amount) {
		this.slicer = slicer;
		this.amount = amount;
	}

	@Override
	public void run() {
		for (int i = 0; i < amount * 1; i++) {
			slicer.addOneOnion();
		}
	}

}
