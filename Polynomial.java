import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Polynomial{
    double [] coef;
	int [] expo; //for 6-2x+5x3, coef=[6,-2,5], expo=[0,1,3]
    public Polynomial(){
        coef = new double[0];
		expo = new int[0];
    }
    public Polynomial(double [] given_coef,int [] given_expo){
		int len = given_coef.length;
		coef = new double[len];
		expo = new int[len];
        for (int i=0; i<len; i++){
			coef[i] = given_coef[i];
			expo[i] = given_expo[i];
		}
    }
	public Polynomial(File file) throws IOException{
		try{
			BufferedReader content = new BufferedReader(new FileReader(file));
			String text = content.readLine();
			content.close();
			StringBuilder text_copy = new StringBuilder("");
			for (int i=0; i<text.length(); i++){ //text:"5-3x2+7x8" -> text_copy:"5+-3x2+7x8"
				if (text.charAt(i) == '-'){
					text_copy.append("+");
				}
				text_copy.append(text.charAt(i));
			}
			String [] text_array = text_copy.toString().split("\\+"); //split "5+-3x2+7x8" to ["5","-3x2","7x8"]
			coef = new double[text_array.length];
			expo = new int[text_array.length];
			for (int i=0; i<text_array.length; i++){
				String [] temp_array = text_array[i].split("x");
				if (temp_array.length == 1){
					coef[i] = Double.parseDouble(temp_array[0]);
					expo[i] = 0;
				}
				else if (temp_array.length > 1){
					coef[i] = Double.parseDouble(temp_array[0]);
					expo[i] = Integer.parseInt(temp_array[1]);
				}
			}
		}
		catch (FileNotFoundException e){
			System.out.println(e.getMessage());
		}
		catch(IOException e){
            System.out.println(e.getMessage());
        }
	}
    public Polynomial add(Polynomial poly){
		int len_this = coef.length;
		int len_poly = poly.coef.length;
		double [] temp_coef = new double[len_this+len_poly];
		int [] temp_expo = new int[len_this+len_poly];
		int index = 0;
		boolean redundant = false;
		while (index < len_this){ //copy "this" to temporary arrays
			temp_coef[index] = coef[index];
			temp_expo[index] = expo[index];
			index++;
		}
		int x = len_this; //x will store the actual length of temporary arrays (length without -1s)
		index = 0;
		while (index < len_poly){ //copy "poly" to temporary arrays
		    redundant = false;
			for (int i=0; i<len_this; i++){ //if "this" already has such exponent, we don't want redundant
				if (temp_expo[i] == poly.expo[index]){
					temp_coef[i] += poly.coef[index];
					redundant=true;
					break;
				}
			}
			if (redundant == false){ //if "this" doesn't have such exponent, "append" to temporary arrays
				temp_coef[x] = poly.coef[index];
				temp_expo[x] = poly.expo[index];
				x++;
			}
			index++;
		}
		
		double [] new_coef = new double[x];
		int [] new_expo = new int[x];
		for (int i=0; i<x; i++){
            new_coef[i]=temp_coef[i];
			new_expo[i]=temp_expo[i];
		}
		
		Polynomial new_poly = new Polynomial(new_coef, new_expo);
        return new_poly;
    }
    public double evaluate(double x){
		double sum = 0;
		int len = coef.length;
		for (int i=0; i<len; i++){
			sum += Math.pow(x, expo[i])*coef[i];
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
	public Polynomial multiply(Polynomial poly){
		int len_this = coef.length;
		int len_poly = poly.coef.length;
		double [] temp_coef = new double[len_this*len_poly];
		int [] temp_expo = new int[len_this*len_poly];
		boolean redundant = false;
		int x = 0; //x will record the actual length of temp_coef and temp_expo
		
		for (int t=0; t<len_this; t++){
			for (int p=0; p<len_poly; p++){
				redundant = false;
				for (int i=0; i<temp_expo.length; i++){
					if (temp_expo[i] == expo[t]+poly.expo[p]){
						temp_coef[i] += coef[t]*poly.coef[p];
						redundant = true;
						break;
					}
				}
				if (redundant == false){
					temp_expo[x] = expo[t] + poly.expo[p];
					temp_coef[x] = coef[t] * poly.coef[p];
					x++;
				}
			}
		}
		
		double [] new_coef = new double[x];
		int [] new_expo = new int[x];
		for (int i=0; i<x; i++){
            new_coef[i]=temp_coef[i];
			new_expo[i]=temp_expo[i];
		}
		
		Polynomial new_poly = new Polynomial(new_coef, new_expo);
        return new_poly;
	}
	public void saveToFile(String filename) throws IOException{
		FileWriter file = new FileWriter(filename, true);
		for (int i=0; i<coef.length; i++){
			if (i>0 && coef[i]>0){ //if it's not the beginning of the polynomial, and the coef is not negative
				file.write("+"); //then we need to add a "+" to connect with the prioer part
			}
			if (expo[i] == 0){
				file.write(Double.toString(coef[i]));
			}
			else{
				file.write(Double.toString(coef[i]));
				file.write("x");
				file.write(Integer.toString(expo[i]));
			}
		}
		file.close();
	}
}

