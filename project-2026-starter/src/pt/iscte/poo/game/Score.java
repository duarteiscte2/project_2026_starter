package pt.iscte.poo.game;

public class Score implements Comparable<Score>{
    private String playerName;
    private int seconds;
    private int moves;

    public Score(String playerName, int seconds, int moves){
        this.playerName = playerName;
        this.seconds = seconds;
        this.moves = moves;
    }
    public int getPoints(){
        return seconds + moves;
    }

    @Override
    public int compareTo(Score o) {
        if(getPoints()!=o.getPoints()){
            return getPoints() - o.getPoints();
        }
        return seconds - o.seconds;
    }

    public String toFileLine(){
        return playerName + ";" + seconds + ";" + moves;
    }

    public static Score fromFileLine(String line){
        String[] parts = line.split(";");
        if(parts.length!=3){
            throw  new IllegalArgumentException("Linha de pontuacoes invalida: " + line);
        }
        try{
            return new Score(parts[0],Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
        } catch(NumberFormatException e){
            throw new IllegalArgumentException("Linha de pontuacoes invalida: " + line);
        }
    }

    @Override
    public String toString(){
        return playerName + " - " + seconds + " s, " + moves + " movimentos (" + getPoints() + " pontos)";
    }
}
