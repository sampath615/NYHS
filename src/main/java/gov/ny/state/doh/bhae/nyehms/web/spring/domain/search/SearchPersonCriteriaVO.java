package gov.ny.state.doh.bhae.nyehms.web.spring.domain.search;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SearchPersonCriteriaVO {

	private String stateNo;
	private String firstName;
	private String lastName;
	private String ssn;
	private String nysid;
	private String din;
	private String cityNo;
	private String dateOfDeath;
	private String dateOfBirth;
	private String flaggedSameOrBadInd;
    private String searchId;
	
	//Set the text value of the date for the JSP page field integration.
	private String dateOfDeathTextValue="";
	private String dateOfBirthTextValue="";

    @Override
	public String toString() {
		return "SearchPersonCriteriaVO [stateNo=" + stateNo + ", firstName=" + firstName + ", lastName=" + lastName + ", ssn=" + ssn + ", nysid=" + nysid + ", "
				+ "din=" + din + ", dateOfDeath=" + dateOfDeath + ", dateOfBirth=" + dateOfBirth + ", dateOfDeathTextValue=" + dateOfDeathTextValue + ", "
						+ "dateOfBirthTextValue=" + dateOfBirthTextValue + ", flaggedSameOrBadInd=" + flaggedSameOrBadInd + ", searchId=" + searchId + "]";
	}
	
	
}
