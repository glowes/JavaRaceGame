package trab3_2526.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class RaceGame implements RaceModel{


    private String active_playerName;
    private Integer finishLine;
    private ArrayList<Racer> veiculos;

    ArrayList<UserData> users;
    UserData currentUser;

    String bet;


    public RaceGame(String playerName,Integer finishLine,Veiculo ...veiculos){

        this.active_playerName = playerName;
        this.finishLine = finishLine;
        this.veiculos = new ArrayList<>(Arrays.asList(veiculos));

       //todo -test
        this.users = new FileData().getFileData();
        this.bet  = "";

    }

    /**
     * @return the position of the finish line that racers must reach
     */
    @Override
    public int getFinishLine() {
        return this.finishLine;
    }

    /**
     * @return the statistics of the currently active player
     */
    @Override
    public Statistics getPlayerStatistics() {
        return this.currentUser;
    }
   //todo -- check this

    /**
     * @return an iterable collection of the racers participating in the race
     */
    @Override
    public Iterable<Racer> getRacers() {
        return this.veiculos;
    }

    /**
     * @return statistics of all recorded players
     */
    @Override
    public Iterable<Statistics> getAllStatistics() {

        //pela forma que defini o users e como a interface implementa o compilador nao ia reconhecer um Interable<Statistics> como sendo ArrayList<UserData>
        return new ArrayList<Statistics>(this.users);
    }


    /**
     * @return statistics of the top ten players ranked by performance
     */
    @Override
    public Iterable<Statistics> getTopTen() {

       int cnt = 0;
       ArrayList<Statistics> top10 = new ArrayList<>();


       //primeiro ordena  e depois passa para o top10 apenas os 10 primeiros.
        this.users.sort(
                Comparator.comparingInt(UserData::percentageCorrectBets).
                        reversed().
                        thenComparing(UserData::getPlayerName)
        );

       for(Statistics s: users) {
           top10.add(s);

           cnt+=1;
           if(cnt==10)
               return top10;
       }

        return top10;
    }


    /**
     * Starts a new race. All racers are reset to the initial position,
     * and the player’s bet is registered.
     *
     * @param bet the identifier of the racer the player is betting on
     */
    @Override
    public void start(String bet) {

        //reset initial position
        for(Racer veiculo :veiculos){
            veiculo.reset();
        }

        //register the player's bet
        this.bet = bet;

        System.out.println("my bet: " + this.bet);

    }


    /**
     * Executes a single step (tick) of the race.
     * Each racer performs its movement according to its own behavior
     * (implemented through polymorphism in the walk() method).
     * @return the racer that has crossed the finish line, if any;
     *         otherwise returns null
     */
    @Override
    public Racer step() {
        for(Racer v : this.veiculos) {
            v.walk();

            //se a posição do veiculo for igual ao finishLine , devolve este veiculo
            if(v.getPosition() == this.finishLine)
                return v;
        }
        return null;
    }

    /**
     * Saves all player statistics to persistent storage.
     * @return true if the save operation was successful; false otherwise
     */
    @Override
    public boolean saveStatistics() {
       return FileData.saveData(this.users);
    }

    public String getPlayerName(){return this.active_playerName;}

    public void setPlayerName(String playerName){
        this.active_playerName = playerName;
    }


    /**
     * @return UserData only for testing
     * **/
    public UserData setCurrentUser(){
        UserData user =  this.users.stream().
                filter(p->p.getPlayerName().equalsIgnoreCase(this.active_playerName)).
                findFirst().
                orElse(null);


        if(user == null) { //caso nao exista
            user = new UserData(this.active_playerName,0,0,
                        "🚗 sprinter|0","🚙 crawler|0","🤖 robot|0");
        }

        this.currentUser = user;
        return user;
    }

    public String getUserBets(){
        return String.valueOf(this.currentUser.getTotalRaces());
    }

    public String getUserWins(){
        return String.valueOf(this.currentUser.getCorrectBets());
    }

    public String getSprinterWins(){
        UserData user = currentUser;
        return user.getRacerWins(user.getSprinter());

    }

    public String getCrawlerWins(){
        UserData user = currentUser;
        return user.getRacerWins(user.getCrawler());

    }

    public String getRobotWins(){
        UserData user = currentUser;
        return user.getRacerWins(user.getRobot());

    }



}
