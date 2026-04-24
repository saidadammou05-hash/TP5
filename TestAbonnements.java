package TP5;
public class TestAbonnements {
    public static void main(String[] args) {

        Abonnement[] t = new Abonnement[3];

        t[0] = new AbonnementVideo("Netflix", 40, 4, true, true);
        t[1] = new AbonnementMusique("Azhiri", 50, 2, 30, true);
        t[2] = new AbonnementJeux("Game", 23, 3, 90, 60);

    
        for (Abonnement a : t) {
        	a.afficherInfos();
            
            double cout = a.calculerCoutMensuel();
            System.out.println(" le Coût mensuel : " + cout);

            double score = a.calculerScoreSatisfaction();
            System.out.println(" le Score satisfaction : " + score);
        }
        Reducible[] reducibles = {
            (Reducible) t[0],
            (Reducible) t[1]
        };
       
        for (Reducible r : reducibles) {
            System.out.println("le cout après réduction 20%: " + r.AppliquerReduction(20));
        } 
        
        for (Reducible r : reducibles) {
            System.out.println("le cout après réduction  50%: " + r.AppliquerReduction(50));
        }
    }
}