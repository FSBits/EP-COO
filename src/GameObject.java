/*****************************************************************************/
/*                                                                           */
/* Classe base para qualquer entidade do jogo. Concentra os atributos e     */
/* comportamentos comuns a player, inimigos e projéteis: posição, raio      */
/* (usado na detecção de colisão), estado atual e o teste de colisão.       */
/*                                                                           */
/*****************************************************************************/

public abstract class GameObject implements Updatable, Drawable {

	protected double x;
	protected double y;
	protected double radius;
	protected EntityState state;

	protected GameObject(double x, double y, double radius){

		if(radius < 0){
			throw new InvalidGameObjectException("O raio de um objeto do jogo não pode ser negativo: " + radius);
		}

		this.x = x;
		this.y = y;
		this.radius = radius;
		this.state = EntityState.ACTIVE;
	}

	public double getX(){ return x; }

	public double getY(){ return y; }

	public double getRadius(){ return radius; }

	public EntityState getState(){ return state; }

	public boolean isActive(){ return state == EntityState.ACTIVE; }

	public boolean isInactive(){ return state == EntityState.INACTIVE; }

	/* Testa colisão circular com outra entidade. O parâmetro "factor" permite   */
	/* reproduzir as diferentes "tolerâncias" de colisão usadas no jogo original */
	/* (ex.: 0.8 para colisões envolvendo o player, 1.0 para as demais).         */

	public boolean collidesWith(GameObject other, double factor){

		double dx = other.x - this.x;
		double dy = other.y - this.y;
		double dist = Math.sqrt(dx * dx + dy * dy);

		return dist < (this.radius + other.radius) * factor;
	}
}
