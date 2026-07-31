import java.awt.Color;

/* Projétil disparado por qualquer tipo de inimigo. */

public class EnemyProjectile extends Projectile {

	private static final double RADIUS = 2.0;

	public EnemyProjectile(double x, double y, double vx, double vy){

		super(x, y, vx, vy, RADIUS);
	}

	@Override
	public boolean isOffScreen(){

		return y > GameLib.HEIGHT;
	}

	@Override
	public void draw(long currentTime){

		if(!isActive()) return;

		GameLib.setColor(Color.RED);
		GameLib.drawCircle(x, y, radius);
	}
}
