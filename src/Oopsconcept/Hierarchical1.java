package Oopsconcept;

import java.util.Scanner;


class Ab
{
	String bikename;
	int model;
	String fuel="pertol";
	String insurance;
	
	}

class Bc extends Ab
{
	String bikename1;
	int model1;
	String fuel="petrol";
	String insurance1;
}

class cd extends Ab
{
	String bikename2;
	int model2;
	String fuel2;
	String insurance2;
}


public class Hierarchical {

	public static void main(String[] asrgs) {
		// TODO Auto-generated method stub
		c j3 = new c();
		//Aa j1 = new Aa();
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE BIKE NAME:");
		j3.bikename=s.next();
		System.out.println("ENTER THE MODEL:");
		j3.model=s.nextInt();
		System.out.println("ENTER THE FUAL:");
		j3.fuel=s.next();
		System.out.println("ENTER THE INSURANCE: YES OR NO:");
		j3.insurance=s.next();
		
		
	//	Ba j2 = new Ba();
		System.out.println("ENTER THE BIKE NAME1:");
		j3.bikename1=s.next();
		System.out.println("ENTER THE MODEL1:");
		j3.model1=s.nextInt();
		System.out.println("ENTER THE INSURANCE1: YES OR NO:");
		j3.insurance1=s.next();
		
		
		System.out.println("ENTER THE BIKE NAME2:");
		j3.bikename2=s.next();
		System.out.println("ENTER THE MODEL2:");
		j3.model2=s.nextInt();
		System.out.println("ENTER THE INSURANCE2: YES OR NO:");
		j3.insurance1=s.next();
				
		
		
		
		
		System.out.println("bikename="+j3.bikename);
		System.out.println("model="+j3.model);
		System.out.println("insurance="+j3.insurance);
		System.out.println("fuel="+j3.fuel);
		System.out.println("bikename1="+j3.bikename1);
		System.out.println("model1="+j3.model1);
		System.out.println("insurance1="+j3.insurance1);
		System.out.println("bikename2="+j3.bikename1);
		System.out.println("model2="+j3.model1);
		System.out.println("insurance2="+j3.insurance1);

		

	}

}
