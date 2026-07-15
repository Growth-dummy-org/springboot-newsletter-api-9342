package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NewsletterService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Newsletter> items = new ArrayList<>();
    private long seq = 0;

    public List<Newsletter> findAll() {
        return items;
    }

    public Newsletter create(String name) {
        Newsletter item = new Newsletter(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Newsletter item) {
        System.out.println("created newsletter " + item.getId());
    }
}
