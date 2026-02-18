package basicpckg;
class Candidate{
	private int candidateId;
	private String candidateName;
	
	public int getcandidateId() {
		return candidateId;
		
	}
	public void setcandidateId(int candidateId) {
		this.candidateId=candidateId;
	}
	public String getcandidateName() {
		return candidateName;
		
	}
	public void setcandidateName(String candidateName) {
		this.candidateName=candidateName;
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		Candidate ob=new Candidate();
		ob.setcandidateId(100);
		System.out.println(ob.getcandidateId());

	}

}
