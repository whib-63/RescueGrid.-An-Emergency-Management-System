package rescuegrid;
public abstract class Emergency {
    private String id, location, description, status, assignedTeamId;
    private int severity;
    public Emergency(String id, String location, String description, int severity) {
        this.id=id; this.location=location; this.description=description; this.severity=severity;
        status="Pending"; assignedTeamId="Not assigned";
    }
    public abstract String getType();
    public String getDetails() {
        return "ID: "+id+" | Type: "+getType()+" | Location: "+location+
               " | Severity: "+severity+" | Status: "+status;
    }
    public String getId(){return id;} 
    public String getLocation(){return location;}
    public String getDescription(){return description;}
    public int getSeverity(){return severity;}
    public String getStatus(){return status;} 
    public String getAssignedTeamId(){return assignedTeamId;}
    public void setLocation(String v){location=v;}
    public void setDescription(String v){description=v;}
    public void setSeverity(int v){severity=v;} 
    public void setStatus(String v){status=v;}
    public void setAssignedTeamId(String v){assignedTeamId=v;}
}
