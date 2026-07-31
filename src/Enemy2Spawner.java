public class Enemy2Spawner extends Spawner<Enemy2> {

	private static final long INITIAL_DELAY = 7000;

	private double spawnX = GameLib.WIDTH * 0.20;
	private int count = 0;

	public Enemy2Spawner(long currentTime){

		super(currentTime, INITIAL_DELAY);
	}

	@Override
	protected Enemy2 createEnemy(long currentTime){

		return new Enemy2(spawnX, -10.0);
	}

	@Override
	protected void scheduleNext(long currentTime){

		count++;

		if(count < 10){

			nextSpawnTime = currentTime + 120;
		}
		else{

			count = 0;
			spawnX = Math.random() > 0.5 ? GameLib.WIDTH * 0.2 : GameLib.WIDTH * 0.8;
			nextSpawnTime = (long) (currentTime + 3000 + Math.random() * 3000);
		}
	}
}
