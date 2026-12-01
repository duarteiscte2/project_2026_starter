
package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;

import objects.Baba;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import objects.GameObject;
import pt.iscte.poo.game.Room;

public class GameEngine implements Observer {

    private static GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";
    private static final String HIGHSCORES_FILE = "highscores.txt";

    private Room currentRoom;
    private int currentLevel;
    private int moves;
    private int totalMoves;
    private long startTime;
    private int lastTickProcessed = 0;
    private boolean levelCompleted=false;
    private boolean gameOver = false;

    private GameEngine() {
        startTime = System.currentTimeMillis();
        if(!loadLevel(0)){
            ImageGUI.getInstance().showMessage("Erro", "Erro ao iniciar o nivel");
        }
    }

    public static GameEngine getInstance() {
        return INSTANCE;
    }

    @Override
    public void update(Observed source) {
        int t = ImageGUI.getInstance().getTicks();
        if (t > lastTickProcessed) {
            while (lastTickProcessed < t) {
                processTick();
            }
        } else if (ImageGUI.getInstance().wasKeyPressed() && !levelCompleted) {
            handleKey(ImageGUI.getInstance().keyPressed());
        }
        ImageGUI.getInstance().update();
    }

    private void handleKey(int k){
        if(Direction.isDirection(k)){
            Direction d = Direction.directionFor(k);
            if(getPlayer().move(d)){
                moves++;
                totalMoves++;
                currentRoom.resolveInteractions();
                currentRoom.playerMoved(d);
                currentRoom.resolveInteractions();
                afterChange();
            }
        }
        else if(k== KeyEvent.VK_R){
            loadLevel(currentLevel);
        }
    }

    private void processTick() {
        lastTickProcessed++;
        if(gameOver){
            return;
        }
        currentRoom.tick();
        afterChange();
    }

    private void afterChange(){
        updateGUI();
        if(currentRoom.isPlayerDead()){
            ImageGUI.getInstance().showMessage("Morreste","A Baba morreu, o nivel vai recomecar.");
            loadLevel(currentLevel);
        }
        else if(currentRoom.hasConflictingRules()){
            ImageGUI.getInstance().showMessage("Regras em conflito", "Nao podes ter essas regras ao mesmo tempo, o nivel vai recomecar");
            loadLevel(currentLevel);
        }
        else if(getPlayer().isOnGoal()){
            nextLevel();
        }
        else {
            updateStatus();
        }
    }

    private void nextLevel(){
        ImageGUI.getInstance().showMessage("Parabens","Nivel " + currentLevel + " concluido em " + moves + " movimentos");
        if (new File(ROOMS_DIRECTORY, "room" + (currentLevel+1) + ".txt").exists()) {
            loadLevel(currentLevel+1);
        }
        else{
            endGame();
        }
    }

    private void endGame(){
        gameOver = true;
        int seconds = getElapsedSeconds();
        String name = ImageGUI.getInstance().askUser("Terminaste o jogo em " + seconds + " s e " + totalMoves + " movimentos! Qual e o teu nome?");
        if(name == null || name.trim().isEmpty()){
            name = "Anónimo";
        }
        name = name.trim().replace(";",",");
        HighScoreTable table = new HighScoreTable(new File(HIGHSCORES_FILE));
        table.add(new Score(name, seconds, totalMoves));
        ImageGUI.getInstance().setStatusMessage("Fim do Jogo!   Tempo: " + seconds + " s    |   Movimentos:  " + totalMoves);
        ImageGUI.getInstance().showMessage("Melhores pontuacoes", table.toString());
    }

    private boolean loadLevel(int level){
        try{
            currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY, "room" + level + ".txt"));
        } catch(FileNotFoundException e){
            ImageGUI.getInstance().setStatusMessage("Nivel " + level + " nao encontrado");
            return false;
        } catch(IllegalArgumentException e){
            ImageGUI.getInstance().showMessage("Erro", "Erro no nivel " + level + ": " + e.getMessage());
            return false;
        }
        currentLevel = level;
        moves = 0;
        updateGUI();
        updateStatus();
        return true;
    }

    private void updateGUI() {
        ImageGUI.getInstance().clearImages();
        ImageGUI.getInstance().addImages(currentRoom.getObjects());
    }

    private int getElapsedSeconds() {
        return (int) (System.currentTimeMillis() - startTime) / 1000;
    }

    private void updateStatus() {
        String rules= "";
        for(String r: currentRoom.getRules()){
            rules+= "  BOX IS " + r;
        }
        if(rules.isEmpty())
            rules="  nenhuma";
        ImageGUI.getInstance().setStatusMessage("Nivel " + currentLevel + "  |  Movimentos: " + moves + " (total " + totalMoves + ")  |  Tempo: " + getElapsedSeconds() + " s  |  Regras:" + rules + "  |  R - reiniciar");
    }

    public Baba getPlayer() {
        return currentRoom.getPlayer();
    }

}
