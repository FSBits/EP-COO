import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.awt.Color;

/***********************************************************************/
/*                                                                     */
/* Para jogar:                                                         */
/*                                                                     */
/*    - cima, baixo, esquerda, direita: movimentação do player.        */
/*    - control: disparo de projéteis.                                 */
/*    - ESC: para sair do jogo.                                        */
/*                                                                     */
/***********************************************************************/

public class Main {

	/* Espera, sem fazer nada, até que o instante de tempo atual seja */
	/* maior ou igual ao instante especificado no parâmetro "time".   */

	public static void busyWait(long time){

		while(System.currentTimeMillis() < time) Thread.yield();
	}

	/* Remove da coleção todas as entidades que já se tornaram inativas, */
	/* evitando o crescimento indefinido (e vazamento de memória) das    */
	/* coleções dinâmicas que substituem os antigos arrays de tamanho    */
	/* fixo. Método genérico: serve para qualquer lista de GameObject.   */

	private static <T extends GameObject> void removeInactive(List<T> objects){

		Iterator<T> it = objects.iterator();

		while(it.hasNext()){

			if(it.next().isInactive()) it.remove();
		}
	}

	/* Método principal */

	public static void main(String [] args){

		boolean running = true;

		long currentTime = System.currentTimeMillis();
		long delta;

		/* player */

		Player player;

		try{
			player = new Player(GameLib.WIDTH / 2, GameLib.HEIGHT * 0.90, currentTime);
		}
		catch(InvalidGameObjectException e){

			System.err.println("Não foi possível criar o player: " + e.getMessage());
			return;
		}

		/* coleções dinâmicas que substituem os antigos arrays de tamanho fixo */

		List<PlayerProjectile> playerProjectiles = new ArrayList<PlayerProjectile>();
		List<EnemyProjectile> enemyProjectiles = new ArrayList<EnemyProjectile>();
		List<Enemy> enemies = new ArrayList<Enemy>();

		/* responsáveis por controlar quando cada tipo de inimigo deve surgir */

		Enemy1Spawner enemy1Spawner = new Enemy1Spawner(currentTime);
		Enemy2Spawner enemy2Spawner = new Enemy2Spawner(currentTime);
		Enemy3Spawner enemy3Spawner = new Enemy3Spawner(currentTime);

		/* camadas de fundo (plano distante e plano próximo) */

		BackgroundLayer farBackground = new BackgroundLayer(50, 0.045, Color.DARK_GRAY, 2);
		BackgroundLayer nearBackground = new BackgroundLayer(20, 0.070, Color.GRAY, 3);

		/* iniciando interface gráfica */

		GameLib.initGraphics();
		//GameLib.initGraphics_SAFE_MODE();  // chame esta versão do método caso nada seja desenhado na janela do jogo.

		/*************************************************************************************************/
		/*                                                                                               */
		/* Main loop do jogo                                                                             */
		/* -----------------                                                                             */
		/*                                                                                               */
		/* O main loop do jogo executa as seguintes operações:                                           */
		/*                                                                                               */
		/* 1) Verifica se há colisões e atualiza estados dos elementos conforme a necessidade.           */
		/*                                                                                               */
		/* 2) Atualiza estados dos elementos baseados no tempo que correu entre a última atualização     */
		/*    e o timestamp atual: posição e orientação, execução de disparos de projéteis, etc.         */
		/*                                                                                               */
		/* 3) Processa entrada do usuário (teclado) e atualiza estados do player conforme a necessidade. */
		/*                                                                                               */
		/* 4) Desenha a cena, a partir dos estados dos elementos.                                        */
		/*                                                                                               */
		/* 5) Espera um período de tempo (de modo que delta seja aproximadamente sempre constante).      */
		/*                                                                                               */
		/*************************************************************************************************/

		while(running){

			delta = System.currentTimeMillis() - currentTime;
			currentTime = System.currentTimeMillis();

			/***************************/
			/* Verificação de colisões */
			/***************************/

			if(player.isActive()){

				/* colisões player - projéteis inimigos */

				for(EnemyProjectile p : enemyProjectiles){

					if(p.isActive() && player.collidesWith(p, 0.8)){

						player.explode(currentTime);
						break;
					}
				}

				/* colisões player - inimigos (qualquer tipo, graças ao polimorfismo) */

				if(player.isActive()){

					for(Enemy e : enemies){

						if(e.isActive() && player.collidesWith(e, 0.8)){

							player.explode(currentTime);
							break;
						}
					}
				}
			}

			/* colisões projéteis (player) - inimigos */

			for(PlayerProjectile proj : playerProjectiles){

				if(!proj.isActive()) continue;

				for(Enemy e : enemies){

					if(e.isActive() && e.collidesWith(proj, 1.0)){

						e.explode(currentTime);
					}
				}
			}

			/***************************/
			/* Atualizações de estados */
			/***************************/

			for(PlayerProjectile p : playerProjectiles) p.update(delta, currentTime);
			for(EnemyProjectile p : enemyProjectiles) p.update(delta, currentTime);

			for(Enemy e : enemies){

				/* inimigos que perseguem o player (ex.: Enemy3) recebem sua posição atual */
				if(e instanceof Homing){

					((Homing) e).setTargetX(player.getX());
				}

				e.update(delta, currentTime);
				enemyProjectiles.addAll(e.maybeShoot(currentTime, player.getY()));
			}

			player.update(delta, currentTime);

			/* verificando se novos inimigos devem ser "lançados" */

			Enemy1 newEnemy1 = enemy1Spawner.trySpawn(currentTime);
			if(newEnemy1 != null) enemies.add(newEnemy1);

			Enemy2 newEnemy2 = enemy2Spawner.trySpawn(currentTime);
			if(newEnemy2 != null) enemies.add(newEnemy2);

			Enemy3 newEnemy3 = enemy3Spawner.trySpawn(currentTime);
			if(newEnemy3 != null) enemies.add(newEnemy3);

			/********************************************/
			/* Verificando entrada do usuário (teclado) */
			/********************************************/

			player.handleInput(delta, currentTime);

			if(player.canShoot(currentTime)){

				playerProjectiles.add(player.shoot(currentTime));
			}

			if(GameLib.iskeyPressed(GameLib.KEY_ESCAPE)) running = false;

			/* removendo entidades inativas das coleções (evita vazamento de memória) */

			removeInactive(playerProjectiles);
			removeInactive(enemyProjectiles);
			removeInactive(enemies);

			/*******************/
			/* Desenho da cena */
			/*******************/

			farBackground.update(delta);
			farBackground.draw();

			nearBackground.update(delta);
			nearBackground.draw();

			player.draw(currentTime);

			for(PlayerProjectile p : playerProjectiles) p.draw(currentTime);
			for(EnemyProjectile p : enemyProjectiles) p.draw(currentTime);
			for(Enemy e : enemies) e.draw(currentTime);

			/* chamada a display() da classe GameLib atualiza o desenho exibido pela interface do jogo. */

			GameLib.display();

			/* faz uma pausa de modo que cada execução do laço do main loop demore aproximadamente 3 ms. */

			busyWait(currentTime + 3);
		}

		System.exit(0);
	}
}
