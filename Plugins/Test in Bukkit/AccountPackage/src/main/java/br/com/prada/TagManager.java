package br.com.prada;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class TagManager {

    private static final Map<String, Tag> tags = new HashMap<>();

    public static void registrarTag(Tag tag) {
        tags.put(tag.getNome().toLowerCase(), tag);
    }

    public static Tag getTag(String nome) {
        return tags.get(nome.toLowerCase());
    }

    public static Collection<Tag> getTodasTags() {
        return tags.values();
    }
}
