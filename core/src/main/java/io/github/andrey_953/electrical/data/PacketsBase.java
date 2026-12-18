package io.github.andrey_953.electrical.data;

import com.badlogic.gdx.Gdx;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public class PacketsBase {
    @Getter
    private List<PacketsEntry> entries = new ArrayList<>();

    public PacketsEntry addPacket(ElementsPacket packet){
        return addPacket(packet, PacketsStatus.enable);
    }

    public PacketsEntry addPacket(ElementsPacket packet, PacketsStatus status){
        Gdx.app.debug("PacketsBase", "Add new packet: "+packet.getName()+" ("+status+")");

        PacketsEntry entry = new PacketsEntry(packet, status);
        entries.add(entry);
        return entry;
    }

    @AllArgsConstructor
    public static class PacketsEntry{
        public final ElementsPacket packet;
        @Getter @NonNull
        public PacketsStatus status;
    }

    public static enum PacketsStatus{
        disable, enable
    }
}
