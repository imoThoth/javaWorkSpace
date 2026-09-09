package creational.singleton;

class CitizenRecords{
    private static CitizenRecords recordInstance;

    private CitizenRecords(){

    }

    public static CitizenRecords createCitizenRegistry(){
        if(recordInstance == null){
            recordInstance = new CitizenRecords();
        }

        return recordInstance;
    }

    public void register(String name){
        System.out.println("New Record For: " + name);
    }
}

public class GovernementRecordsSolution {

    public static void main(String[] args) {

        CitizenRecords greenwichRegistry = CitizenRecords.createCitizenRegistry();
        greenwichRegistry.register("Jacob");
    }
}
