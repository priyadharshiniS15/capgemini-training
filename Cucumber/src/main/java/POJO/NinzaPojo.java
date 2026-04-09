package POJO;

public class NinzaPojo {
	


	    private String createdBy;
	    private String projectName;
	    private String status;
	    private int teamSize;
	    private String createdOn;

	    // Proper Constructor
	    public NinzaPojo (String createdBy, String projectName, String status, int teamSize, String createdOn) {
	        this.createdBy = createdBy;
	        this.projectName = projectName;
	        this.status = status;
	        this.teamSize = teamSize;
	        this.createdOn = createdOn;
	    }

	    // Getters
	    public String getCreatedBy() {
	        return createdBy;
	    }

	    public String getProjectName() {
	        return projectName;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public int getTeamSize() {
	        return teamSize;
	    }

	    public String getCreatedOn() {
	        return createdOn;
	    }
}
