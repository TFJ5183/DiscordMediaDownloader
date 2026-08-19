package dev.thekoi;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.IntegrationType;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.callbacks.IReplyCallback;
import net.dv8tion.jda.api.interactions.commands.Command;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.List;

public class Main {

    // Variables
    private static final Dotenv dotenv = Dotenv.load();

    // Config
    private static final String botToken = getEnv("BOT_TOKEN");
    public static final String outputFolder = getEnv("OUTPUT_FOLDER");

    // Runner
    static void main() throws InterruptedException {
        // Creates jwt entity
        JDA jda = JDABuilder.createDefault(botToken)
                .addEventListeners(new Listener())
                .enableIntents(List.of(GatewayIntent.DIRECT_MESSAGES, GatewayIntent.MESSAGE_CONTENT))
                .build();

        // Awaits
        jda.awaitReady();

        // Register commands
        jda.updateCommands()
                .addCommands(
                        Commands.context(Command.Type.MESSAGE, "Download all files")
                                .setIntegrationTypes(IntegrationType.USER_INSTALL)
                                .setContexts(InteractionContextType.GUILD, InteractionContextType.BOT_DM, InteractionContextType.PRIVATE_CHANNEL)
                )
                .queue();
    }

    // Easy error reply
    public static void easyErrorReply(int code, String message, IReplyCallback event) {
        event.reply(String.format("`%s` - %s", code, message)).setEphemeral(true).queue();
    }

    // Gets key from environment
    public static String getEnv(String key) {
        return dotenv.get(key);
    }

}
