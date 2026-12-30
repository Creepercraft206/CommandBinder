package Utils;

import de.hgpractice.commandbinder.CommandBinder;

import javax.annotation.Nullable;

public enum Messages {
    PREFIX("Prefix", "§7» §3CommandBinder §8×§7"),
    CMD_ADDED("Cmd-Added", "%prefix% Der §3Befehl §7wurde erfolgreich §3hinzugefügt§7!"),
    CMD_REMOVED("Cmd-Removed", "%prefix% Der §3Befehl §7wurde erfolgreich §3entfernt§7!"),
    CMD_INSERTED("Cmd-Inserted", "%prefix% Der §3Befehl §7wurde erfolgreich §3eingefügt§7!"),
    CMD_SET("Cmd-Set", "%prefix% Der §3Befehl §7wurde erfolgreich §3gesetzt§7!"),
    PERM_ADDED("Perm-Added", "%prefix% Die §3Permission §7wurde erfolgreich §3hinzugefügt§7!"),
    PERM_REMOVED("Perm-Removed", "%prefix% Die §3Permission §7wurde erfolgreich §3entfernt§7!"),
    ONE_TIME_USE_TRUE("OneTimeUse-True", "%prefix% §3OneTimeUse §7wurde erfolgreich auf §3true §7gesetzt!"),
    ONE_TIME_USE_FALSE("OneTimeUse-False", "%prefix% §3OneTimeUse §7wurde erfolgreich auf §3false §7gesetzt!"),
    CONFIRM_TRUE("Confirm-True", "%prefix% §3Confirm §7wurde erfolgreich auf §3true §7gesetzt!"),
    CONFIRM_FALSE("Confirm-False", "%prefix% §3Confirm §7wurde erfolgreich auf §3false §7gesetzt!"),
    CONFIRM_INV_TITLE("§3Item nutzen?"),
    CONFIRM_TRUE_ITEM_NAME("§aJa"),
    CONFIRM_FALSE_ITEM_NAME("§cNein"),
    COOLDOWN_SET("Cooldown-Set", "%prefix% §3Cooldown §7wurde erfolgreich auf §3%cooldown% §7Sekunden gesetzt!"),
    COOLDOWN_REMOVED("Cooldown-Removed", "%prefix% §3Cooldown §7wurde erfolgreich entfernt!"),
    ON_COOLDOWN("On-Cooldown", "%prefix% §cDu musst noch §3%remaining% §cSekunden warten, bevor du dieses Item erneut verwenden kannst."),
    MESSAGE_SET("Message-Set", "%prefix% Die Message §3%type% §7wurde erfolgreich auf \"%message%§r§7\" für dieses Item gesetzt!"),
    MESSAGE_UNSET("Message-Unset", "%prefix% §7Die Message §3%type% §7wurde erfolgreich für dieses Item entfernt!"),
    MESSAGE_RESET("Message-Reset", "%prefix% §7Die Message §3%type% §7wurde erfolgreich auf den §3Systemwert §7zurückgesetzt!"),
    LIST_HEADER("List-Header", "%prefix% §3Commands:"),
    LIST_PERM_HEADER("List-Perm-Header", "%prefix% §3Permissions:"),
    LIST_ITEM_ODD("List-Item-Odd", "§7× §9"),
    LIST_ITEM_EVEN("List-Item-Even", "§7× §b"),
    LIST_ITEM_PLACEHOLDER("List-Item-Placeholder", " §8» §7"),
    HELP_TEXT("""
            %prefix% Help
            §8× §3/commandbinder add <Befehl> §8» §7Fügt einen Befehl hinzu.
            §8× §3/commandbinder remove <ID> §8» §7Entfernt einen Befehl.
            §8× §3/commandbinder insert <ID> <Befehl> §8» §7Fügt einen Befehl an einer bestimmten Stelle hinzu.
            §8× §3/commandbinder set <ID> <Befehl> §8» §7Setzt einen Befehl an einer bestimmten Stelle.
            §8× §3/commandbinder list §8» §7Listet alle Befehle auf.
            §8× §3/commandbinder onetimeuse <true/false> §8» §7Setzt ob das Item beim Nutzen verschwindet.
            §8× §3/commandbinder confirm <true/false> §8» §7Setzt ob eine Bestätigung angezeigt wird.
            §8× §3/commandbinder addperm <Permission> §8» §7Fügt eine Permission hinzu.
            §8× §3/commandbinder removeperm <Permission> §8» §7Entfernt eine Permission.
            §8× §3/commandbinder listperms §8» §7Zeigt alle Permissions eines Items.
            §8× §3/commandbinder placeholders §8» §7Listet alle Platzhalter auf.
            §8× §3/commandbinder customcmds §8» §7Listet alle CustomCommands auf.
            §8× §3/commandbinder setmessage <MessageType> [Message] §8» §7Setzt eine itemspezifische Message oder entfernt diese bei leerem Wert.
            §8× §3/commandbinder resetmessage <MessageType> §8» §7Setzt eine itemspezifische Message auf den Systemwert zurück.
            §8× §3/commandbinder help §8» §7Zeigt diese Hilfe an.
            §8× §3/commandbinder info §8» §7Zeigt Informationen über das Plugin an."""),
    INFO_TEXT("%prefix% Info\n" +
            "§8× §3Version: §8» §7" + CommandBinder.getInstance().getDescription().getVersion() + "\n" +
            "§8× §3Author: §8» §7" + CommandBinder.getInstance().getDescription().getAuthors().get(0) + "\n" +
            "§8× §3Source: §8» §7https://github.com/Creepercraft206/CommandBinder\n" +
            "§8× §3Spigot: §8» §7https://www.spigotmc.org/resources/commandbinder.114872/\n" +
            "§8× §7Plugin-Idee basierend auf dem CommandBinder-Plugin der NeruxVace.de PServer."),
    PLACEHOLDER_TEXT("""
            %prefix% Placeholders
            §8× §3%player% §8» §7Der Name des Spielers
            §8× §3%UUID% §8» §7Die UUID des Spielers
            §8× §3%world% §8» §7Der Name der Welt, in der sich der Spieler befindet
            §8× §3%x% §8» §7Die x-Koordinate des Spielers
            §8× §3%y% §8» §7Die y-Koordinate des Spielers
            §8× §3%z% §8» §7Die z-Koordinate des Spielers
            §8× §3%yaw% §8» §7Der Yaw des Spielers
            §8× §3%pitch% §8» §7Der Pitch des Spielers
            §8× §3%item% §8» §7Der Name des Items in der Hand des Spielers
            §8× §3%amount% §8» §7Die Anzahl des Items in der Hand des Spielers
            §8× §3%slot% §8» §7Der Slot des Items in der Hand des Spielers
            §8× §3%durability% §8» §7Die Haltbarkeit des Items in der Hand des Spielers
            §8× §3%playersOnline% §8» §7Die Anzahl der Spieler online
            §8× §3%block% §8» §7Der Name des Blocks, den der Spieler ansieht
            §8× §3%lookingAt% §8» §7Die Koordinaten des Blocks, den der Spieler ansieht
            §8× §3%year% §8» §7Das aktuelle Jahr
            §8× §3%month% §8» §7Der aktuelle Monat
            §8× §3%day% §8» §7Der aktuelle Tag
            §8× §3%hour% §8» §7Die aktuelle Stunde
            §8× §3%minute% §8» §7Die aktuelle Minute
            §8× §3%second% §8» §7Die aktuelle Sekunde\
            §8× §3%entityuuid% §8» §7Die UUID des Entities, das der Spieler ansieht
            §8× §3%entityname% §8» §7Der Name des Entities, das der Spieler ansieht
            §8× §3%entitytype% §8» §7Der Typ des Entities, das der Spieler ansieht
            §8× §3%entityx% §8» §7Die X Position des Entities, das der Spieler ansieht
            §8× §3%entityy% §8» §7Die Y Position des Entities, das der Spieler ansieht
            §8× §3%entityz% §8» §7Die Z Position des Entities, das der Spieler ansieht
            §8× §3%entityyaw% §8» §7Der Yaw des Entities, das der Spieler ansieht
            §8× §3%entitypitch% §8» §7Der Pitch des Entities, das der Spieler ansieht
            §8× §3%randomNum:<Von>-<Bis>% §8» §7Generiert eine zufällige Zahl zwischen den beiden Grenzen
            §8× §3%score:<Score>% §8» §7Gibt den Wert des angegebenen Scores aus
            §8× §3%math:<Ausdruck>% §8» §7Berechnet den eingegebenen Ausdruck
            §8× §3%math:if(<Abfrage>, <True>, <False>)% §8» §7Gibt den True oder False Wert aus basierend auf dem Ausdruck"""),
    CUSTOM_CMDS_TEXT("""
            %prefix% CustomCommands
            §8× §3!wait <Sekunden> §8» §7Wartet x Sekunden vor Ausführung des nächsten Befehls.
            §8× §3!repeat <Anzahl> §8» §7Führt die nachfolgenden Befehle x Mal aus.
            §8× §3!endrepeat §8» §7Legt das Ende eines !repeat-Befehls fest.
            §8× §3!if <Abfrage> §8» §7Führt die nachfolgenden Befehle aus, sofern die Abfrage stimmt.
            §8× §3!endif §8» §7Legt das Ende eines !if-Befehls fest.
            §8× §3!broadcast <Nachricht> §8» §7Sendet die Nachricht an alle Spieler.
            §8× §3!text <Nachricht> §8» §7Sendet die Nachricht an den Spieler, der das Item benutzt.
            §8× §3!actionbar <Nachricht> §8» §7Sendet die Nachricht an den Spieler, der das Item benutzt in die Actionbar.
            §8× §3!sound <Ton>:<Lautstärke>:<Tonhöhe> §8» §7Spielt den Ton für den Spieler, der das Item benutzt."""),
    NO_PERMS("No-Permissions", "%prefix% §cDazu hast du keine Rechte!"),
    INVALID_ID("Invalid-ID", "%prefix% §cDiese §3ID §cexistiert nicht!"),
    INVALID_PERM("Invalid-Perm", "%prefix% §cDiese §3Permission §cexistiert nicht auf dem Item!"),
    INVALID_COOLDOWN("Invalid-Cooldown", "%prefix% §cDer §3Cooldown §cmuss eine Zahl sein!"),
    NO_CMDS("No-Cmds-On-Item", "%prefix% Es sind §ckeine §7Befehle auf diesem Item gespeichert!"),
    NO_ITEM("No-Item-In-Hand", "%prefix% §cDu musst ein Item in der Hand halten!"),
    USAGE_ADD("%prefix% §7Verwendung: §7/commandbinder add <Befehl>"),
    USAGE_REMOVE("%prefix% §7Verwendung: §7/commandbinder remove <ID>"),
    USAGE_INSERT("%prefix% §7Verwendung: §7/commandbinder insert <ID> <Befehl>"),
    USAGE_SET("%prefix% §7Verwendung: §7/commandbinder set <ID> <Befehl>"),
    USAGE_ADD_PERM("%prefix% §7Verwendung: §7/commandbinder addperm <Permission>"),
    USAGE_REMOVE_PERM("%prefix% §7Verwendung: §7/commandbinder removeperm <Permission>"),
    USAGE_ONE_TIME_USE("%prefix% §7Verwendung: §7/commandbinder onetimeuse <true/false>"),
    USAGE_CONFIRM("%prefix% §7Verwendung: §7/commandbinder confirm <true/false>"),
    USAGE_COOLDOWN("%prefix% §7Verwendung: §7/commandbinder cooldown <Sekunden>"),
    USAGE_SET_MESSAGE("%prefix% §7Verwendung: §7/commandbinder setmessage <MessageType> [Message]"),
    USAGE_RESET_MESSAGE("%prefix% §7Verwendung: §7/commandbinder resetmessage <MessageType>");

    Messages(@Nullable String configKey, String message) {
        this.configKey = configKey;
        this.message = message;
    }

    Messages(String message) {
        this(null, message);
    }

    private final @Nullable String configKey;

    public @Nullable String getConfigKey() {
        return configKey;
    }
    private String message;

    public String getMessage() {
        if (message.contains("%prefix%")) {
            return message.replace("%prefix%", Messages.PREFIX.getMessage());
        }
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUnformattedMessage() {
        return message;
    }
}
