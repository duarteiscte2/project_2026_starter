package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class HighScoreTable {
    private static final int MAX_SCORES = 10;
    private File file;
    private List<Score> scores = new ArrayList<>();

    public HighScoreTable(File file) {
        this.file = file;
        load();
    }

    private void load() {
        try{
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if(!line.isEmpty()){
                    try{
                        scores.add(Score.fromFileLine(line));
                    }catch (IllegalArgumentException e) {
                        System.err.println(e.getMessage());
                    }
                }
            }
            scanner.close();
        }catch(FileNotFoundException e) {

        }
        Collections.sort(scores);
    }

    private void save() {
        try{
            PrintWriter out = new PrintWriter(file);
            for(Score s : scores){
                out.println(s.toFileLine());
            }
            out.close();
        } catch(FileNotFoundException e) {
            System.err.println("Nao foi possivel gravar as pontuacoes: " + e.getMessage());
        }
    }

    public void add(Score score){
        scores.add(score);
        Collections.sort(scores);
        while(scores.size() > MAX_SCORES){
            scores.remove(scores.size()-1);
        }
        save();
    }

    @Override
    public String toString(){
        if(scores.isEmpty()){
            return "Nao ha pontuacoes.";
        }
        String s = "";
        for(int i = 0; i < scores.size(); i++){
            s+=(i+1)+". "+scores.get(i)+"\n";
        }
        return s;
    }
}
