import java.util.Arrays;

class BirdWatcher
{
	private final int[] birdsPerDay;

	public BirdWatcher(int[] birdsPerDay)
	{
		this.birdsPerDay = birdsPerDay.clone();
	}

	public static int[] getLastWeek()
	{
		return new int[] { 0, 2, 5, 3, 7, 8, 4 };
	}

	public int getToday()
	{
		return birdsPerDay[birdsPerDay.length - 1];
	}

	public void incrementTodaysCount()
	{
		birdsPerDay[birdsPerDay.length - 1] += 1;
	}

	public boolean hasDayWithoutBirds()
	{
		int[] array = Arrays.stream(birdsPerDay).filter(value -> value == 0).toArray();
		return array.length != 0;
	}

	public int getCountForFirstDays(int numberOfDays)
	{
		int sum = 0;
		for (int i = 0; i < numberOfDays && i < birdsPerDay.length; i++)
		{
			sum += birdsPerDay[i];

		}
		return sum;
	}

	public int getBusyDays()
	{
		return (int) Arrays.stream(birdsPerDay).filter(value -> value >= 5).count();
	}
}
