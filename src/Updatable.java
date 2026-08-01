/* Toda entidade que evolui com o tempo (posição, estado, etc.) implementa essa interface. */

public interface Updatable {

	/* delta: tempo (ms) desde a última atualização. currentTime: timestamp atual. */
	void update(long delta, long currentTime);
}
