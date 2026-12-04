package rescuegrid;
public class Mission {
    private String emergencyId,type,teamId,teamName,location,result;
    public Mission(String emergencyId,String type,String teamId,String teamName,String location,String result){
        this.emergencyId=emergencyId;
        this.type=type;
        this.teamId=teamId;
        this.teamName=teamName;
        this.location=location;
        this.result=result;
    }
    public String getEmergencyId()
    {
        return emergencyId;
    }
    public String getType()
    {
        return type;
    }
    public String getTeamId()
    {
        return teamId;
    }
    public String getTeamName()
    {
        return teamName;
    }
    public String getLocation()
    {
        return location;
    }
    public String getResult()
    {
        return result;
    
    }
}
