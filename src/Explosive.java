/*****************************************************************************/
/*                                                                           */
/* Entidades que, ao serem destruídas, passam por uma animação de explosão  */
/* antes de saírem de cena (player e inimigos). Implementa o desenho de     */
/* forma genérica (método template draw), delegando às subclasses apenas    */
/* o desenho de seu estado "ativo" através do método drawActive().          */
/*                                                                           */
/*****************************************************************************/

public abstract class Explosive extends GameObject {

	protected long explosionStart;
	protected long explosionEnd;

	protected Explosive(double x, double y, double radius){

		super(x, y, radius);
	}

	protected void startExplosion(long currentTime, long duration){

		this.state = EntityState.EXPLODING;
		this.explosionStart = currentTime;
		this.explosionEnd = currentTime + duration;
	}

	/* Comportamento padrão: ao final da explosão a entidade se torna inativa. */
	/* (Player sobrescreve esse comportamento, pois ele "renasce" ativo).      */

	protected void updateExplosion(long currentTime){

		if(state == EntityState.EXPLODING && currentTime > explosionEnd){

			state = EntityState.INACTIVE;
		}
	}

	@Override
	public void draw(long currentTime){

		if(state == EntityState.EXPLODING){

			double alpha = (double) (currentTime - explosionStart) / (double) (explosionEnd - explosionStart);
			GameLib.drawExplosion(x, y, alpha);
		}
		else if(state == EntityState.ACTIVE){

			drawActive();
		}
	}

	/* Desenho específico de cada entidade quando ela está ativa (não explodindo). */
	protected abstract void drawActive();
}
