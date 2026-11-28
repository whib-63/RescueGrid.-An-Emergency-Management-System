package rescuegrid;
public class FloodEmergency extends Emergency {
    public FloodEmergency(String id,String location,String description,int severity)
    {
        super(id,location,description,severity);
    }
    public String getType(){
        return "Flood";
    }
}
