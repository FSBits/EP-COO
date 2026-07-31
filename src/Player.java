import java.awt.Color;

/*****************************************************************************/
/*                                                                           */
/* Representa o player. Cuida de seu movimento (entrada do teclado), do     */
/* disparo de projéteis e de sua explosão/recuperação quando atingido.      */
/*                                                                           */
/*****************************************************************************/

public class Player extends Explosive {

	private static final double RADIUS = 12.0;
	private static final double SPEED_X = 0.25;
	private static final double SPEED_Y = 0.25;
	private static final long SHOT_INTERVAL = 100;
	private static final long EXPLOSION_DURATION = 2000;

	private long nextShotTime;

	public Player(double x, double y, long currentTime){

		super(x, y, RADIUS);
		this.nextShotTime = currentTime;
	}

	/* Processa o teclado e move o player, já garantindo que ele permaneça na tela. */

	public void handleInput(long delta, long currentTime){

		if(!isActive()) return;

		if(GameLib.iskeyPressed(GameLib.KEY_UP)) y -= delta * SPEED_Y;
		if(GameLib.iskeyPressed(GameLib.KEY_DOWN)) y += delta * SPEED_Y;
		if(GameLib.iskeyPressed(GameLib.KEY_LEFT)) x -= delta * SPEED_X;
		if(GameLib.iskeyPressed(GameLib.KEY_RIGHT)) x += delta * SPEED_X;

		clampToScreen();
	}

	private void clampToScreen(){

		if(x < 0.0) x = 0.0;
		if(x >= GameLib.WIDTH) x = GameLib.WIDTH - 1;
		if(y < 25.0) y = 25.0;
		if(y >= GameLib.HEIGHT) y = GameLib.HEIGHT - 1;
	}

	public boolean canShoot(long currentTime){

		return isActive() && GameLib.iskeyPressed(GameLib.KEY_CONTROL) && currentTime > nextShotTime;
	}

	public PlayerProjectile shoot(long currentTime){

		nextShotTime = currentTime + SHOT_INTERVAL;
		return new PlayerProjectile(x, y - 2 * radius, 0.0, -1.0);
	}

	public void explode(long currentTime){

		startExplosion(currentTime, EXPLOSION_DURATION);
	}

	/* Diferente dos inimigos: ao fim da explosão o player volta a ficar ATIVO */
	/* (não se torna inativo), por isso updateExplosion() é sobrescrito aqui. */

	@Override
	public void update(long delta, long currentTime){

		if(state == EntityState.EXPLODING && currentTime > explosionEnd){

			state = EntityState.ACTIVE;
		}
	}

	@Override
	protected void drawActive(){

		GameLib.setColor(Color.BLUE);
		GameLib.drawPlayer(x, y, radius);
	}
}
