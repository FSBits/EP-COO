import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/*****************************************************************************/
/*                                                                           */
/* Inimigo tipo 3 (novo tipo de inimigo pedido no enunciado).               */
/*                                                                           */
/* Aparência: quadrado amarelo (os demais inimigos são um círculo e um      */
/* losango).                                                                */
/*                                                                           */
/* Comportamento: desce a tela em velocidade constante enquanto ajusta      */
/* continuamente sua posição X em direção à posição atual do player         */
/* ("persegue" o player horizontalmente), e dispara periodicamente um       */
/* projétil reto para baixo, independente da posição do player. Nenhum      */
/* dos outros dois inimigos reage à posição do player dessa forma.          */
/*                                                                           */
/*****************************************************************************/

public class Enemy3 extends Enemy implements Homing {

	private static final double RADIUS = 10.0;
	private static final double VERTICAL_SPEED = 0.18;
	private static final double HOMING_FACTOR = 0.0015;
	private static final long SHOOT_INTERVAL = 1200;

	private double targetX;
	private long nextShootTime;

	public Enemy3(double x, double y, long currentTime){

		super(x, y, RADIUS, VERTICAL_SPEED, (3 * Math.PI) / 2);
		this.targetX = x;
		this.nextShootTime = currentTime + 1000;
	}

	@Override
	public void setTargetX(double targetX){

		this.targetX = targetX;
	}

	@Override
	public boolean isOffScreen(){

		return y > GameLib.HEIGHT + 10;
	}

	/* Sobrescreve o movimento em arco herdado de Enemy por um movimento de */
	/* perseguição: desce em velocidade constante e "escorrega" em X na    */
	/* direção do player.                                                   */

	@Override
	protected void move(long delta){

		y += v * delta;

		double dx = targetX - x;
		x += dx * HOMING_FACTOR * delta;
	}

	@Override
	public List<EnemyProjectile> maybeShoot(long currentTime, double playerY){

		List<EnemyProjectile> shots = new ArrayList<EnemyProjectile>();

		if(isActive() && currentTime > nextShootTime){

			shots.add(new EnemyProjectile(x, y, 0.0, 0.35));
			nextShootTime = currentTime + SHOOT_INTERVAL;
		}

		return shots;
	}

	@Override
	protected void drawActive(){

		GameLib.setColor(Color.YELLOW);
		GameLib.fillRect(x, y, radius * 1.8, radius * 1.8);
	}
}
