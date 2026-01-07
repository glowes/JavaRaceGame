package trab3_2526.model;

public class Robot extends Veiculo{

    private static final int SPEED1 = 3;
    private static final int SPEED2 = 1;
    public Robot(String id){

        super(id);
    }

    public void walk(){

        if(Math.random()<0.5)
            this.setPosition(SPEED1);
        else
            this.setPosition(SPEED2);

    }
}
