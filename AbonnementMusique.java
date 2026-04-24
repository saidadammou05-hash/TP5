package TP5;
public class AbonnementMusique extends Abonnement implements Reducible{
	protected int nbPlaylist;
	protected boolean optionOffline;
	protected double cout;
	protected int score;
	
	public AbonnementMusique(String nom,double prixBase,int nbProfils,int nbPlaylist,boolean optionOffline) {
		super(nom,prixBase,nbProfils);
		this.nbPlaylist=nbPlaylist;
		this.optionOffline=optionOffline;
	}
	public double calculerCoutMensuel() {
		cout =10;
		if(optionOffline==true) {
			cout+=15;
		}
    return cout;
	}
	public int calculerScoreSatisfaction() {
		score=50;
		if(nbPlaylist>20) {
			score+=20;
		}
		if(optionOffline==true) {
			score+=20;
		}
		if(getNbProfil()>1) {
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
	public void afficherInfo() {
		super.afficherInfos();
		System.out.println("Le cout total est:"+calculerCoutMensuel());
		System.out.println(" Le score satisfaction est:" +calculerScoreSatisfaction());
	}
}
