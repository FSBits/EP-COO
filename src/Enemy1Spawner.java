public class Enemy1Spawner extends Spawner<Enemy1> {

	private static final long INITIAL_DELAY = 2000;

	public Enemy1Spawner(long currentTime){

		super(currentTime, INITIAL_DELAY);
	}

	@Override
	protected Enemy1 createEnemy(long currentTime){

		double x = Math.random() * (GameLib.WIDTH - 20.0) + 10.0;
		return new Enemy1(x, -10.0, currentTime);
	}

	@Override
	protected void scheduleNext(long currentTime){

		nextSpawnTime = currentTime + 500;
	}
}
