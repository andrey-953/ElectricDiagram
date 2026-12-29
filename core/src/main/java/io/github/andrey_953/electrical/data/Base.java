package io.github.andrey_953.electrical.data;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

public abstract class Base<T> {
    private final Array<Entry<T>> entries = new Array<>();

    private String tag = getClass().getSimpleName();
    public Base() {
    }

    public Base(String tag) {
        this.tag = tag;
    }

    public Entry<T> save(T elem){
        return save(elem, Status.enable);
    }

    public Entry<T> fail(String mes){
        Entry<T> entry = save(null, Status.failed);
        entry.message = mes;
        return entry;
    }

    public Entry<T> save(T elem, Status status){
        Gdx.app.debug(tag, "Save entry: "+elem);

        Entry<T> entry = new Entry<>(elem, status);
        entries.add(entry);
        return entry;
    }

    public Iterable<Entry<T>> getIterable(){
        return entries;
    }

    public void changeStatus(Entry<T> entry, Status status){
        if (entry.status == Status.unavailable || entry.status == Status.failed){
            Gdx.app.error(tag, "Unable to change entry status: "+status);
            return;
        }
        Gdx.app.debug(tag, "Change status "+entry.entry + " to "+status);

        entry.status = status;
    }

    @RequiredArgsConstructor
    public static class Entry<T>{
        public final T entry;
        @Getter @NonNull
        private Status status;
        @Getter
        private String message;
    }
    public enum Status{
        disable, enable, failed, unavailable
    }
}
