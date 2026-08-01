import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/* Representa uma camada de fundo (plano distante ou plano próximo),  */
/* composta por um conjunto de estrelas que "rolam" verticalmente na  */
/* tela, cada camada com sua própria velocidade, cor e tamanho.       */

public class BackgroundLayer {

	private final List<Star> stars = new ArrayList<Star>();
	private final double speed;
	private final Color color;
	private final double size;
	private double offset = 0.0;

	public BackgroundLayer(int starCount, double speed, Color color, double size){

		this.speed = speed;
		this.color = color;
		this.size = size;

		for(int i = 0; i < starCount; i++){

			stars.add(new Star(Math.random() * GameLib.WIDTH, Math.random() * GameLib.HEIGHT));
		}
	}

	public void update(long delta){

		offset += speed * delta;
	}

	public void draw(){

		GameLib.setColor(color);

		for(Star star : stars){

			GameLib.fillRect(star.getX(), (star.getY() + offset) % GameLib.HEIGHT, size, size);
		}
	}
}
