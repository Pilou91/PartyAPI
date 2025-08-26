package fr.pilou.partyapi.utils;

import lombok.experimental.UtilityClass;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import net.minecraft.server.v1_8_R3.PacketPlayOutTitle;
import net.minecraft.server.v1_8_R3.IChatBaseComponent.ChatSerializer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

@UtilityClass
public class ComponentUtils {

    public void actionBar(Player player, String content) {
        IChatBaseComponent chat = ChatSerializer.a("{\"text\":\"" + content + "\"}");
        PacketPlayOutChat packet = new PacketPlayOutChat(chat, (byte) 2);
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
    }

    public void title(Player player, String title, String subTitle, int fadeIn, int time, int fadeOut) {
        IChatBaseComponent titleComponent = ChatSerializer.a("{\"text\":\"" + title + "\"}");
        IChatBaseComponent subTitleComponent = ChatSerializer.a("{\"text\":\"" + subTitle + "\"}");

        PacketPlayOutTitle packetTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, titleComponent);
        PacketPlayOutTitle packetSubTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, subTitleComponent);
        PacketPlayOutTitle packetTimes = new PacketPlayOutTitle(fadeIn, time, fadeOut);

        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packetTimes);
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packetTitle);
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packetSubTitle);
    }
}
