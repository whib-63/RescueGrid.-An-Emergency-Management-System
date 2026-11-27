package rescuegrid;
public class FireEmergency extends Emergency {
    public FireEmergency(String id,String location,String description,int severity)
    {
        super(id,location,description,severity);
    }
    public String getType()
    {
        return "Fire";
    }
}
