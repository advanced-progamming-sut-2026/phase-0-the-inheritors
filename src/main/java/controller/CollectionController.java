package controller;

import model.AppState;
import model.User;
import model.enums.PlantType;
import model.enums.ZombieType;
import repository.PlantDataRepository;
import service.CollectionService;
import view.ConsoleView;

import java.util.List;

/**
 * کنترلر منوی کلکسیون.
 * نمایش گیاهان و زامبی‌ها، ارتقا و خرید گیاه.
 */
public class CollectionController {

    private final CollectionService collectionService;
    private final AppState appState;
    private final ConsoleView view;

    public CollectionController(CollectionService collectionService,
                                AppState appState, ConsoleView view) {
        this.collectionService = collectionService;
        this.appState = appState;
        this.view = view;
    }

    /** دستور "menu collection show-plants" */
    public void showUnlockedPlants() {
        User currentUser = appState.getCurrentUser();

        view.printInfo("══════════════════════════════════════════════════════════════\n" +
                "                          UNLOCKED PLANTS                          \n" +
                "══════════════════════════════════════════════════════════════");

        for(String plantName : currentUser.getUnlockedPlants()){
            view.printInfo(plantName);
        }

        view.printInfo("══════════════════════════════════════════════════════════════");

    }

    /** دستور "menu collection show-all-plants" */
    public void showAllPlants() {
        List<PlantType> allPlants = collectionService.getAllPlants();

        view.printInfo("══════════════════════════════════════════════════════════════\n" +
                "                          All PLANTS                          \n" +
                "══════════════════════════════════════════════════════════════");

        for(PlantType plantType : allPlants){
            view.printInfo(plantType.name());
        }

        view.printInfo("══════════════════════════════════════════════════════════════");
    }

    /** دستور "menu collection show-zombies" */
    public void showSeenZombies() {
        User currentUser = appState.getCurrentUser();

        view.printInfo("══════════════════════════════════════════════════════════════\n" +
                "                          SEEN ZOMBIES                          \n" +
                "══════════════════════════════════════════════════════════════");

        for(String seenZombie : currentUser.getSeenZombies()){
            view.printInfo(seenZombie);
        }

        view.printInfo("══════════════════════════════════════════════════════════════");
    }

    /** دستور "menu collection show-all-zombies" */
    public void showAllZombies() {
        List<ZombieType> allZombies = collectionService.getAllZombies();

        view.printInfo("══════════════════════════════════════════════════════════════\n" +
                "                          All ZOMBIES                          \n" +
                "══════════════════════════════════════════════════════════════");

        for(ZombieType zombieType : allZombies){
            view.printInfo(zombieType.name());
        }

        view.printInfo("══════════════════════════════════════════════════════════════");

    }

    /** دستور "menu collection show-plant -p <name>" */
    public void showPlantDetails(String plantName) {
        PlantDataRepository.PlantStats plantStats = collectionService.getPlantDataRepository().getByName(plantName);

        view.printInfo("══════════════════════════════════════════════════════════════");

        String result = "name: " + plantStats.name + "\nfamily: " + plantStats.family +
                " - sun cost: " + plantStats.sunCost + " - current health: " + plantStats.baseHp +
                " - recharge time: " + plantStats.rechargeSeconds;

        if(!plantStats.tags.isEmpty()){
            result += "\n" + "tags: " + plantStats.tags.get(0);
            for(int i = 1 ; i < plantStats.tags.size() ; i++){
                result += "," + plantStats.tags.get(i);
            }
        }

        view.printInfo(result);
        view.printInfo("══════════════════════════════════════════════════════════════");
    }

    /** دستور "menu collection show-zombie -z <name>" */
    public void showZombieDetails(String zombieName) { }

    /** دستور "menu collection upgrade-plant -p <name>" */
    public void upgradePlant(String plantName) { }

    /** دستور "menu collection purchase-plant -p <name>" */
    public void purchasePlant(String plantName) {
        User currentUser = appState.getCurrentUser();

        if(currentUser.getCoins() < 2000){
            view.printError("You don't have enough coins.");
            return;
        }

        for(String unlockPlant : currentUser.getUnlockedPlants()){
            if(unlockPlant.equalsIgnoreCase(plantName)){
                view.printError("You already have this plant.");
                return;
            }
        }

        PlantType plantType = collectionService.turnPlantNameToPlantType(plantName);
        collectionService.purchasePlant(currentUser,plantType);
        view.printSuccess("You have successfully purchased this plant.");
    }
}
