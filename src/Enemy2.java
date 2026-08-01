import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/* Inimigo tipo 2: losango magenta que entra reto, faz uma curva de 90    */
/* graus ao cruzar uma determinada altura (para a esquerda ou direita,    */
/* dependendo de sua posição) e, ao terminar a curva, dispara uma rajada  */
/* de 3 projéteis em leque.                                               */

public class Enemy2 extends Enemy {

	private static final double RADIUS = 12.0;
	private static final double SPEED = 0.42;
	private static final double ROTATION_SPEED = 0.003;

	private boolean readyToShoot = false;

	public Enemy2(double x, double y){

		super(x, y, RADIUS, SPEED, (3 * Math.PI) / 2);
	}

	@Override
	public boolean isOffScreen(){

		return x < -10 || x > GameLib.WIDTH + 10;
	}

	/* Comportamento mais elaborado que o padrão herdado de Enemy (a curva */
	/* depende de comparar a posição antes/depois do movimento), por isso */
	/* update() é sobrescrito aqui.                                        */

	@Override
	public void update(long delta, long currentTime){

		if(state == EntityState.EXPLODING){

			updateExplosion(currentTime);
			return;
		}

		if(state != EntityState.ACTIVE) return;

		if(isOffScreen()){

			state = EntityState.INACTIVE;
			return;
		}

		double previousY = y;
		move(delta);

		double threshold = GameLib.HEIGHT * 0.30;

		if(previousY < threshold && y >= threshold){

			rv = (x < GameLib.WIDTH / 2) ? ROTATION_SPEED : -ROTATION_SPEED;
		}

		if(rv > 0 && Math.abs(angle - 3 * Math.PI) < 0.05){

			rv = 0.0;
			angle = 3 * Math.PI;
			readyToShoot = true;
		}

		if(rv < 0 && Math.abs(angle) < 0.05){

			rv = 0.0;
			angle = 0.0;
			readyToShoot = true;
		}
	}

	@Override
	public List<EnemyProjectile> maybeShoot(long currentTime, double playerY){

		List<EnemyProjectile> shots = new ArrayList<EnemyProjectile>();

		if(readyToShoot){

			readyToShoot = false;
			double [] baseAngles = { Math.PI / 2 + Math.PI / 8, Math.PI / 2, Math.PI / 2 - Math.PI / 8 };

			for(double base : baseAngles){

				double a = base + Math.random() * Math.PI / 6 - Math.PI / 12;
				double vx = Math.cos(a) * 0.30;
				double vy = Math.sin(a) * 0.30;

				shots.add(new EnemyProjectile(x, y, vx, vy));
			}
		}

		return shots;
	}

	@Override
	protected void drawActive(){

		GameLib.setColor(Color.MAGENTA);
		GameLib.drawDiamond(x, y, radius);
	}
}
