package behavioural.template;

abstract class BuildingTemplate{

    public final void createBuildingPlan(){
        layFoundation();
        buildWalls();
        createRoof();
        delegateTaskToDesigner();
    }

    protected abstract void layFoundation();
    protected abstract void buildWalls();
    protected abstract void createRoof();
    protected void delegateTaskToDesigner(){
        System.out.println("Skip Delegation: Paint Walls with blood of enemies");
    };
}

class WoodenHome extends BuildingTemplate{

    @Override
    protected void layFoundation() {
        System.out.println("Chop Wood: Lay wood foundation");
    }

    @Override
    protected void buildWalls() {
        System.out.println("Chop Wood: Build wooden walls");
    }

    @Override
    protected void createRoof() {
        System.out.println("Chop Wood: Create Roof with Wood and Leaves");
    }
}

class GlassHouse extends BuildingTemplate{

    @Override
    protected void layFoundation() {
        System.out.println("Create Foundation with Strongest and Malleable materials known to man...");
    }

    @Override
    protected void buildWalls() {
        System.out.println("Create walls using tempered polycarbonate panels");
    }

    @Override
    protected void createRoof() {
        System.out.println("Use all the money in world to re-create iron mans shield material : Build roof with material");
    }

    @Override
    protected void delegateTaskToDesigner(){
        System.out.println("Designer creates magnificent living space fit for debauchery");
    }
}

public class TemplateRealLifeSolution {

    public static void main(String[] args) {
        BuildingTemplate poorHouse = new WoodenHome();
        poorHouse.createBuildingPlan();

        BuildingTemplate houseOfCommons = new GlassHouse();
        houseOfCommons.createBuildingPlan();
    }
}
