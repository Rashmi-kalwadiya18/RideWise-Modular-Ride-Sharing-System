package com.airtribe.ridewise.model;

import com.airtribe.ridewise.util.IdGenerator;

public class Rider {

    private String id;
    private String name;
    private Location  location;

    public Rider(String id, String name, Location location)
    {
        this.id= id;
        this.name=name;
        this.location=location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {

        return location;
    }

    @Override
    public String toString()
    {
        return "Rider[id=" + id + ", name=" + name + ", location=" + location + "]";
    }
}
