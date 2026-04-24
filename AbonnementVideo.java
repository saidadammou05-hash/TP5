 package TP5;
public class AbonnementVideo extends Abonnement implements Reducible{
	protected boolean optionHD;
	protected boolean option4K;
	protected int score;
	protected double cout;
	public AbonnementVideo(String nom,double prixBase,int nbProfils,boolean optionHD,boolean option4K) {
		super(nom,prixBase,nbProfils);
		this.optionHD=optionHD;
		this.option4K=option4K;
	}
	public double calculerCoutMensuel() {
		cout=10;
		if(optionHD==true) {
			cout+=10;
		}
		if(option4K==true) {
			cout+=20;
		}
	return cout;
	}
	public int calculerScoreSatisfaction() {
		int score=60;
		if(optionHD==true) {
			score+=10;
		}
		if(option4K==true) {
			score+=20;
		}
		if(getNbProfil()>=4){
			score+=10;
		}
		if(score>100) {
			score=100;	
		}
		return score;
	}
	 public boolean EstEligibleReduction(double pourcentage) {
		 if(pourcentage>=30) {
			   return false;
		   }else {
			   return true;
		   }
	 }
	 public double AppliquerReduction(double pourcentage) {
		 if(EstEligibleReduction(pourcentage)) {
			   return cout-(cout*pourcentage/100);
		   }
		   return cout;
	    }
	 public void afficherInfo(){
		   super.afficherInfos();
		   System.out.println("Le cout total est:"+calculerCoutMensuel());
		   System.out.println(" Le score satisfaction est:" +calculerScoreSatisfaction());
	   }
}