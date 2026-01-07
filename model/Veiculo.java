package trab3_2526.model;

public abstract class Veiculo implements Racer{
    private String id;
    private int position;


    public Veiculo(String id){
        this.id = id;
        this.position = 0;
    }


    public String getIdentifier(){return this.id;}
    public int getPosition() {return this.position;}

    public void setPosition(int pos){this.position += pos;}
    public void reset(){this.position = 0;}

    public abstract void walk();
}
