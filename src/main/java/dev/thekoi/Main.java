package dev.thekoi;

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

    // Config
    private static final String botToken = "MTUzOTMzNjk2NzQyMTE2NTU5OA.GFERXa.pXvogMh0peneI_oenJ64VQ0j5Yuh7XSB6JhhLk";
    public static final String outputFolder = "files";

    // Variables
    private static JDA jda;

    // Runner
    static void main() {
        try {
            jda = JDABuilder.createDefault(botToken)
                    .addEventListeners(new Listener())
                    .enableIntents(List.of(GatewayIntent.DIRECT_MESSAGES, GatewayIntent.MESSAGE_CONTENT))
                    .build().awaitReady();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Register commands
        jda.updateCommands()
                .addCommands(
                        Commands.context(Command.Type.MESSAGE, "Download all files")
                                .setIntegrationTypes(IntegrationType.USER_INSTALL)
                                .setContexts( InteractionContextType.GUILD, InteractionContextType.BOT_DM, InteractionContextType.PRIVATE_CHANNEL)
                )
                .queue();
    }

    // Getter
    public static JDA getJda() {
        return jda;
    }

    // Easy error reply
    public static void easyErrorReply(int code, String message, IReplyCallback event) {
        event.reply(String.format("`%s` - %s", code, message)).setEphemeral(true).queue();
    }

}
