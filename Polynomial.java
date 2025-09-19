public class Polynomial{
    double [] coef;
    public Polynomial(){
        coef = new double[1];
		coef[0]=0;
    }
    public Polynomial(double [] given_coef){
		int len = given_coef.length;
		coef = new double[len];
        for (int i=0; i<len; i++){
			coef[i] = given_coef[i];
		}
    }
    public Polynomial add(Polynomial poly){
		int len_1 = poly.coef.length;
		int len_2 = coef.length;
		int len_long = Math.max(len_1, len_2);
		int len_short = Math.min(len_1, len_2);
		double [] new_coef = new double[len_long];
		for (int i=0; i<len_short; i++){
            new_coef[i]=coef[i]+poly.coef[i];
		}
		if (len_1 >= len_2){
			for (int i=len_short; i<len_long; i++){
				new_coef[i]=poly.coef[i];
				}
		}
		if (len_1 < len_2){
			for (int i=len_short; i<len_long; i++){
				new_coef[i]=coef[i];
				}
		}
		Polynomial new_poly = new Polynomial(new_coef);
        return new_poly;
    }
    public double evaluate(double x){
		double sum = 0;
		int len = coef.length;
		for (int i=0; i<len; i++){
			sum += Math.pow(x, i)*coef[i];
		}
		return sum;
    }
    public boolean hasRoot(int root){
        double sum = this.evaluate((double)root);
		if (sum == 0){
			return true;
		}
		return false;
	}
}

