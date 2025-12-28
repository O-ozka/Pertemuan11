enum level {
    BEGINNER(0),
    INTERMEDIATE(100),
    EXPERT(500);

    //Field
    private int poin;

    //Constructor 
    level(int poin){
        this.poin = poin;
    }

    // Getter
    public int getPoin() {
        return poin;
    }
}

public class Enum {

    public static void main(String[] args) {
     level levelMahasiswa = level.BEGINNER;
     
     System.out.println("\nLevel: " + levelMahasiswa);
     System.out.println("Poin: " + levelMahasiswa.getPoin());

     // Cek semua level
     System.out.println("\n== Semua Level ==");
     for(level l : level.values()){
        System.out.println(l+" - "+l.getPoin());
     }
    }
}
//Buatlah enum bernama Level dengan nilai BEGINNER, INTERMEDIATE, EXPERT. Setiap level memiliki poin minimum (0, 100, 500).