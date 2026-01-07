package trab3_2526.model;

import java.util.HashMap;
import java.util.Map;

public class UserData implements RaceModel.Statistics{


    private String playerName;
    private int nRaces;
    private int nWins;

    //todo -- aqui simplesmente podiamos usar um atributo do tipo Veiculo, e poupava muito dos metodos
    private String sprinter;
    private String crawler;
    private String robot;



    public UserData(String p, int nRaces, int nWins, String sprinter, String crawler, String robot){

        this.playerName = p;
        this.nRaces = nRaces;
        this.nWins = nWins;
        this.sprinter = sprinter;
        this.crawler = crawler;
        this.robot  = robot;
    }


    //Getters
    /**
     * @return the name of the player associated with these statistics
     */
    @Override
    public String getPlayerName(){
        return this.playerName;
    }

    /**
     * @return the total number of races played by the player
     */
    @Override
    public int getTotalRaces() {
        return this.nRaces;
    }

    /**
     * @return the number of races in which the player's bet was correct
     */
    @Override
    public int getCorrectBets() {
        return this.nWins;
    }

    /**
     * Returns a map storing how many times each racer has won.
     * The key is the racer's identifier, and the value is the victory count.
     * @return a map of racer identifiers to their number of victories
     */

    //todo - alterar a estrutura do ficheiro para incluir o identifier
    @Override
    public Map<String, Integer> getVictories() {

        Map<String,Integer> racerVictories = new HashMap<>();

        racerVictories.put(this.getRacerId(this.sprinter),Integer.parseInt(this.getRacerWins(this.sprinter)));
        racerVictories.put(this.getRacerId(this.crawler),Integer.parseInt(this.getRacerWins(this.crawler)));
        racerVictories.put(this.getRacerId(this.robot),Integer.parseInt(this.getRacerWins(this.robot)));

        return racerVictories;
    }


    /**
     * Updates the player's statistics after a race ends.
     * @param winner the identifier of the racer that won the race
     * @param bet the identifier of the racer the player bet on
     */
    @Override
    public void finishRace(String winner, String bet) {

        if (winner.equals(bet)) {
            updateRacerWins(winner);
            this.nWins +=1;
        }

        this.nRaces +=1;

    }

    /**
     * Calculates the player's percentage of correct bets.
     *
     * @return the percentage (0–100) of correct bets
     */
    @Override
    public int percentageCorrectBets() {
        if(this.nRaces == 0) // caso seja um novo user e evitar divisao por 0
            return 0;

        return (this.nWins * 100)/ this.nRaces ;
    }


    //metodo para fazer update no numero de wins de um dado racer
    public void updateRacerWins(String betWinner){
        Map<String,Integer> vitorias = this.getVictories();
        int wins = vitorias.get(betWinner);

        //atualizar o valor do betWinner na propria
        vitorias.put(betWinner,wins +1);

        //atualizar as variaveis com os valores devolvidos pelo Map de vitorias ja atualizadas

        this.robot    = this.getRacerId(this.getRobot())    + "|" +vitorias.get(this.getRacerId(this.getRobot()));
        this.crawler  = this.getRacerId(this.getCrawler())  + "|" +vitorias.get(this.getRacerId(this.getCrawler()));
        this.sprinter = this.getRacerId(this.getSprinter()) + "|" +vitorias.get(this.getRacerId(this.getSprinter()));
    }




    /**
     * @return the racer id
     * */
    public String getRacerId(String racer){
        return racer.split("\\|")[0];
    }


    /**
     * @return the racer number of wins
     * */
    public String getRacerWins(String racer){
        return  racer.split("\\|")[1];
    }





    public String getRobot(){return this.robot;}
    public String getCrawler(){return this.crawler;}
    public String getSprinter(){return this.sprinter;}



    //Setters
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setnRaces(int nRaces) {
        this.nRaces = nRaces;
    }

    public void setnWins(int nWins) {
        this.nWins = nWins;
    }

    public void setSprinter(String sprinter) {
        this.sprinter = sprinter;
    }

    public void setCrowler(String crawler) {
        this.crawler = crawler;
    }

    public void setRobot(String robot) {
        this.robot = robot;
    }


    @Override
    public String toString(){
        return  this.playerName + ","+
                this.getTotalRaces()+","+
                this.nWins+","+
                this.sprinter + ","+
                this.crawler + ","+
                this.robot;
    }

}
