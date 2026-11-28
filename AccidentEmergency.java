package rescuegrid;
public class AccidentEmergency extends Emergency {
    public AccidentEmergency(String id,String location,String description,int severity)
    {
        super(id,location,description,severity);
    }
    public String getType(){
        return "Accident";
    }
}
