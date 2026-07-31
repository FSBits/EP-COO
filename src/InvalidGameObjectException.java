/* Exceção lançada quando se tenta criar/configurar uma entidade do   */
/* jogo (GameObject) com parâmetros inválidos (ex.: raio negativo).   */

public class InvalidGameObjectException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InvalidGameObjectException(String message){

		super(message);
	}
}
