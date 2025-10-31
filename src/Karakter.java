
class Karakter implements TampilkanStat {
    private String name;
    private String atribut;
    private double CDM;
    private double CR;
    private int attack;
    private int defense;
    private int hp;


    Karakter(String name, String atribut, double CDM, double CR, int attack, int defense, int hp){
        this.setName(name);
        this.setAtribut(atribut);
        this.setCDM(CDM);
        this.setCR(CR);
        this.setAttack(attack);
        this.setDefense(defense);
        this.setHp(hp);
    }


    @Override
    public void displayinfo(){
        System.out.println("Nama Karakter   : "+ getName());
        System.out.println("Atribut         : "+ getAtribut());
        System.out.println("HP              : "+ getHp());
        System.out.println("ATK             : "+ getAttack());
        System.out.println("DEF             : "+ getDefense());
        System.out.println("Crit.Rate       : "+ getCR() + "%");
        System.out.println("Crit.DMG        : "+ getCDM() +"%");
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getAtribut() {
        return atribut;
    }


    public void setAtribut(String atribut) {
        this.atribut = atribut;
    }


    public double getCDM() {
        return CDM;
    }


    public void setCDM(double CDM) {
        this.CDM = CDM;
    }


    public double getCR() {
        return CR;
    }


    public void setCR(double CR) {
        this.CR = CR;
    }


    public int getAttack() {
        return attack;
    }


    public void setAttack(int attack) {
        this.attack = attack;
    }


    public int getDefense() {
        return defense;
    }


    public void setDefense(int defense) {
        this.defense = defense;
    }


    public int getHp() {
        return hp;
    }


    public void setHp(int hp) {
        this.hp = hp;
    }
}
