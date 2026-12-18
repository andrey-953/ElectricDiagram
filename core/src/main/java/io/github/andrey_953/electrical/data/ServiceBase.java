package io.github.andrey_953.electrical.data;

import com.badlogic.gdx.Gdx;
import io.github.andrey_953.electrical.diagram.service.Service;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public class ServiceBase {
    @Getter private List<ServiceEntry> entries = new ArrayList<>();

    public ServiceEntry addService(Service service){
        return addService(service, EntryStatus.enable);
    }

    public ServiceEntry addService(Service service, EntryStatus status){
        Gdx.app.debug("ServiceBase", "Add new service: "+service.name()+" ("+status+")");

        ServiceEntry entry = new ServiceEntry(service, status);
        entries.add(entry);
        return entry;
    }

    public void changeStatus(ServiceEntry entry, EntryStatus status){
        entry.status = status;
    }


    public void changeStatus(ServiceEntry entry, boolean enable){
        if (enable){
            changeStatus(entry, EntryStatus.enable);
        }else{
            changeStatus(entry, EntryStatus.disable);
        }
    }

    @AllArgsConstructor
    public static class ServiceEntry{
        public final Service service;
        @Getter @NonNull
        private EntryStatus status;
    }

    public enum EntryStatus{
        disable, enable
    }
}
