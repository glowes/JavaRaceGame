package trab3_2526.model;


public class Sprinter extends Veiculo{

    public  int MaxSpeed;

    public Sprinter(String id){
        super(id);


    }

    public  void walk(){
        //this.setPosition(MAXSPEED);
        //TODO -- change later
        MaxSpeed  = (int)(Math.random()*(4-1) + 1);
        this.setPosition(MaxSpeed);

    }
}
