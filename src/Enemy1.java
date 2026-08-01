import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/* Inimigo tipo 1: círculo ciano que desce a tela em linha (levemente     */
/* variável em velocidade) e atira em direção ao player somente enquanto  */
/* está acima dele.                                                       */

public class Enemy1 extends Enemy {

	private static final double RADIUS = 9.0;

	private long nextShootTime;

	public Enemy1(double x, double y, long currentTime){

		super(x, y, RADIUS, 0.20 + Math.random() * 0.15, (3 * Math.PI) / 2);
		this.nextShootTime = currentTime + 500;
	}

	@Override
	public boolean isOffScreen(){

		return y > GameLib.HEIGHT + 10;
	}

	@Override
	public List<EnemyProjectile> maybeShoot(long currentTime, double playerY){

		List<EnemyProjectile> shots = new ArrayList<EnemyProjectile>();

		if(isActive() && currentTime > nextShootTime && y < playerY){

			double vx = Math.cos(angle) * 0.45;
			double vy = Math.sin(angle) * 0.45 * (-1.0);

			shots.add(new EnemyProjectile(x, y, vx, vy));
			nextShootTime = (long) (currentTime + 200 + Math.random() * 500);
		}

		return shots;
	}

	@Override
	protected void drawActive(){

		GameLib.setColor(Color.CYAN);
		GameLib.drawCircle(x, y, radius);
	}
}
