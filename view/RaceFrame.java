package trab3_2526.view;

import trab3_2526.model.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class RaceFrame extends JFrame {

    private RaceGame game;
    private JPanel panelNorth;
    private RacePanel panelCenter;
    private JPanel panelSouth;

    private JButton startBtn;
    private JButton top10Btn;

    private JComboBox<String> comboVeiculos;


    public RaceFrame(RaceModel g){
        this.game = (RaceGame) g;
        init();


    }

    public void init(){
        setTitle("Car racing");
        setSize(800,400); //TODO -- apagar depois e usar o pack, (apos inserir o Panel)
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //criar e lançar o JDialog modal para o frame principal
        this.game.setPlayerName(JOptionPane.showInputDialog(this,"Inseria o nome do jogador:"));
        String playerName = this.game.getPlayerName();

        if(playerName != null || !playerName.isEmpty()) {
            System.out.println("User Name: " + playerName);

            //depois de obter o nome:
            //1 -- fazer set como utilizador atual
            game.setPlayerName(playerName);
            //obter a instancia desse jogador caso ja exista
            System.out.println(game.setCurrentUser().getPlayerName());
        }



        //NORTH PANEL
        setNorthPanelComponents();

        //CENTER PANEL
        setCenterPanelComponents();

        //SOUTH PANEL
        setSouthPanelComponents();


        this.add(panelNorth, BorderLayout.NORTH);
        this.add(panelCenter,BorderLayout.CENTER);
        this.add(panelSouth,BorderLayout.SOUTH);

        //pack();

        //listeners

        //
        ActionListener accaoDoTimer = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startBtn.setEnabled(false);

                Veiculo v;
                v = (Veiculo)game.step(); //avançar os carros
                panelCenter.updatePositions(game.getRacers());

                if(v!= null){ //parar o timer assim que tivermos um vencedor
                    ((Timer)e.getSource()).stop();
                    System.out.println("Vencedor: " + v.getIdentifier());

                    //todo -- criar um optionPane com o identifier do vencedor
                    JOptionPane.showMessageDialog(RaceFrame.this,"Winner: "+v.getIdentifier());

                    //no final fazer reset nas posiçoes dos carros
                    for (Racer vei : game.getRacers()){
                        vei.reset();
                        panelCenter.updatePositions(game.getRacers());
                    }

                    //atualizar os dados do user no final da corrida
                    game.setCurrentUser().finishRace(v.getIdentifier(),getComboBoxValue());


                    //atualizar a Frame principal com os novos dados
                    //ao fazer repaint nao atualiza o valor de estatistica
                    game.saveStatistics();
                    panelSouth.repaint(); //todo -- ainda n funciona tentar ver porquê.
                    startBtn.setEnabled(true);
                }
            }
        };


        this.startBtn.addActionListener(e->{
            game.start(this.getComboBoxValue());
            Timer mytimer = new Timer(15,accaoDoTimer);
            mytimer.start();}
        );

        this.top10Btn.addActionListener(e->{
            /*String [] columns = { "Place",
                                  "Player  Name",
                                  "Bets",
                                  "Wins",
                                  "Percentage"
            };*/
            DefaultListModel<String> modeloLista = new DefaultListModel<>();
            int pos = 1;

           for(RaceModel.Statistics s: game.getTopTen()){

               String linha = String.format("%d - %s  - races(%d)  - wins(%d) - percen(%d%%)",
                       pos,
                       s.getPlayerName(),
                       s.getTotalRaces(),
                       s.getCorrectBets(),
                       s.percentageCorrectBets());

               modeloLista.addElement(linha);
               pos++;

           }

           JList<String> lista = new JList<>(modeloLista);
           JScrollPane scrollPane = new JScrollPane(lista);
           scrollPane.setPreferredSize(new Dimension(300,200));

           JOptionPane.showMessageDialog(null, scrollPane, "Top 10 Jogadores", JOptionPane.INFORMATION_MESSAGE);



        });

    }



    public void setNorthPanelComponents(){

        panelNorth = new JPanel();
        panelNorth.setLayout(new FlowLayout(FlowLayout.LEFT,10,5));
        //obter os veiculos disponiveis para inserir no comboBox
        Iterable<Racer> listaVeiculos = game.getRacers();

        //ComboBox
        DefaultComboBoxModel<String> veiculoDefaultComboBox = new DefaultComboBoxModel<>();

        //adicionar veiculos na comboBox
        if (listaVeiculos != null )
            for(Racer v : listaVeiculos)
                veiculoDefaultComboBox.addElement(v.getIdentifier());

        //JComboBox<String> comboVeiculos = new JComboBox<>(veiculoDefaultComboBox);
        this.comboVeiculos = new JComboBox<>(veiculoDefaultComboBox);

        //Start Race button
        this.startBtn = new JButton("Start Race");
        this.top10Btn = new JButton("Top Ten");

        //adicionar componentes no panel
        panelNorth.add(this.comboVeiculos);
        panelNorth.add(this.startBtn);
        panelNorth.add(this.top10Btn);

    }


    public void setCenterPanelComponents(){
        panelCenter =  new RacePanel(this.game.getRacers(),this.game.getFinishLine());
    }

    public void setSouthPanelComponents(){
        panelSouth = new JPanel(new GridLayout(1, 2, 10, 0));
        panelSouth.setLayout(new FlowLayout(FlowLayout.RIGHT,10,5));



        //criar os componentes:
        JPanel pnlBets = new JPanel();
        pnlBets.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));


        //todo -- para o titledBorder Win Counters ver depois como fazer tudo com o metodo. (e se usarmos GENERICS ate pode servir para ambos os bets e Win Counters)

        TitledBorder betsGroup = BorderFactory.createTitledBorder("bets");


        TitledBorder races_nr_box = BorderFactory.createTitledBorder("races");
        TitledBorder correct_nr_box = BorderFactory.createTitledBorder("correct");

        JLabel races = new JLabel(game.getUserBets(),SwingConstants.CENTER);
        races.setPreferredSize(new Dimension(50,50));

        JLabel correct_guesses = new JLabel(game.getUserWins(),SwingConstants.CENTER);
        correct_guesses.setPreferredSize(new Dimension(80,50));

        //adicionar os text fields no borders races e correct
        races.setBorder(races_nr_box);
        correct_guesses.setBorder(correct_nr_box);

        // add to the inner panel
        pnlBets.setBorder(betsGroup);
        pnlBets.add(races);
        pnlBets.add(correct_guesses);



        // Win COUNTERS
        TitledBorder winCountersGroup = BorderFactory.createTitledBorder("Win Counters");
        JPanel pnlWin = new JPanel();
        pnlWin.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        //todo - aqui tentar fazer dinamicamente, usando tanto a lista de veiculos dado pelo atributo game , como da estrutura de dados lida do ficheiro

        //Iterable<Racer> listaVeiculos = game.getRacers();


        JLabel sprinter_wins = new JLabel(game.getSprinterWins(),SwingConstants.CENTER);
        sprinter_wins.setPreferredSize(new Dimension(70,50));
        JLabel crawler_wins = new JLabel(game.getCrawlerWins(),SwingConstants.CENTER);
        crawler_wins.setPreferredSize(new Dimension(70,50));
        JLabel robot_wins = new JLabel(game.getRobotWins(),SwingConstants.CENTER);
        robot_wins.setPreferredSize(new Dimension(70,50));

        TitledBorder sprinter_box = BorderFactory.createTitledBorder("sprinter");
        TitledBorder crawler_box = BorderFactory.createTitledBorder("crawler");
        TitledBorder robot_box = BorderFactory.createTitledBorder("robot");

        sprinter_wins.setBorder(sprinter_box);
        crawler_wins.setBorder(crawler_box);
        robot_wins.setBorder(robot_box);

        pnlWin.add(sprinter_wins);
        pnlWin.add(crawler_wins);
        pnlWin.add(robot_wins);

        pnlWin.setBorder(winCountersGroup);


        panelSouth.add(pnlBets);
        panelSouth.add(pnlWin);


    }


    public RacePanel getPanelCenter(){return panelCenter;}

    public String getComboBoxValue(){
        return (String)this.comboVeiculos.getSelectedItem();
    }


}


