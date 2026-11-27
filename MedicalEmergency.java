package rescuegrid;
public class MedicalEmergency extends Emergency {
    public MedicalEmergency(String id,String location,String description,int severity)
    {
        super(id,location,description,severity);
    }
    
    public String getType()
    {
        return "Medical";
    }
}
