package io.github.andrey_953.electrical.data;

import com.badlogic.gdx.Gdx;
import io.github.andrey_953.electrical.mod.Extension;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ExtensionBase {
    @Getter
    private final List<Packet> packets = new ArrayList<>();

    public Packet addPacket(@NonNull Extension extension){
        Objects.requireNonNull(extension, "packet must not be null");
        Packet packet = new Packet(extension, PacketStatus.enable);
        packets.add(packet);
        return packet;
    }

    public void changeStatus(Packet packet, PacketStatus status){
        Objects.requireNonNull(packet, "packet must not be null");
        Objects.requireNonNull(status, "status must not be null");

        if (packet.status == PacketStatus.failLoad){
            String msg = "Impossible change packet: "+packet.packet.getName()+" status";
            Gdx.app.error("PacketBase", msg);
            throw new IllegalStateException(msg);
        }

        if (packet.status == status){
            return;
        }

        packet.status = status;
    }

    public enum PacketStatus{
        enable, disable, failLoad
    }

    @AllArgsConstructor
    public static class Packet{
        @Getter Extension packet;
        @Getter PacketStatus status;
    }
}
