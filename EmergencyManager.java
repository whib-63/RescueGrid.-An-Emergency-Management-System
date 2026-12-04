package rescuegrid;
public class EmergencyManager {
    private Emergency[] emergencies=new Emergency[100];
    private RescueTeam[] teams=new RescueTeam[50];
    private Mission[] missions=new Mission[100];
    private int emergencyCount=0,teamCount=0,missionCount=0;

    public boolean addEmergency(Emergency e){
        if(emergencyCount==emergencies.length || findEmergency(e.getId())!=null)return false;
        emergencies[emergencyCount++]=e;return true;
    }
    public boolean addTeam(RescueTeam t){
        if(teamCount==teams.length || findTeam(t.getId())!=null)return false;
        teams[teamCount++]=t;return true;
    }
    public Emergency findEmergency(String id){
        for(int i=0;i<emergencyCount;i++)if(emergencies[i].getId().equalsIgnoreCase(id))return emergencies[i];
        return null;
    }
    public RescueTeam findTeam(String id){
        for(int i=0;i<teamCount;i++)if(teams[i].getId().equalsIgnoreCase(id))return teams[i];
        return null;
    }
    public boolean deleteEmergency(String id){
        for(int i=0;i<emergencyCount;i++)if(emergencies[i].getId().equalsIgnoreCase(id)){
            if(!"Not assigned".equals(emergencies[i].getAssignedTeamId())){
                RescueTeam t=findTeam(emergencies[i].getAssignedTeamId());if(t!=null)t.setAvailable(true);
            }
            for(int j=i;j<emergencyCount-1;j++)emergencies[j]=emergencies[j+1];
            emergencies[--emergencyCount]=null;return true;
        }return false;
    }
    public boolean assignTeam(String emergencyId,String teamId){
        Emergency e=findEmergency(emergencyId);RescueTeam t=findTeam(teamId);
        if(e==null||t==null||!t.isAvailable()||!"Pending".equals(e.getStatus()))return false;
        e.setAssignedTeamId(t.getId());e.setStatus("Assigned");t.setAvailable(false);return true;
    }
    public boolean updateStatus(String id,String status){
        Emergency e=findEmergency(id);if(e==null)return false;
        if("Completed".equals(status)){
            if(!"Assigned".equals(e.getStatus()))return false;
            RescueTeam t=findTeam(e.getAssignedTeamId());
            if(missionCount<missions.length)missions[missionCount++]=new Mission(e.getId(),e.getType(),
                e.getAssignedTeamId(),t==null?"Unknown":t.getName(),e.getLocation(),"Completed");
            if(t!=null)t.setAvailable(true);e.setStatus("Completed");return true;
        }
        if("Pending".equals(status)&&"Assigned".equals(e.getStatus())){
            RescueTeam t=findTeam(e.getAssignedTeamId());if(t!=null)t.setAvailable(true);
            e.setAssignedTeamId("Not assigned");e.setStatus("Pending");return true;
        }
        return "Pending".equals(status)&&"Pending".equals(e.getStatus());
    }
    public Emergency[] getEmergencies(){Emergency[] a=new Emergency[emergencyCount];for(int i=0;i<emergencyCount;i++)a[i]=emergencies[i];return a;}
    public RescueTeam[] getTeams(){RescueTeam[] a=new RescueTeam[teamCount];for(int i=0;i<teamCount;i++)a[i]=teams[i];return a;}
    public Mission[] getMissions(){Mission[] a=new Mission[missionCount];for(int i=0;i<missionCount;i++)a[i]=missions[i];return a;}
    public int getEmergencyCount(){return emergencyCount;}
    public int getPendingCount(){return countStatus("Pending");}
    public int getAssignedCount(){return countStatus("Assigned");}
    public int getCompletedCount(){return countStatus("Completed");}
    public int getAvailableTeamCount(){int n=0;for(int i=0;i<teamCount;i++)if(teams[i].isAvailable())n++;return n;}
    private int countStatus(String s){int n=0;for(int i=0;i<emergencyCount;i++)if(s.equals(emergencies[i].getStatus()))n++;return n;}
    public int countType(String type){int n=0;for(int i=0;i<emergencyCount;i++)if(type.equals(emergencies[i].getType()))n++;return n;}
}
