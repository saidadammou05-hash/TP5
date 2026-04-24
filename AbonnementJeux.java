
package TP5;
public class AbonnementJeux extends Abonnement {
	protected int nbJeuxInclus;
	protected int heuresJeuxParMois;
	protected double cout;
	protected int score;
	public AbonnementJeux(String nom,double prixBase,int nbProfils,int nbJeuxInclus,int heuresJeuxParMois) {
		super(nom,prixBase,nbProfils);
		this.nbJeuxInclus=nbJeuxInclus;
		this.heuresJeuxParMois=heuresJeuxParMois;
	}
	public double calculerCoutMensuel() {
		cout=10;
		if(nbJeuxInclus>50) {
			cout+=25;
		}
		if(heuresJeuxParMois>40) {
			cout+=15;
		}
		return cout;
	}
	public int calculerScoreSatisfaction() {
		int score=40;
		if(nbJeuxInclus>30) {
			score+=20;
		}
		if(heuresJeuxParMois>20) {
			score+=20;
		}
		if(getNbProfil()>2) {
			score+=10;
		}
		if(score>100) {
			score=100;
		}
		return score;
	}
	public void afficherInfos() {
		super.afficherInfos();
		System.out.println("Le cout total est:"+calculerCoutMensuel());
		System.out.println(" Le score satisfaction est:" +calculerScoreSatisfaction());
	}

}