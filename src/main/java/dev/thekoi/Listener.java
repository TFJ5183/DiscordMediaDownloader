package dev.thekoi;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.interaction.command.MessageContextInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Listener extends ListenerAdapter {

    // Variables
    private static final Logger LOG = LoggerFactory.getLogger(Listener.class);

    // On message context
    @Override
    public void onMessageContextInteraction(MessageContextInteractionEvent event) {
        if (!event.getName().equals("Download all files")) {
            return;
        }

        // Variables
        Message message = event.getTarget();
        List<Message.Attachment> attachments = message.getAttachments();

        // No files
        if (attachments.isEmpty()) {
            Main.easyErrorReply(204, "This message does not contain any files", event);
            return;
        }

        // Files found message
        event.deferReply().setEphemeral(true).queue();

        // If one failed
        AtomicInteger failed = new AtomicInteger();

        // Downloads each file
        for (Message.Attachment attachment : attachments) {
            attachment.getProxy().downloadToPath(getPath(attachment)).thenAccept(path -> LOG.info("Done writing file with {} bytes to \"{}\"", attachment.getSize(), path));
        }

        // Done message
        event.getHook().sendMessage(failed.get() == 0 ?
                ("Done downloading " + attachments.size() + " file" + withS(attachments.size())) :
                ("Downloaded " + attachments.size() + " File" + withS(attachments.size()) + "; " + failed.get() + " failed")
        ).setEphemeral(true).queue();
    }

    // Adds s if necessary
    private String withS(int count) {
        return count != 1 ? "s" : "";
    }

    // Creates file name
    private Path getPath(Message.Attachment attachment) {
        File parent = new File(Main.outputFolder);
        parent.mkdirs();
        return Path.of(parent.getAbsolutePath() + "/" + attachment.getId() + " - " + attachment.getFileName());
    }
}