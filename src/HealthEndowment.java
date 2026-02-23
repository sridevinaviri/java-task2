public  class HealthEndowment extends Endowment {
	private String healthCareCenter;
	private int holderAge;
	public String getHealthCareCenter() {
		return healthCareCenter;
	}
	public void setHealthCareCenter(String healthCareCenter) {
		this.healthCareCenter = healthCareCenter;
	}
	public int getHolderAge() {
		return holderAge;
	}
	public void setHolderAge(int holderAge) {
		this.holderAge = holderAge;
	}
	public HealthEndowment(String endowmentId, String holderName, String endowmentType, String registrationDate,
			String healthCareCenter, int holderAge) {
		super(endowmentId, holderName, endowmentType, registrationDate);
		this.healthCareCenter = healthCareCenter;
		this.holderAge = holderAge;
	}
	
	@Override
	public double calculateEndowment() {
		double endowmentAmt=0;
		if(holderAge<=30) {
			endowmentAmt=120000;
		
		}
		else if(holderAge>30 && holderAge<60) {
			endowmentAmt=200000;
		}
		else if(holderAge>=60) {
			endowmentAmt=500000;
			
		}
		
		
		return calculateEndowment() ;
		
	}
	

}
