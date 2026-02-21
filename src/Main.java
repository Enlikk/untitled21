import singleton.*;
import builder.*;
import prototype.*;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("===== SINGLETON TEST =====");
        Logger logger = Logger.getInstance();
        LoggerConfig.loadConfig(logger);

        logger.setLogLevel(LogLevel.INFO);
        logger.log("Info message", LogLevel.INFO);
        logger.log("Warning message", LogLevel.WARNING);
        logger.log("Error message", LogLevel.ERROR);

        System.out.println("Reading only ERROR logs:");
        LogReader.read(LogLevel.ERROR);

        System.out.println("\n===== BUILDER TEST =====");
        IReportBuilder builder = new TextReportBuilder();
        ReportDirector director = new ReportDirector();
        director.construct(builder);
        Report report = builder.getReport();
        report.export();

        System.out.println("\n===== PROTOTYPE TEST =====");
        GameCharacter hero = new GameCharacter();
        hero.health = 100;
        hero.weapon = new Weapon(50);
        hero.armor = new Armor(30);
        hero.skills.add(new Skill("Fireball"));

        GameCharacter clone = hero.clone();
        clone.health = 200;

        System.out.println("Original hero health: " + hero.health);
        System.out.println("Cloned hero health: " + clone.health);
    }
}