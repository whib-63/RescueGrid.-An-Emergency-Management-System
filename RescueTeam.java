package rescuegrid;
public class RescueTeam {
    private String id,name,teamType;
    private boolean available=true;
    public RescueTeam(String id,String name,String teamType){this.id=id;this.name=name;this.teamType=teamType;}
    public String getId(){return id;} public String getName(){return name;}
    public String getTeamType(){return teamType;} public boolean isAvailable(){return available;}
    public void setAvailable(boolean value){available=value;}
}
