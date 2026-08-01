/* Toda entidade que pode ser desenhada na tela implementa essa interface. */

public interface Drawable {

	/* currentTime é necessário para entidades cujo desenho depende do tempo (ex.: explosões). */
	void draw(long currentTime);
}
