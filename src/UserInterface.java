import java.util.Scanner;

public class UserInterface {
	public static void main(String []args) {
		Scanner sc= new Scanner(System.in);
		String  endowmentId="";
		int  endowmentAmt=0;
		String holderName="";
		String endowmentType = "";
		String registrationDate="";
		String educationalInstitution="";
		String educationalDivision="";
		String healthCareCenter="";
		int holderAge =0;
		
		Endowment endowment =null;
		
		System.out.println("Enter Endowment Id :");
		endowmentId=sc.nextLine() ;
		System.out.println("Enter Holder name :");
		holderName=sc.nextLine();
		System.out.println("Enter EndowmentType:");
		endowmentType=sc.nextLine();
		System.out.println("Enter Registration Date:");
		registrationDate=sc.nextLine();
		
		if(endowmentType.equalsIgnoreCase("educational")) {
			System.out.println("Enter Educational Institution:");
			educationalInstitution=sc.nextLine();
			System.out.println("Enter EducationalDivision:");
			educationalDivision=sc.nextLine();
			//endowment = new EducationalEndowment(endowmentId, holderName, endowmentType, registrationDate, educationalInstitution, educationalDivision);
			endowment = new EducationalEndowment(endowmentId, holderName, endowmentType, registrationDate, educationalInstitution, educationalDivision);
			System.out.println("Endowment Amount:%.2f"+endowment.calculateEndowment());
			
			
		
		
				
		}
		else if(endowmentType.equalsIgnoreCase("health")) {
				
		System.out.println("Enter Health Care Center:");
		healthCareCenter=sc.nextLine();
		System.out.println("Enter Holder Age:");
		holderAge=Integer.parseInt(sc.nextLine());
		endowment = new HealthEndowment(endowmentId, holderName, endowmentType, registrationDate,healthCareCenter,holderAge);
		
		System.out.println("Endowment Amount:%.2f"+endowment.calculateEndowment());
		}
		else
		{
			System.out.println(endowmentType+ "is invalid endowment type");
		}
		
		
		
		
		
		
	}

	}
