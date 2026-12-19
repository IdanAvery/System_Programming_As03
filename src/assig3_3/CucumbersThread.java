package assig3_3;

public class CucumbersThread extends Thread {
	private SlicerMachine slicer;
	private int amount;

	CucumbersThread(SlicerMachine slicer, int amount) {
		this.slicer = slicer;
		this.amount = amount;
	}

	@Override
	public void run() {
		for (int i = 0; i < amount * 5; i++) {
			slicer.addOneCucumber();
			try {
				Thread.sleep((long) (Math.random() * 10));
			} catch (InterruptedException e) { }
		}
	}
	

}
