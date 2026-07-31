/*****************************************************************************/
/*                                                                           */
/* Classe base para os projéteis do jogo (do player e dos inimigos).        */
/* Cuida do movimento em linha reta e da detecção de saída de tela.         */
/*                                                                           */
/*****************************************************************************/

public abstract class Projectile extends GameObject {

	protected double vx;
	protected double vy;

	protected Projectile(double x, double y, double vx, double vy, double radius){

		super(x, y, radius);
		this.vx = vx;
		this.vy = vy;
	}

	protected void move(long delta){

		x += vx * delta;
		y += vy * delta;
	}

	/* Cada tipo de projétil define seu próprio critério de "saiu da tela". */
	public abstract boolean isOffScreen();

	@Override
	public void update(long delta, long currentTime){

		if(!isActive()) return;

		if(isOffScreen()){

			state = EntityState.INACTIVE;
		}
		else{

			move(delta);
		}
	}
}
