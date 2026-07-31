import java.awt.Color;

/* Projétil disparado pelo player. Não possui raio de colisão próprio  */
/* (assim como no jogo original, a colisão contra inimigos usa apenas  */
/* o raio do inimigo).                                                 */

public class PlayerProjectile extends Projectile {

	public PlayerProjectile(double x, double y, double vx, double vy){

		super(x, y, vx, vy, 0.0);
	}

	@Override
	public boolean isOffScreen(){

		return y < 0;
	}

	@Override
	public void draw(long currentTime){

		if(!isActive()) return;

		GameLib.setColor(Color.GREEN);
		GameLib.drawLine(x, y - 5, x, y + 5);
		GameLib.drawLine(x - 1, y - 3, x - 1, y + 3);
		GameLib.drawLine(x + 1, y - 3, x + 1, y + 3);
	}
}
