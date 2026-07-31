/*****************************************************************************/
/*                                                                           */
/* Classe genérica que controla QUANDO um novo inimigo do tipo T deve       */
/* "nascer". Cada subclasse decide apenas COMO criar o inimigo e como       */
/* calcular o instante da próxima aparição.                                 */
/*                                                                           */
/*****************************************************************************/

public abstract class Spawner<T extends Enemy> {

	protected long nextSpawnTime;

	protected Spawner(long currentTime, long initialDelay){

		this.nextSpawnTime = currentTime + initialDelay;
	}

	/* Devolve um novo inimigo caso já seja o momento de surgir, ou null caso contrário. */

	public T trySpawn(long currentTime){

		if(currentTime < nextSpawnTime) return null;

		T enemy = createEnemy(currentTime);
		scheduleNext(currentTime);

		return enemy;
	}

	protected abstract T createEnemy(long currentTime);

	protected abstract void scheduleNext(long currentTime);
}
