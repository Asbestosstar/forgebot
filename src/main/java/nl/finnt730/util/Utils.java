package nl.finnt730.util;

import net.dv8tion.jda.api.entities.Message;

import java.util.regex.Pattern;

public class Utils {

    private static final Pattern caPastePattern = Pattern.compile("p\\.kdan\\.dev");
    private static final Pattern modpackLine = Pattern.compile("Mod list changes on top of the modpack");
    private static final Pattern latestLaunch = Pattern.compile("Mod list changes after the latest successful launch");
    public static final String youAreInTheWrongChannel = "This channel is not for user support. Please move to <#1129069799545241703> for assistance. If you have a game log or crash report available, please put them there as well.";

    public static boolean isProbablyCADump(Message message) {
        String raw = message.getContentRaw();
        long linkPatterns = caPastePattern.matcher(raw).results().count();
        if (linkPatterns < 3) return false; // If under 3 this cannot be a CA post as there are ALWAYS at least 3
        long diffPattern = modpackLine.matcher(raw).results().count() + latestLaunch.matcher(raw).results().count();
        return linkPatterns + diffPattern >= 4;
        // A CA dump has several CA Paste links, or enough CA Paste links combined
        // with the standard mod-difference markers.
    }

}
