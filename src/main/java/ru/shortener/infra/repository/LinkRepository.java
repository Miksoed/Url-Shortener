package ru.shortener.infra.repository;

import ru.shortener.core.model.ShortLink;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LinkRepository {

    private final Map<String, ShortLink> storage = new ConcurrentHashMap<>();

    public void save(ShortLink link) { storage.put(link.getShortCode(), link); }
    public Optional<ShortLink> find(String code) { return Optional.ofNullable(storage.get(code)); }
    public void delete(String code) { storage.remove(code); }
    public Collection<ShortLink> findAll() { return storage.values(); }
}
