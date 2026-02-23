
class EducationalEndowment extends Endowment {
    private String educationalInstitution;
    private String educationalDivision;
    
    

    
    public String getEducationalInstitution() {
		return educationalInstitution;
	}




	public void setEducationalInstitution(String educationalInstitution) {
		this.educationalInstitution = educationalInstitution;
	}




	public String getEducationalDivision() {
		return educationalDivision;
	}




	public void setEducationalDivision(String educationalDivision) {
		this.educationalDivision = educationalDivision;
	}

	public EducationalEndowment(String endowmentId, String holderName, String endowmentType, String registrationDate,
			String educationalInstitution, String educationalDivision) {
		super(endowmentId, holderName, endowmentType, registrationDate);
		this.educationalInstitution = educationalInstitution;
		this.educationalDivision = educationalDivision;
	}




	@Override
    public double calculateEndowment() {
        String division = educationalDivision.toLowerCase();
        if (division.equals("school")) return 30000;
        if (division.equals("undergraduate")) return 60000;
        if (division.equals("postgraduate")) return 90000;
        return 0;
    }
}

