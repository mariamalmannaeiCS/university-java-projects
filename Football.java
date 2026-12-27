public class Football {
    private String tname;
    private int wins;
    private  int losses;

    public Football(String tn,int w,int l){
        this.tname=tn;
        this.wins=w;
        this.losses=l;

    }

    public String gettname() {

        if(wins < 0) {
            this.wins = 0;

        }
        else if (wins > 0) {
            this.wins = wins;
        }



        if (losses > 0) {
            this.losses = 0;

        } if (losses < 0) {
            this.losses = losses;


        }
        return tname;


    }
    public String getfname() {
        return this.tname;
    }
    public int getwins() {
        return this.wins;
    }
    public int getlosses() {
        return this.losses;
    }



    public void setWins(){
        this.wins++;

    }
    public void setLosses(){
        this.losses++;
    }

    public boolean hasgoodrecord(){
        return wins>losses;
    }

    public boolean equals(Football other){
return tname.equals(other.gettname());
    }

    public void printinfo(){
        System.out.println("Team Name:"+tname);
        System.out.println("Wins:"+wins);
        System.out.println("Losses:"+losses);
    }



}


