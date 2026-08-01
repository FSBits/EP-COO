public class Enemy3Spawner extends Spawner<Enemy3> {

	private static final long INITIAL_DELAY = 4000;

	public Enemy3Spawner(long currentTime){

		super(currentTime, INITIAL_DELAY);
	}

	@Override
	protected Enemy3 createEnemy(long currentTime){

		double x = Math.random() * (GameLib.WIDTH - 20.0) + 10.0;
		return new Enemy3(x, -10.0, currentTime);
	}

	@Override
	protected void scheduleNext(long currentTime){

		nextSpawnTime = (long) (currentTime + 4000 + Math.random() * 3000);
	}
}
