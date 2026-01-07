package trab3_2526.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import java.io.*;
import java.util.Arrays;
import java.util.List;

//todo - colocar static nos metodos , assim nao sera necessario cria uma instancia.
public  class FileData  {

    private  ArrayList<UserData> fileData;
    private static String path = "src/trab3_2526/resources/data.txt";

    private String playerName;
    private int nRaces;
    private int nWins;
    private String sprinter;
    private String crawler;
    private String robot;


    public FileData(){
        fileData = new ArrayList<>();
        loadData();
    }

    //lê e carrega os dados do ficheiro para a estrutura de dados
    public  void loadData(){

        File fileReader = new File(path);

        try (BufferedReader reader = new BufferedReader(new FileReader(fileReader))) {

            String linha;
            while((linha = reader.readLine()) != null){
                List<String> dados = Arrays.asList(linha.split(","));
                UserData ud = new UserData(dados.get(0),
                                            Integer.parseInt(dados.get(1)),
                                            Integer.parseInt(dados.get(2)),
                                            dados.get(3),
                                            dados.get(4),
                                            dados.get(5));
                this.fileData.add(ud);

            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // teste
        //for(UserData elem : fileData)
        //    System.out.println(elem.getPlayerName());

    }

    //retorna o arrayList
    public  ArrayList<UserData> getFileData(){return this.fileData;}


    //dado um playerName, faz update
    public static boolean saveData(ArrayList<UserData> users){

        File fileName = new File(path);
        try(BufferedWriter out  = new BufferedWriter(new FileWriter(fileName))){

            for(UserData user : users) {
                out.write(user.toString());
                out.write("\n");
            }
            //out.write("JUST A TEST!");
            //System.out.println("Ficheiro escrito em: " + fileName.getAbsolutePath());


        }catch(IOException e){
            System.out.println(e.getMessage());
            return false;
        }

        return true;

    }

}
