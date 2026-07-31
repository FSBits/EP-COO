import java.util.List;

/*****************************************************************************/
/*                                                                           */
/* Classe base para os inimigos do jogo. Guarda velocidade escalar, ângulo  */
/* de movimento e velocidade de rotação (usados no movimento em "arco"),    */
/* além de fornecer uma implementação padrão de update() que as subclasses  */
/* podem reaproveitar ou sobrescrever quando o comportamento é mais         */
/* elaborado (como o inimigo do tipo 2).                                    */
/*                                                                           */
/*****************************************************************************/

public abstract class Enemy extends Explosive {

	protected double v;
	protected double angle;
	protected double rv;

	protected Enemy(double x, double y, double radius, double v, double angle){

		super(x, y, radius);
		this.v = v;
		this.angle = angle;
		this.rv = 0.0;
	}

	protected void move(long delta){

		x += v * Math.cos(angle) * delta;
		y += v * Math.sin(angle) * delta * (-1.0);
		angle += rv * delta;
	}

	/* Cada tipo de inimigo define seu próprio critério de "saiu da tela". */
	public abstract boolean isOffScreen();

	/* Cada tipo de inimigo define quando e como dispara. Devolve a lista    */
	/* (possivelmente vazia) de novos projéteis criados nesta atualização.   */
	public abstract List<EnemyProjectile> maybeShoot(long currentTime, double playerY);

	public void explode(long currentTime){

		startExplosion(currentTime, 500);
	}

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

		move(delta);
	}
}
